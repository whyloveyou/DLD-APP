package com.rarely.dld.adapter.info;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.rarely.dld.R;
import com.rarely.dld.bean.base.BadgesEntity;
import com.rarely.dld.emun.Urls;

import java.util.List;

public class BadgesRecyclerAdapter extends RecyclerView.Adapter<BadgesRecyclerAdapter.Holder> {

    private List<BadgesEntity> mDataList;
    private Context context;

    public BadgesRecyclerAdapter(List<BadgesEntity> dataList, Context context) {
        this.mDataList = dataList;
        this.context = context;
    }

    // 创建ViewHolder，关联布局文件
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.info_badge, parent, false);
        return new Holder(itemView);
    }


    // 绑定数据到ViewHolder上
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        BadgesEntity badgesEntity = mDataList.get(position);
        Glide.with(context)
                .load(Uri.parse(Urls.getBadgesUrl(badgesEntity.getType(), badgesEntity.getAchievement_id())))
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.imageView);
        Glide.with(context)
                .load(Uri.parse(Urls.getBadgesLevelUrl(badgesEntity.getLevel())))
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.imageLevel);
        holder.textName.setText(badgesEntity.getName().length()<=4?badgesEntity.getName():badgesEntity.getName().replace("徽章",""));
        holder.badgeType.setText(badgesEntity.getTypeName());
        holder.badgeLevelNum.setText("Lv" + badgesEntity.getLevel());
        holder.badgeLevelNum.setTextColor(badgesEntity.getLevel() == 7 ? Color.RED : ContextCompat.getColor(context, R.color.text_view_default));
        if (badgesEntity.getName().contains("富豪")){
            holder.textName.setTextColor(ContextCompat.getColor(context, R.color.splendid));
        }else if(badgesEntity.getName().contains("周年") && !badgesEntity.getName().contains("七周年")) {
            holder.textName.setTextColor(Color.RED);
        }else{
            holder.textName.setTextColor(ContextCompat.getColor(context, R.color.text_view_default));
        }

    }
    // 返回数据项数量
    @Override
    public int getItemCount() {
        return mDataList.size();
    }
    class Holder extends RecyclerView.ViewHolder {
        public ImageView imageView;
        public ImageView imageLevel;
        public TextView textName;
        public TextView badgeType;
        public TextView badgeLevelNum;
        public Holder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.badge_image);
            imageLevel = itemView.findViewById(R.id.badge_level);
            textName = itemView.findViewById(R.id.badge_name);
            badgeType = itemView.findViewById(R.id.badge_type);
            badgeLevelNum = itemView.findViewById(R.id.badge_level_num);

        }
    }
}