package com.rarely.dld.adapter.log;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.rarely.dld.R;
import com.rarely.dld.bean.log.AutoLogEntity;
import com.rarely.dld.intf.WuLinSearch;
import com.rarely.dld.intf.impl.WuLinSearchImpl;

import java.util.List;

public class WuLinLogRecyclerAdapter extends RecyclerView.Adapter<WuLinLogRecyclerAdapter.Holder> {
    List<AutoLogEntity> autoLogEntities;
    Context context;
    private int redColor;
    private WuLinSearch wuLinSearch = new WuLinSearchImpl();
    public WuLinLogRecyclerAdapter(Context context, List<AutoLogEntity> autoLogEntities) {
        this.context = context;
        this.autoLogEntities = autoLogEntities;
        redColor = ContextCompat.getColor(context, R.color.red);
    }

    // 创建ViewHolder，关联布局文件
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_wulin_log, parent,false);
        return new Holder(itemView);
    }


    // 绑定数据到ViewHolder上
    @Override
    public void onBindViewHolder(@NonNull Holder viewHolder, int position) {
        AutoLogEntity dld = autoLogEntities.get(position);
        viewHolder.description.setText(dld.getDescription());
        viewHolder.time.setText(dld.getCreateTime().substring(0,10));
    }
    public void updateData(List<AutoLogEntity> newData) {
        this.autoLogEntities = newData;
        notifyDataSetChanged();
    }
    // 返回数据项数量
    @Override
    public int getItemCount() {
        return autoLogEntities.size();
    }
    class Holder extends RecyclerView.ViewHolder {
        public TextView description;
        public TextView time;
        public Holder(@NonNull View itemView) {
            super(itemView);
            description = itemView.findViewById(R.id.auto_description);
            time = itemView.findViewById(R.id.auto_time);
        }
    }
}