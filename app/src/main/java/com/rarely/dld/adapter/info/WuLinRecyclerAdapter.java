package com.rarely.dld.adapter.info;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.rarely.dld.R;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.WuLinEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.WuLinSearch;
import com.rarely.dld.intf.impl.WuLinSearchImpl;
import com.rarely.dld.other.BaseInfoActivity;

import java.util.List;

public class WuLinRecyclerAdapter extends RecyclerView.Adapter<WuLinRecyclerAdapter.Holder> {
    List<WuLinEntity> dldInfoList;
    Context context;
    private int redColor;
    private int grayColor;
    private List<KeyValueEntity> keyValueEntityList;
    private boolean isMax = false;
    private WuLinSearch wuLinSearch = new WuLinSearchImpl();
    public WuLinRecyclerAdapter(Context context, List<WuLinEntity> dldInfoList, List<KeyValueEntity> keyValueEntityList,boolean isMax) {
        this.context = context;
        this.dldInfoList = dldInfoList;
        this.keyValueEntityList = keyValueEntityList;
        this.isMax = isMax;
        redColor = ContextCompat.getColor(context, R.color.red);
        grayColor = ContextCompat.getColor(context, R.color.text_view_default);
    }

    // 创建ViewHolder，关联布局文件
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_wu_lin, parent, false);
        if(isMax){
            itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_wu_lin_max, parent, false);
        }
        return new Holder(itemView);
    }


    // 绑定数据到ViewHolder上
    @Override
    public void onBindViewHolder(@NonNull Holder viewHolder, int position) {
        WuLinEntity dld = dldInfoList.get(position);
        viewHolder.name.setText(dld.getName());
        viewHolder.level.setText(dld.getLevel());
        String text = "";
        if(dld.getLv().equals("999")){
            text = "无限制";
        }else if (dld.getLv().equals("666")){
            text = "六周年";
        }else if (dld.getLv().equals("0")){
            text = "未开启查询";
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
        viewHolder.parentView.setOnLongClickListener(v -> {
            WuLinEntity dld1 = dldInfoList.get(position);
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
            viewHolder.parentView.setBackgroundColor(ContextCompat.getColor(context, R.color.title_ground));
        }else{
            viewHolder.parentView.setBackgroundColor(ContextCompat.getColor(context, R.color.white));
        }

    }
    // 返回数据项数量
    @Override
    public int getItemCount() {
        return dldInfoList.size();
    }
    class Holder extends RecyclerView.ViewHolder {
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
        private View parentView;
        public Holder(@NonNull View itemView) {
            super(itemView);
            area = itemView.findViewById(R.id.wu_lin_area);
            badge = itemView.findViewById(R.id.wu_lin_badge);
            combat = itemView.findViewById(R.id.wu_lin_combat);
            faction = itemView.findViewById(R.id.wu_lin_faction);
            god = itemView.findViewById(R.id.wu_lin_god);
            level = itemView.findViewById(R.id.wu_lin_level);
            name = itemView.findViewById(R.id.wu_lin_name);
            penetration = itemView.findViewById(R.id.wu_lin_penetration);
            qq = itemView.findViewById(R.id.wu_lin_qq);
            quench = itemView.findViewById(R.id.wu_lin_quench);
            status = itemView.findViewById(R.id.wu_lin_status);
            un_penetration = itemView.findViewById(R.id.wu_lin_un_penetration);
            parentView = itemView;
        }
    }
}