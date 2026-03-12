package com.rarely.dld.adapter;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.rarely.dld.R;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.component.CustomDialog;
import com.rarely.dld.util.ToastUtils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class BackpackAdapter extends BaseAdapter{
    private List<BackpackEntity> list;
    private Context mContext;

    public BackpackAdapter(Context context, List<BackpackEntity> list) {
        this.mContext = context;
        this.list = list;
    }
    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int i) {
        return list.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        Holder holder;
        if(view == null){
            holder = new Holder();
            view = LayoutInflater.from(mContext).inflate(R.layout.backpack,null);
            holder.pic = view.findViewById(R.id.iv_img);
            holder.name = view.findViewById(R.id.tv_name);
            holder.desc = view.findViewById(R.id.tv_desc);
            holder.num = view.findViewById(R.id.tv_num);
            holder.id = view.findViewById(R.id.tv_id);
            holder.use = view.findViewById(R.id.btn_use);
            holder.advance = view.findViewById(R.id.btn_advance);
            view.setTag(holder);
        }else{
            holder = (Holder) view.getTag();
        }
        BackpackEntity backpackEntity = list.get(i);
        holder.type = backpackEntity.getType();
        holder.id.setText(backpackEntity.getId());
        holder.name.setText(backpackEntity.getName());
        holder.desc.setText(backpackEntity.getDesc());
        holder.use.setOnClickListener(v-> {
            toNetwork(Urls.USE_URL.getUrl(),backpackEntity);
        });
        holder.use.setTag(backpackEntity.getId());
        holder.advance.setOnClickListener(v-> {
            CustomDialog customDialog = new CustomDialog(mContext,1);
            customDialog.setMessage("确定要提前吗？");
            customDialog.setConfirmClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toNetwork(Urls.PACKAGE_DATA_URL.getUrl(),backpackEntity);
                }
            });
            customDialog.show();
        });
        holder.num.setText("数量："+backpackEntity.getNum());
        // 加载图片
        Glide.with(mContext)
                .load(Uri.parse(Urls.getImageUrl(backpackEntity.getPic())))
                .placeholder(R.drawable.image) // 加载过程中显示的占位图
                .error(R.drawable.error) // 加载错误时显示的图片
                .into(holder.pic);
        return view;
    }

    public void toNetwork(String url,BackpackEntity backpackEntity) {
        // 拼接url
        url +=backpackEntity.getId() + "&selfuin="+AuthInterceptor.getInstance().getQq();
        NetworkClient.getRequestClient(url, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj)  {
                Integer num = Integer.valueOf(backpackEntity.getNum());
                if(num >0){
                    num-=1;
                }
                backpackEntity.setNum(num.toString());
                new Handler(Looper.getMainLooper()).post(() -> {
                    try {
                        ToastUtils.show(mContext,obj.getString("msg"));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                });
            }
            @Override
            public void onFailure(JSONObject obj)  {
            }
        });
    }

    private class Holder {
        // 类型
        public String type;
        // id
        public TextView id;
        // 图片
        public ImageView pic;
        // 名字
        public TextView name;
        // 描述
        public TextView desc;
        // 数量
        public TextView num;
        // 使用
        public Button use;
        // 提前
        public Button advance;
        // 是否可以使用 0 不可以 1 可以
        public String canuse;
        // 是否可存
        public String storage;
        // 类型
        public String goods_type;
        // 价格
        public String price;
    }
}
