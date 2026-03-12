package com.rarely.dld.other;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rarely.dld.R;
import com.rarely.dld.adapter.info.WuLinRecyclerAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.WuLinEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.WuLinSearch;
import com.rarely.dld.intf.impl.WuLinSearchImpl;
import com.rarely.dld.util.ToastUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class WuLinActivity extends BaseActivity implements View.OnClickListener {

    private LinearLayout topId;
    private LinearLayout topName;

    private List<TextView> tabTextViews = new ArrayList<>();
    private List<TextView> tabTextViews1 = new ArrayList<>();
    private WuLinSearch wuLinSearch;
    private int selectedTabIndex = 0;
    private int selectedTabIndex1 = 0;
private List<KeyValueEntity> keyValueEntityList = new ArrayList<>();
    private List<WuLinEntity> listEntity = new ArrayList<>();
    private RecyclerView gridView, shareView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wu_lin);

        setupActionBar();
//        addToolBar();
        wuLinSearch = new WuLinSearchImpl();

        gridView = findViewById(R.id.wu_lin_list);
        shareView = findViewById(R.id.wu_lin_list_shire);

        topId = findViewById(R.id.top_id);
        topName = findViewById(R.id.top_name);
        findViewById(R.id.btn_search).setOnClickListener(this);
        initTabs();
        initFunctionColor();
    }

    private void addToolBar() {
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayShowTitleEnabled(true); // 显示标题
            actionBar.setDisplayUseLogoEnabled(false); // 不显示 logo
            actionBar.setDisplayHomeAsUpEnabled(true); // 显示返回按钮
            actionBar.setHomeButtonEnabled(true); // 启用返回按钮
            // 创建自定义视图
            LinearLayout customView = (LinearLayout) getLayoutInflater().inflate(R.layout.custom_action_button, null);
            LinearLayout customButton = customView.findViewById(R.id.sharePage);

            // 设置点击事件
            customButton.setOnClickListener(v -> {
                if(listEntity.size()>0) {
//                    findViewById(R.id.share_view_share).setVisibility(View.VISIBLE);
                    // 自定义按钮点击事件
                    View contentView = findViewById(R.id.share_view);
//                ImageView watermarkView = findViewById(R.id.watermark_view); // Add ImageView for watermark
                    captureScrollViewScreenshot(contentView);
                }
            });
            // 添加自定义视图到 ActionBar
            actionBar.setCustomView(customView, new ActionBar.LayoutParams(
                    ActionBar.LayoutParams.WRAP_CONTENT,
                    ActionBar.LayoutParams.WRAP_CONTENT,
                    Gravity.RIGHT));
            // 设置显示自定义视图
            actionBar.setDisplayShowCustomEnabled(true);
        }
    }

    private void captureScrollViewScreenshot(final View scrollView) {
        // Measure the full content height
        scrollView.post(() -> {
            int width = scrollView.getWidth();
            int height = scrollView.getHeight();
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
//            canvas.drawColor(Color.WHITE);
//            // 绘制 ScrollView 内容到位图中
//            canvas.translate(extraPadding, extraPadding);
            scrollView.scrollTo(0, 0);
            scrollView.draw(canvas);

            // Add watermark
//            Drawable drawable = watermarkView.getDrawable();
//            if (drawable != null) {
//                Bitmap watermarkBitmap = drawableToBitmap(drawable);
//                int watermarkSize = dpToPx(30); // 水印大小 30dp
//                Bitmap resizedWatermark = Bitmap.createScaledBitmap(watermarkBitmap, watermarkSize, watermarkSize, false);
//
//                // 计算水印的位置，使其靠近右上角
//                int rightMargin = dpToPx(70); // 从右边缘的距离
//                int topMargin = dpToPx(70);   // 从顶部边缘的距离
//                int leftMargin = bitmap.getWidth() - resizedWatermark.getWidth() - rightMargin;
//                int topMarginForWatermark = topMargin;
//
//                canvas.drawBitmap(resizedWatermark, leftMargin, topMarginForWatermark, null);
//            }
//            // 裁剪顶部 30dp
//            int topOffset = dpToPx(0);
//            Bitmap croppedBitmap = Bitmap.createBitmap(bitmap, 0, topOffset, bitmap.getWidth(), bitmap.getHeight() - topOffset);
////            saveScreenshot(croppedBitmap);

            // 保存位图到缓存文件
            File cachePath = new File(scrollView.getContext().getCacheDir(), "images");
            cachePath.mkdirs();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            // 生成文件名
            String fileName = "Share" + dateFormat.format(new Date()) + ".png";
            File file = new File(cachePath, fileName);

//            // 缩放位图
            int newWidth = width/3; // 新的宽度
            int newHeight = height/3; // 新的高度
            Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true);

////            // 将位图压缩并保存到文件
            try (FileOutputStream stream = new FileOutputStream(file)) {
                // 调整压缩质量，例如压缩为 80% 质量的 JPEG 图片
                resizedBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            } catch (IOException e) {
                e.printStackTrace();
            }
//            findViewById(R.id.share_view_share).setVisibility(View.GONE);
            // 分享位图
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/png");
            // 获取文件的 Uri
            Uri uri = FileProvider.getUriForFile(scrollView.getContext(), "com.rarely.dld.fileprovider", file);
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            // 启动分享意图
            scrollView.getContext().startActivity(Intent.createChooser(shareIntent, "Share image via"));
        });
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    private int dpToPx(int dp) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        return Math.round(dp * (displayMetrics.xdpi / DisplayMetrics.DENSITY_DEFAULT));
    }

    private void initTabs() {
        List<String> aList  = Arrays.asList("华东", "华西", "华南", "华北", "华中", "水帘洞", "五指山", "女儿国", "马栏坡", "全赛区","隐藏");
        List<String> lList  = Arrays.asList("50", "60", "70", "80", "90", "100", "110", "120", "130", "140", "150", "160", "170", "180", "六周年", "无限制");
        for (String title : aList) {
            TextView textView = new TextView(this);
            textView.setText(title);
            textView.setPadding(16, 16, 16, 16);
            textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            textView.setTextColor(selectedTabIndex == tabTextViews.size() ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            textView.setOnClickListener(v -> selectTab(tabTextViews.indexOf(textView)));
            topId.addView(textView);
            tabTextViews.add(textView);
        }
        for (String title : lList) {
            TextView textView = new TextView(this);
            textView.setText(title);
            textView.setPadding(16, 16, 16, 16);
            textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

            textView.setTextColor(selectedTabIndex1 == tabTextViews1.size() ? Color.RED :ContextCompat.getColor(this, R.color.text_view_default));
            textView.setOnClickListener(v -> selectTab1(tabTextViews1.indexOf(textView)));
            topName.addView(textView);
            tabTextViews1.add(textView);
        }
    }
    private void selectTab(int index) {
        resetTabs(index);
    }
    private void resetTabs(int index) {
        if (index >= 0 && index < tabTextViews.size()) {
            selectedTabIndex = index;
            for (int i = 0; i < tabTextViews.size(); i++) {
                tabTextViews.get(i).setTextColor(i == selectedTabIndex ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            }
        }
    }
    private void selectTab1(int index) {
        resetTabs1(index);
    }
    private void resetTabs1(int index) {
        if (index >= 0 && index < tabTextViews1.size()) {
            selectedTabIndex1 = index;
            for (int i = 0; i < tabTextViews1.size(); i++) {
                tabTextViews1.get(i).setTextColor(i == selectedTabIndex1 ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            }
        }
    }

private void initFunctionColor(){
    wuLinSearch.getFunctionColor(new MyCallBack() {
        @Override
        public void onSuccess(ResultEntity obj) {
            keyValueEntityList = (List<KeyValueEntity>) obj.getData();
        }

        @Override
        public void onFailure(ResultEntity obj) {

        }
    });
}
    @Override
    public void onClick(View view) {
        try {
            wuLinSearch.getWuLinInfo(selectedTabIndex, selectedTabIndex1, new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    listEntity = (List<WuLinEntity>) obj.getData();
                    goSetAdapter();
                }

                @Override
                public void onFailure(ResultEntity obj) {

                }
            });
        }catch (Exception e){
            ToastUtils.show(this, "网络异常:"+e.getMessage());
        }
    }
    private void goSetAdapter() {
        runOnUiThread(() -> {
            GridLayoutManager layoutManager = new GridLayoutManager(this, 1);
            WuLinRecyclerAdapter adapter = new WuLinRecyclerAdapter(this, listEntity,keyValueEntityList,false);
            gridView.setLayoutManager(layoutManager);
            gridView.setAdapter(adapter);
//            WuLinRecyclerAdapter adapte1 = new WuLinRecyclerAdapter(this, listEntity,keyValueEntityList,true);
//            shareView.setLayoutManager(layoutManager);
//            shareView.setAdapter(adapte1);
        });

    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}