package com.rarely.dld.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.rarely.dld.R;
import com.rarely.dld.bean.DldInfoEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.WuLinEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.WuLinSearch;
import com.rarely.dld.intf.impl.WuLinSearchImpl;
import com.rarely.dld.other.BaseInfoActivity;

import java.util.List;

public class WuLinAdapter extends BaseAdapter {
    List<WuLinEntity> dldInfoList;
    Context context;
    private int redColor;
    private int grayColor;
    private List<KeyValueEntity> keyValueEntityList;
    private WuLinSearch wuLinSearch = new WuLinSearchImpl();
    public WuLinAdapter(Context context, List<WuLinEntity> dldInfoList, List<KeyValueEntity> keyValueEntityList)
    {
        this.context = context;
        this.dldInfoList = dldInfoList;
        this.keyValueEntityList = keyValueEntityList;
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
            view = LayoutInflater.from(context).inflate(R.layout.list_wu_lin, null);
            viewHolder.name = view.findViewById(R.id.wu_lin_name);
            viewHolder.level = view.findViewById(R.id.wu_lin_level);
            viewHolder.area = view.findViewById(R.id.wu_lin_area);
            viewHolder.badge = view.findViewById(R.id.wu_lin_badge);
            viewHolder.combat = view.findViewById(R.id.wu_lin_combat);
            viewHolder.faction = view.findViewById(R.id.wu_lin_faction);
            viewHolder.god = view.findViewById(R.id.wu_lin_god);
            viewHolder.level = view.findViewById(R.id.wu_lin_level);
            viewHolder.penetration = view.findViewById(R.id.wu_lin_penetration);
            viewHolder.qq = view.findViewById(R.id.wu_lin_qq);
            viewHolder.quench = view.findViewById(R.id.wu_lin_quench);
            viewHolder.status = view.findViewById(R.id.wu_lin_status);
            viewHolder.un_penetration = view.findViewById(R.id.wu_lin_un_penetration);
            view.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) view.getTag();
        }
        WuLinEntity dld = dldInfoList.get(i);
        viewHolder.name.setText(dld.getName());
        viewHolder.level.setText(dld.getLevel());
        String text = "";
        if(dld.getLv().equals("999")){
            text = "无限制";
        }else if (dld.getLv().equals("666")){
            text = "六周年";
        }else{
            text = dld.getLv();
        }
        viewHolder.area.setText(text+dld.getArea());
        viewHolder.badge.setText(dld.getBadge());
        viewHolder.combat.setText(dld.getCombat().substring(0,dld.getCombat().length()-1));
        viewHolder.faction.setText(dld.getFaction());
        viewHolder.god.setText(dld.getGod());
        viewHolder.level.setText(dld.getLevel());
        viewHolder.penetration.setText(dld.getPenetration());
        viewHolder.qq.setText(dld.getQq());
        viewHolder.quench.setText(dld.getQuench());
        viewHolder.status.setText(dld.getStatus());
        viewHolder.un_penetration.setText(dld.getUn_penetration());
        viewHolder.status.setText(dld.getStatus());
        boolean isRed = false;
        for (KeyValueEntity k : keyValueEntityList){
            if(dld.getFaction().contains("("+k.getKey()+")")){
                isRed = true;
                redColor = Color.parseColor(k.getValue());
                break;
            }
        }
//        if(dld.getQq().equals("QQ")){
//            viewHolder.faction.setTextColor(titleColor);
//            viewHolder.god.setTextColor(titleColor);
//            viewHolder.level.setTextColor(titleColor);
//            viewHolder.penetration.setTextColor(titleColor);
//            viewHolder.quench.setTextColor(titleColor);
//            viewHolder.status.setTextColor(titleColor);
//            viewHolder.un_penetration.setTextColor(titleColor);
//            viewHolder.status.setTextColor(titleColor);
//            viewHolder.name.setTextColor(titleColor);
//            viewHolder.area.setTextColor(titleColor);
//            viewHolder.badge.setTextColor(titleColor);
//            viewHolder.combat.setTextColor(titleColor);
//            viewHolder.qq.setTextColor(titleColor);
//        }else {
            viewHolder.faction.setTextColor(isRed ? redColor : grayColor);
            viewHolder.god.setTextColor(isRed ? redColor : grayColor);
            viewHolder.level.setTextColor(isRed ? redColor : grayColor);
            viewHolder.penetration.setTextColor(isRed ? redColor : grayColor);
            viewHolder.quench.setTextColor(isRed ? redColor : grayColor);
            viewHolder.status.setTextColor(isRed ? redColor : grayColor);
            viewHolder.un_penetration.setTextColor(isRed ? redColor : grayColor);
            viewHolder.status.setTextColor(isRed ? redColor : grayColor);
            viewHolder.name.setTextColor(isRed ? redColor : grayColor);
            viewHolder.area.setTextColor(isRed ? redColor : grayColor);
            viewHolder.badge.setTextColor(isRed ? redColor : grayColor);
            viewHolder.combat.setTextColor(isRed ? redColor : grayColor);
            viewHolder.qq.setTextColor(isRed ? redColor : grayColor);
//        }
        view.setOnLongClickListener(v -> {
            WuLinEntity dld1 = dldInfoList.get(i);
            if(null != dld1.getId() && dld1.getId().length()>10) {
                wuLinSearch.getQQById(dld1.getId(), new MyCallBack() {
                    @Override
                    public void onSuccess(ResultEntity obj) {
                        // 在这里处理点击事件，例如：
                        // 打开一个新的 Activity 显示详情
                        Intent intent = new Intent(context, BaseInfoActivity.class);
                        intent.putExtra("qq", String.valueOf(obj.getData()));
                        context.startActivity(intent);
                    }
                    @Override
                    public void onFailure(ResultEntity obj) {

                    }
                });
            }
            return true;
        });
        if(dld.getQq().equals("QQ")){
            view.setBackgroundColor(ContextCompat.getColor(context, R.color.title_ground));
        }else{
            view.setBackgroundColor(ContextCompat.getColor(context, R.color.white));
        }
        return view;
    }

    private class ViewHolder {
        public TextView area;
        public TextView badge;
        public TextView combat;
        public TextView faction;
        public TextView god;
        public TextView level;
        public TextView lv;
        public TextView memo;
        public TextView name;
        public TextView penetration;
        public TextView qq;
        public TextView quench;
        public TextView status;
        public TextView un_penetration;
        public TextView update;
    }
}
