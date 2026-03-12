package com.rarely.dld.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.rarely.dld.R;
import com.rarely.dld.bean.DldInfoEntity;

import java.util.List;

public class HijackAdapter extends BaseAdapter {
    List<DldInfoEntity> dldInfoList;
    Context context;
    private int redColor;
    private int grayColor;
    public HijackAdapter(Context context, List<DldInfoEntity> dldInfoList)
    {
        this.context = context;
        this.dldInfoList = dldInfoList;
        redColor = ContextCompat.getColor(context, R.color.red);
        grayColor = ContextCompat.getColor(context, R.color.text_view_default);
    }
    @Override
    public int getCount() {
        return dldInfoList != null ? dldInfoList.size() : 0;
    }

    @Override
    public Object getItem(int i) {
        return dldInfoList != null ? dldInfoList.get(i) : null;
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if(view == null){
            viewHolder = new ViewHolder();
            view = LayoutInflater.from(context).inflate(R.layout.list_view, null);
            viewHolder.name = view.findViewById(R.id.tv_name);
            viewHolder.power = view.findViewById(R.id.tv_power);
            viewHolder.level = view.findViewById(R.id.tv_level);
            viewHolder.jb_name = view.findViewById(R.id.jb_name);
            viewHolder.time = view.findViewById(R.id.tv_time);
            viewHolder.qq = view.findViewById(R.id.tv_qq);
            view.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) view.getTag();
        }
        DldInfoEntity dld = dldInfoList.get(i);
        viewHolder.name.setText(dld.getName());
        viewHolder.power.setText(dld.getPower() == null ?"":"战力:"+dld.getPower());
        viewHolder.level.setText(dld.getLevel() > 0 ?"等级:"+dld.getLevel():"");
        viewHolder.jb_name.setText(dld.getJb_name());
        viewHolder.time.setText("剩余:"+Integer.valueOf(Integer.valueOf(dld.getTime())/60)+"分"+Integer.valueOf(dld.getTime())%60+"秒");
        viewHolder.qq.setText("Q:"+dld.getQq());
        boolean isRed = dld.isOk() && !"0".equals(dld.getTime());
        viewHolder.jb_name.setTextColor(isRed ? redColor : grayColor);
        viewHolder.level.setTextColor(isRed ? redColor : grayColor);
        viewHolder.time.setTextColor(isRed ? redColor : grayColor);
        viewHolder.qq.setTextColor(isRed ? redColor : grayColor);
        viewHolder.name.setTextColor(isRed ? redColor : grayColor);
        viewHolder.power.setTextColor(isRed ? redColor : grayColor);

        return view;
    }

    private class ViewHolder {
        public TextView name;
        public TextView power;
        public TextView level;
        public TextView jb_name;
        public TextView qq;
        public TextView time;
    }
}
