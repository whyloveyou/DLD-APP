package com.rarely.dld.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.rarely.dld.R;
import com.rarely.dld.bean.BaseInfoEntity;

import java.util.List;

public class LandGrabAdapter extends BaseAdapter {
    List<BaseInfoEntity> dldInfoList;
    Context context;
    private int redColor;
    private int grayColor;
    public LandGrabAdapter(Context context, List<BaseInfoEntity> dldInfoList)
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
            view = LayoutInflater.from(context).inflate(R.layout.other_land_grab, null);
            viewHolder.name = view.findViewById(R.id.land_grab_name);
            viewHolder.level = view.findViewById(R.id.land_grab_level);
            viewHolder.user_name = view.findViewById(R.id.land_grab_user_name);
            viewHolder.user_level = view.findViewById(R.id.land_grab_user_level);
            viewHolder.times = view.findViewById(R.id.land_grab_times);
            view.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) view.getTag();
        }
        BaseInfoEntity dld = dldInfoList.get(i);
        viewHolder.user_name.setText(dld.getName());
        viewHolder.user_level.setText("等级:"+dld.getLevel());
        viewHolder.name.setText(dld.getAttrtitle()+"("+dld.getAttrtitleDesc()+")");
        viewHolder.level.setText("地盘："+dld.getStrong());
        viewHolder.times.setText("防守："+dld.getMinjie());
        boolean isRed = dld.getName().contains("守将") && dld.getName().contains("大侠");
        viewHolder.user_name.setTextColor(isRed ? redColor : grayColor);
        viewHolder.user_level.setTextColor(isRed ? redColor : grayColor);
        viewHolder.name.setTextColor(isRed ? redColor : grayColor);
        viewHolder.level.setTextColor(isRed ? redColor : grayColor);
        viewHolder.times.setTextColor(isRed ? redColor : grayColor);
        return view;
    }

    private class ViewHolder {
        public TextView id;
        public TextView name;
        public TextView level;
        public TextView user_name;
        public TextView user_level;
        public TextView times;
    }
}
