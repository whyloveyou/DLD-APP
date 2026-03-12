package com.rarely.dld.adapter;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.rarely.dld.R;
import com.rarely.dld.bean.base.BadgesEntity;
import com.rarely.dld.emun.Urls;

import java.util.List;

public class BadgesAdapter extends BaseAdapter {
    private Context mContext;
    private List<BadgesEntity> badgesEntityList;

    public BadgesAdapter(Context mContext, List<BadgesEntity> badgesEntityList) {
        this.mContext = mContext;
        this.badgesEntityList = badgesEntityList;
    }

    @Override
    public int getCount() {
        return badgesEntityList.size();
    }

    @Override
    public Object getItem(int i) {
        return badgesEntityList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        Holder holder;
        if (view == null) {
            holder = new Holder();
            view = LayoutInflater.from(mContext).inflate(R.layout.info_badge, null);
            holder.imageView = view.findViewById(R.id.badge_image);
            holder.textName = view.findViewById(R.id.badge_name);
            holder.imageLevel = view.findViewById(R.id.badge_level);
            holder.badgeType = view.findViewById(R.id.badge_type);
            holder.badgeLevelNum = view.findViewById(R.id.badge_level_num);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        BadgesEntity badgesEntity = badgesEntityList.get(i);
        Glide.with(mContext)
                .load(Uri.parse(Urls.getBadgesUrl(badgesEntity.getType(), badgesEntity.getAchievement_id())))
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.imageView);
        Glide.with(mContext)
                .load(Uri.parse(Urls.getBadgesLevelUrl(badgesEntity.getLevel())))
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.imageLevel);
        holder.textName.setText(badgesEntity.getName());
        holder.badgeType.setText(badgesEntity.getTypeName());
        holder.badgeLevelNum.setText(" Lv" + badgesEntity.getLevel());

        holder.badgeLevelNum.setTextColor(badgesEntity.getLevel() == 7 ? Color.RED : Color.GRAY);
        Log.d("TAG", "getView: ======"+badgesEntity.getName());
        if (badgesEntity.getName().contains("富豪")){
            Log.d("TAG", "getView: "+badgesEntity.getName());
            holder.textName.setTextColor(Color.parseColor("#FFA500"));
        }else if(badgesEntity.getName().contains("周年")) {
            holder.textName.setTextColor(Color.RED);
        }else{
            holder.textName.setTextColor(Color.GRAY);
        }

        return view;
    }

    class Holder {
        public ImageView imageView;
        public ImageView imageLevel;
        public TextView textName;
        public TextView badgeType;
        public TextView badgeLevelNum;
    }
}
