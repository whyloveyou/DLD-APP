package com.rarely.dld.adapter.info;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.rarely.dld.R;
import com.rarely.dld.bean.base.SkillEntity;

import java.util.List;

public class SkillRecyclerAdapter extends RecyclerView.Adapter<SkillRecyclerAdapter.Holder> {

    private List<SkillEntity> mDataList;
    private Context context;

    public SkillRecyclerAdapter(List<SkillEntity> dataList, Context context) {
        this.mDataList = dataList;
        this.context = context;
    }

    // 创建ViewHolder，关联布局文件
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.info_skill, parent, false);
        return new Holder(itemView);
    }


    // 绑定数据到ViewHolder上
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        SkillEntity weaponEntity = mDataList.get(position);
        Glide.with(context)
                .load(R.drawable.bordered_background)
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.infoWeaponImg);
        holder.infoWeaponName.setText("【"+weaponEntity.getName()+"】");
        if(weaponEntity.getName().contains("神·")){
            holder.infoWeaponName.setTextColor(Color.parseColor("#CD7F32"));
        }


    }
    // 返回数据项数量
    @Override
    public int getItemCount() {
        return mDataList.size();
    }
    class Holder extends RecyclerView.ViewHolder {
        public ImageView infoWeaponImg;
        public TextView infoWeaponName;
        public TextView infoWeaponDamage;
        public TextView infoWeaponEnhance;
        public TextView infoWeaponSoulBead;
        public Holder(@NonNull View itemView) {
            super(itemView);
            infoWeaponImg = itemView.findViewById(R.id.info_weapon_img);
            infoWeaponName = itemView.findViewById(R.id.info_weapon_name);
            infoWeaponDamage = itemView.findViewById(R.id.info_weapon_damage);
            infoWeaponEnhance = itemView.findViewById(R.id.info_weapon_enhance);
            infoWeaponSoulBead = itemView.findViewById(R.id.info_weapon_soul_bead);
        }
    }
}