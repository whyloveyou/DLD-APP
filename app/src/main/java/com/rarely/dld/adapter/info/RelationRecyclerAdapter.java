package com.rarely.dld.adapter.info;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rarely.dld.R;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.other.BaseInfoActivity;

import java.util.List;

public class RelationRecyclerAdapter extends RecyclerView.Adapter<RelationRecyclerAdapter.Holder> {

    private List<KeyValueEntity> mDataList;
    private Context context;

    public RelationRecyclerAdapter(List<KeyValueEntity> keys, BaseInfoActivity baseInfoActivity) {
        mDataList = keys;
        context = baseInfoActivity;
    }

    public interface OnItemClickCallback {
        void onItemClick(int position);
    }

    private OnItemClickCallback callback;

    public void setOnItemClickCallback(OnItemClickCallback callback) {
        this.callback = callback;
    }


    // 创建ViewHolder，关联布局文件
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.info_relation, parent, false);
        return new Holder(itemView);
    }

    // 绑定数据到ViewHolder上
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        KeyValueEntity temp = mDataList.get(position);
        holder.btnRelation.setText(temp.getKey());
        holder.btnRelation.setTag(temp.getValue());
        holder.btnRelation.setOnClickListener(v -> {
            if (callback != null) {
                callback.onItemClick(position);
            }
        });
    }
    // 返回数据项数量
    @Override
    public int getItemCount() {
        return mDataList.size();
    }
    class Holder extends RecyclerView.ViewHolder {

        public TextView btnRelation;
        public Holder(@NonNull View itemView) {
            super(itemView);
            btnRelation = itemView.findViewById(R.id.btn_info_relation);

        }
    }
}