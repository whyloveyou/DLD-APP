package com.rarely.dld.adapter.info;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.rarely.dld.R;
import com.rarely.dld.bean.base.SoulBeadEntity;
import com.rarely.dld.bean.base.WeaponEntity;
import com.rarely.dld.util.Utils;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class WeaponRecyclerAdapter extends RecyclerView.Adapter<WeaponRecyclerAdapter.Holder> {

    private List<WeaponEntity> mDataList;
    private Context context;

    public WeaponRecyclerAdapter(List<WeaponEntity> dataList, Context context) {
        this.mDataList = dataList;
        this.context = context;
    }

    // 创建ViewHolder，关联布局文件
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.info_weapon, parent, false);
        return new Holder(itemView);
    }


    // 绑定数据到ViewHolder上
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        WeaponEntity weaponEntity = mDataList.get(position);

        int drawable = context.getResources().getIdentifier(
               "i"+ weaponEntity.getImgPath(), "drawable", context.getPackageName());

//        Log.d("DrawableLoader", "Resource ID: " + drawable+",img/"+weaponEntity.getImgPath()+context.getPackageName());
        Glide.with(context)
//                .load((null == weaponEntity.getImgPath() || weaponEntity.getImgPath().equals(""))?R.drawable.bordered_background:Uri.parse("https://fightimg.pet.qq.com/img/weapon/"+weaponEntity.getImgPath()+".png"))
                .load(drawable)
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.infoWeaponImg);
        if(weaponEntity.getImgLevel()!=null){
            if(weaponEntity.getImgLevel()==9){
                holder.infoWeaponImg.setBackgroundResource(R.drawable.weapon_god);
            }else if(weaponEntity.getImgLevel()==8){
                holder.infoWeaponImg.setBackgroundResource(R.drawable.weapon_quench);
            }else if(weaponEntity.getImgLevel()==7){
                holder.infoWeaponImg.setBackgroundResource(R.drawable.weapon_normal);
            }else if(weaponEntity.getImgLevel()==6){
                holder.infoWeaponImg.setBackgroundResource(R.drawable.weapon_rare);
            }else{
                holder.infoWeaponImg.setBackgroundResource(R.drawable.weapon_none);
            }
        }
        holder.infoWeaponName.setText("【"+weaponEntity.getName()+"】");
        Utils.getWeaponColor(holder.infoWeaponName,weaponEntity.getImgLevel());
        String damage = "["+weaponEntity.getDamage()+"]";
        if(!Utils.isEmpty(weaponEntity.getInsc_level())){
            if(Integer.valueOf(weaponEntity.getInsc_level())>=10){
                damage += "<span style=\"color:red\"> (Lv" + weaponEntity.getInsc_level() + ")+" + weaponEntity.getInsc_desc() + "</span>";
            }else {
                damage += " (Lv" + weaponEntity.getInsc_level() + ")+" + weaponEntity.getInsc_desc();
            }
        }
        if(!"".equals(weaponEntity.getExpired()) &&weaponEntity.getExpired()!=null){
            // 假设目标日期是 "2024-08-15"
            String targetDateString = weaponEntity.getExpired().split(" ")[0];
            LocalDate targetDate = LocalDate.parse(targetDateString);
            LocalDate today = LocalDate.now();
            // 计算日期差
            long daysBetween = ChronoUnit.DAYS.between(today, targetDate);
//            System.out.println("Days until target date: " + daysBetween);
            damage+=" ("+daysBetween+"天)";
        }

        holder.infoWeaponDamage.setText(Html.fromHtml(damage,Html.FROM_HTML_MODE_COMPACT));



        if (weaponEntity.getKeyValueEntities().size() > 0) {
            String temp = "";
            for (int i = 0; i < weaponEntity.getKeyValueEntities().size(); i++) {
                temp += String.format("[%s+%s] ", weaponEntity.getKeyValueEntities().get(i).getKey(), weaponEntity.getKeyValueEntities().get(i).getValue());
            }
            holder.infoWeaponFs.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
        }else{
            holder.infoWeaponFs.setVisibility(View.GONE);
        }
        if (weaponEntity.getUpgrades() > 0 || weaponEntity.getXian() >= 0) {
            String temp = String.format("[%s%s]", weaponEntity.getUpgrades() > 0 ? "星" + weaponEntity.getStar() : "", weaponEntity.getXian() >= 0 ? "仙" + (weaponEntity.getXian()>=5?"<span style=\"color:red\">"+weaponEntity.getXian()+"</span>":weaponEntity.getXian())  : "");
            holder.infoWeaponEnhance.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
        }else{
            holder.infoWeaponEnhance.setText("");
        }
        String text = "";
        for (SoulBeadEntity s : weaponEntity.getListSoulBead()) {
                text+=(String.format("%s%s", s.getName(), s.getLevel()>=7? "<span style=\"color:red\">"+s.getLevel()+"</span>":s.getLevel()));
        }
        holder.infoWeaponSoulBead.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_COMPACT));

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
        public TextView infoWeaponFs;
        public TextView infoWeaponEnhance;
        public TextView infoWeaponSoulBead;
        public Holder(@NonNull View itemView) {
            super(itemView);
            infoWeaponImg = itemView.findViewById(R.id.info_weapon_img);
            infoWeaponName = itemView.findViewById(R.id.info_weapon_name);
            infoWeaponDamage = itemView.findViewById(R.id.info_weapon_damage);
            infoWeaponFs = itemView.findViewById(R.id.info_weapon_fs);
            infoWeaponEnhance = itemView.findViewById(R.id.info_weapon_enhance);
            infoWeaponSoulBead = itemView.findViewById(R.id.info_weapon_soul_bead);
        }
    }
}