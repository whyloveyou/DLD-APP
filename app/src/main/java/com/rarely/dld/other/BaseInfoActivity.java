package com.rarely.dld.other;


import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.rarely.dld.MainActivity;
import com.rarely.dld.R;
import com.rarely.dld.adapter.info.BadgesRecyclerAdapter;
import com.rarely.dld.adapter.info.RelationRecyclerAdapter;
import com.rarely.dld.adapter.info.WeaponRecyclerAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.bean.BaseInfoEntity;
import com.rarely.dld.bean.BaseStatusEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.base.BadgesEntity;
import com.rarely.dld.bean.base.CombatEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.bean.base.MaxiCostumeEntity;
import com.rarely.dld.bean.base.MercenaryEntity;
import com.rarely.dld.bean.base.SkillEntity;
import com.rarely.dld.bean.base.StatusEntity;
import com.rarely.dld.bean.base.WeaponEntity;
import com.rarely.dld.bean.base.WeaponStatusEntity;
import com.rarely.dld.bean.enhance.PureEssenceEntity;
import com.rarely.dld.bean.enhance.PureEssenceSkillEntity;
import com.rarely.dld.component.CustomDialog;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.BaseInfoCallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.BaseInfoSearch;
import com.rarely.dld.intf.WuLinSearch;
import com.rarely.dld.intf.impl.BaseInfoSearchImpl;
import com.rarely.dld.intf.impl.WuLinSearchImpl;
import com.rarely.dld.util.ToastUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class BaseInfoActivity extends BaseActivity implements View.OnClickListener {

    private static final String QQ_EXTRA = "qq";
    private static final int REQUEST_STORAGE_PERMISSION = 1001;
    private TextView baseInfoView, tierInfoView, factionInfoView, infoAttribute, infoCombatTop, infoCombatLeft, infoCombatRight, infoMercenary, infoMercenaryAll, infoMercenaryAllList;
    private EditText etQq;
    private RecyclerView recyclerViewWeapons, recyclerViewBadges;
    private TextView tvBaseInfoSkill;
    private BaseInfoSearch baseInfoSearch;

    private WuLinSearch wuLinSearch = new WuLinSearchImpl();
    private RecyclerView baseInfoWeapon;
    //    private TextView infoWeapon;
    private TextView baseInfoSkill, baseInfoMaxi, baseInfoPureEssence,infoCt;
    private RecyclerView baseInfoBadges, infoRelation;
    private Handler handler;
    private View contentView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base_info);

        contentView = getLayoutInflater().inflate(R.layout.dialog_bottom_sheet, null);
        addToolBar();
        handler = new Handler(Looper.getMainLooper());

        baseInfoSearch = new BaseInfoSearchImpl();
        baseInfoWeapon = findViewById(R.id.base_info_weapons);
        baseInfoBadges = findViewById(R.id.base_info_badges);
        baseInfoSkill = findViewById(R.id.base_info_skill);
        infoCt = findViewById(R.id.info_ct);
//        infoWeapon = findViewById(R.id.info_weapon);
        infoAttribute = findViewById(R.id.info_attribute);
        infoCombatTop = findViewById(R.id.info_combat_top);
        infoCombatLeft = findViewById(R.id.info_combat_left);
        infoCombatRight = findViewById(R.id.info_combat_right);
        infoRelation = findViewById(R.id.base_info_relation);
        baseInfoMaxi = findViewById(R.id.base_info_maxi);
        baseInfoPureEssence = findViewById(R.id.base_info_pure_essence);
        infoMercenary = findViewById(R.id.info_mercenary);
        infoMercenaryAll = findViewById(R.id.info_mercenary_all);
        infoMercenaryAllList = findViewById(R.id.info_mercenary_all_list);

        initializeViews();
        handleIntentExtras();
        setupListeners();
        searchBaseInfo();
//        ScrollView scrollView = findViewById(R.id.scroll_view);

        deleteRecursive();
    }

//    private void addToolBar() {
//        ActionBar actionBar = getSupportActionBar();
//        if (actionBar != null) {
//            actionBar.setDisplayShowTitleEnabled(true); // 显示标题
//            actionBar.setDisplayUseLogoEnabled(false); // 不显示 logo
//            actionBar.setDisplayHomeAsUpEnabled(true); // 显示返回按钮
//            actionBar.setHomeButtonEnabled(true); // 启用返回按钮
//
//            // 创建自定义视图
//            LinearLayout customView = (LinearLayout) getLayoutInflater().inflate(R.layout.custom_action_button, null);
//            LinearLayout customButton = customView.findViewById(R.id.sharePage);
//
//            // 设置点击事件
//            customButton.setOnClickListener(v -> {
//                // 自定义按钮点击事件
//                // ...
//                View contentView = findViewById(R.id.base_info_layout);
//                ImageView watermarkView = findViewById(R.id.watermark_view); // Add ImageView for watermark
//                captureScrollViewScreenshot(contentView, watermarkView);
//
//            });
//
//            // 添加自定义视图到 ActionBar
//            actionBar.setCustomView(customView, new ActionBar.LayoutParams(
//                    ActionBar.LayoutParams.WRAP_CONTENT,
//                    ActionBar.LayoutParams.WRAP_CONTENT,
//                    Gravity.RIGHT));
//
//            // 设置显示自定义视图
//            actionBar.setDisplayShowCustomEnabled(true);
//
//        }
//    }
private void addToolBar() {
    ActionBar actionBar = getSupportActionBar();
    if (actionBar != null) {
        actionBar.setDisplayShowTitleEnabled(true);
        actionBar.setDisplayUseLogoEnabled(false);
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setHomeButtonEnabled(true);

        // 创建自定义视图
        LinearLayout customView = (LinearLayout) getLayoutInflater().inflate(R.layout.custom_action_button, null);
        LinearLayout customButton = customView.findViewById(R.id.sharePage);

        // 设置点击事件
        customButton.setOnClickListener(v -> {
            // 检查存储权限
            View contentView = findViewById(R.id.base_info_layout);
            ImageView watermarkView = findViewById(R.id.watermark_view);
            captureScrollViewScreenshot(contentView, watermarkView);
        });

        // 添加自定义视图到 ActionBar
        actionBar.setCustomView(customView, new ActionBar.LayoutParams(
                ActionBar.LayoutParams.WRAP_CONTENT,
                ActionBar.LayoutParams.WRAP_CONTENT,
                Gravity.RIGHT));

        actionBar.setDisplayShowCustomEnabled(true);
    }
}


    private void deleteRecursive() {
        try {
            // 获取缓存目录
            File cacheDir = getCacheDir();
            // 指定 images 文件夹
            File imagesDir = new File(cacheDir, "images");
            // 确保 images 文件夹存在
            if (imagesDir.exists() && imagesDir.isDirectory()) {
                // 获取所有文件
                File[] files = imagesDir.listFiles();
                if (files != null) {
                    for (File file : files) {
                        // 删除文件
                        file.delete();
                    }
                }
            }
        } catch (Exception e) {
            Log.d("FileDeletion", "File could not be deleted");
        }
    }

    private void captureScrollViewScreenshot(final View scrollView, final ImageView watermarkView) {
        // 检查并请求存储权限（Android 6.0+）
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            if (checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                // 请求存储权限
                requestPermissions(new String[]{
                        android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                        android.Manifest.permission.READ_EXTERNAL_STORAGE
                }, REQUEST_STORAGE_PERMISSION);
                return;
            }
        }

        // 显示正在处理提示
        Toast.makeText(this, "正在生成截图...", Toast.LENGTH_SHORT).show();

        scrollView.post(() -> {
            int width = scrollView.getWidth();
            int height = scrollView.getHeight();

            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(Color.WHITE);

            // 绘制 ScrollView 内容到位图中
            scrollView.scrollTo(0, 0);
            scrollView.draw(canvas);

            // 添加水印
            Drawable drawable = watermarkView.getDrawable();
            if (drawable != null) {
                Bitmap watermarkBitmap = drawableToBitmap(drawable);
                int watermarkSize = dpToPx(30); // 水印大小 30dp
                Bitmap resizedWatermark = Bitmap.createScaledBitmap(watermarkBitmap, watermarkSize, watermarkSize, false);

                // 计算水印的位置，使其靠近右上角
                int rightMargin = dpToPx(70); // 从右边缘的距离
                int topMargin = dpToPx(70);   // 从顶部边缘的距离
                int leftMargin = bitmap.getWidth() - resizedWatermark.getWidth() - rightMargin;
                int topMarginForWatermark = topMargin;

                canvas.drawBitmap(resizedWatermark, leftMargin, topMarginForWatermark, null);
            }

            // 保存位图到外部存储公共目录（更可靠的方式）
            File imagesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            imagesDir.mkdirs();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            String fileName = "Share" + dateFormat.format(new Date()) + ".png";
            File file = new File(imagesDir, fileName);

            try (FileOutputStream stream = new FileOutputStream(file)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);

                // 分享位图
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("image/png");

                // 使用 FileProvider 生成内容 URI
                Uri uri = FileProvider.getUriForFile(
                        scrollView.getContext(),
                        "com.rarely.dld.fileprovider",
                        file
                );

                shareIntent.putExtra(Intent.EXTRA_STREAM, uri);

                // 关键：添加权限授予标志
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                // 更全面的权限授予方式
                List<ResolveInfo> resInfoList = getPackageManager().queryIntentActivities(
                        shareIntent, PackageManager.MATCH_DEFAULT_ONLY);
                for (ResolveInfo resolveInfo : resInfoList) {
                    String packageName = resolveInfo.activityInfo.packageName;
                    grantUriPermission(packageName, uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                }

                scrollView.getContext().startActivity(Intent.createChooser(shareIntent, "分享截图"));
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "截图保存失败: " + e.getMessage(), Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "分享失败: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }


//    private void captureScrollViewScreenshot(final View scrollView, final ImageView watermarkView) {
//        // Measure the full content height
//        scrollView.post(() -> {
//
//            int width = scrollView.getWidth();
//            int height = scrollView.getHeight();
////            int bitmapWidth = scrollView.getWidth();
////            int bitmapHeight = totalHeight;
////            int extraPadding = dpToPx(20); // 增加边距值以避免图像太靠边
////            Bitmap bitmap = Bitmap.createBitmap(bitmapWidth + 2 * extraPadding, bitmapHeight + 2 * extraPadding, Bitmap.Config.ARGB_8888);
//            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
//            Canvas canvas = new Canvas(bitmap);
//            canvas.drawColor(Color.WHITE);
//            // 绘制 ScrollView 内容到位图中
////            canvas.translate(extraPadding, extraPadding);
//            scrollView.scrollTo(0, 0);
//            scrollView.draw(canvas);
//
//            // Add watermark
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
////            // 裁剪顶部 30dp
////            int topOffset = dpToPx(0);
////            Bitmap croppedBitmap = Bitmap.createBitmap(bitmap, 0, topOffset, bitmap.getWidth(), bitmap.getHeight() - topOffset);
//////            saveScreenshot(croppedBitmap);
//
//            // 保存位图到缓存文件
//            File cachePath = new File(scrollView.getContext().getCacheDir(), "images");
//            cachePath.mkdirs();
//            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
//            String fileName = "Share" + dateFormat.format(new Date()) + ".png";
//            File file = new File(cachePath, fileName);
//            try (FileOutputStream stream = new FileOutputStream(file)) {
//                bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//            // 分享位图
//            Intent shareIntent = new Intent(Intent.ACTION_SEND);
//            shareIntent.setType("image/png");
//            Uri uri = FileProvider.getUriForFile(scrollView.getContext(), "com.rarely.dld.fileprovider", file);
//            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
//            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
//            scrollView.getContext().startActivity(Intent.createChooser(shareIntent, "Share image via"));
//        });
//    }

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

    private int getTotalHeight(ScrollView scrollView) {
        // Measure the total height of all child views
        int totalHeight = 0;
        for (int i = 0; i < scrollView.getChildCount(); i++) {
            View child = scrollView.getChildAt(i);
            totalHeight += child.getHeight();
        }
        return totalHeight;
    }

    //
//    private void saveScreenshot(Bitmap bitmap) {
//        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "screenshot.png");
//        try (FileOutputStream out = new FileOutputStream(file)) {
//            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
//            Toast.makeText(this, "Screenshot saved to " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
//        } catch (IOException e) {
//            e.printStackTrace();
//            Toast.makeText(this, "Failed to save screenshot", Toast.LENGTH_SHORT).show();
//        }
//    }
//
//    private void captureScreenshot() {
//        View rootView = findViewById(R.id.base_info_layout);
//        Bitmap bitmap = Bitmap.createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.ARGB_8888);
//        PixelCopy.request(getWindow(), bitmap, copyResult -> {
//            if (copyResult == PixelCopy.SUCCESS) {
//                saveScreenshot(bitmap);
//            } else {
//                show("Failed to capture screenshot");
//            }
//        }, new Handler(Looper.getMainLooper()));
//    }
    private void show(String msg) {
        runOnUiThread(() -> {
            ToastUtils.show(this, msg);
        });
    }


    private void initializeViews() {
        baseInfoView = findViewById(R.id.info_base);
        tierInfoView = findViewById(R.id.info_tier);
        factionInfoView = findViewById(R.id.info_faction);

        etQq = findViewById(R.id.search_qq);
        recyclerViewWeapons = findViewById(R.id.base_info_weapons);
        recyclerViewBadges = findViewById(R.id.base_info_badges);
//        tvInfoWeapon = findViewById(R.id.info_weapon);
        tvBaseInfoSkill = findViewById(R.id.base_info_skill);
    }

    private void handleIntentExtras() {
        String qq = getIntent().getStringExtra(QQ_EXTRA);
        if (qq != null) {
            etQq.setText(qq);
        }
    }

    private void setupListeners() {
        findViewById(R.id.search_btn).setOnClickListener(this);
        findViewById(R.id.search_parse).setOnClickListener(this);
        findViewById(R.id.add_wulin).setOnClickListener(this);
        findViewById(R.id.add_user).setOnClickListener(this);
        findViewById(R.id.delete_user).setOnClickListener(this);
        infoMercenaryAll.setOnClickListener(v -> {
            infoMercenaryAll.setVisibility(View.GONE);
            infoMercenaryAllList.setVisibility(View.VISIBLE);
        });
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.search_btn) {
            searchBaseInfo();
        } else if (id == R.id.search_parse) {
            pasteText();
        } else if (id == R.id.add_wulin) {
            wuLinSearch.saveWuLinQQ(etQq.getText().toString(), new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity result) {
                    show((String) result.getData());
                }

                @Override
                public void onFailure(ResultEntity obj) {
                    show("添加失败");
                }
            });
        } else if (id == R.id.add_user) {
            baseInfoSearch.addUser(etQq.getText().toString(), new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity result) {
                    show(result.getMsg());
                }

                @Override
                public void onFailure(ResultEntity obj) {
                    show("添加失败");
                }
            });
        } else if (id == R.id.delete_user) {
            CustomDialog customDialog = new CustomDialog(BaseInfoActivity.this, 1);
            customDialog.setMessage("确定要删除" + etQq.getText().toString() + "？<br/><br/>");
            customDialog.setConfirmClickListener(v1 -> {
                customDialog.dismiss();
                // 在确认按钮点击时执行的操作
                baseInfoSearch.deleteUser(etQq.getText().toString(), new MyCallBack() {
                    @Override
                    public void onSuccess(ResultEntity result) {
                        show(result.getMsg());
                    }

                    @Override
                    public void onFailure(ResultEntity obj) {
                        show("删除失败");
                    }
                });
            });
            customDialog.show();
        }
    }

    private void getBaseInfoMethod() {
        baseInfoSearch.getBaseInfo(etQq.getText().toString(), new BaseInfoCallBack() {
            @Override
            public void onSuccess(BaseInfoEntity baseInfoEntity) {
                if (baseInfoEntity.isResult()) {
                    setInfo(baseInfoEntity);
                } else {
                    if (!baseInfoEntity.getMsg().contains("授权")) {
                        getBaseInfoMethod();
                    } else {
                        errorShow(baseInfoEntity.getMsg());
                    }
                }
            }

            @Override
            public void onFailure(BaseInfoEntity obj) {
//                errorShow(obj.getMsg());
                getBaseInfoMethod();
            }
        });
    }

    private void getBaseStatusMethod() {
        baseInfoSearch.getBaseStatus(etQq.getText().toString(), new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity result) {
                if (result.isSuccess()) {
                    setBaseStatus((BaseStatusEntity) result.getData());
                } else {
//                    if (result.getMsg().contains("系统繁忙")) {
                    getBaseStatusMethod();
//                    } else {
//                        errorShow(result.getMsg());
//                    }
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {
                getBaseStatusMethod();
            }
        });
    }

    private void getBaseCombatMethod() {
        baseInfoSearch.getBaseCombat(etQq.getText().toString(), new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity result) {
                if (result.isSuccess()) {
                    setBaseCombat((CombatEntity) result.getData());
                } else {
//                    if (result.getMsg().contains("系统繁忙")) {
                    getBaseCombatMethod();
//                    } else {
//                        errorShow(result.getMsg());
//                    }
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {
//                errorShow(obj.getMsg());
                getBaseCombatMethod();
            }
        });
    }

    private void getMaxiCostumeMethod() {
        baseInfoSearch.getMaxiCostume(etQq.getText().toString(), new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity result) {
                if (result.isSuccess()) {
                    setMaxiCostume((List<MaxiCostumeEntity>) result.getData());
                } else {
//                    if (result.getMsg().contains("系统繁忙")) {
                    getMaxiCostumeMethod();
//                    } else {
//                        errorShow(result.getMsg());
//                    }
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {

                getMaxiCostumeMethod();
//                errorShow(obj.getMsg());
            }
        });
    }

    private void getPureEssenceMethod() {
        baseInfoSearch.getPureEssence(etQq.getText().toString(), new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity result) {
                if (result.isSuccess()) {
                    setPureEssence((List<PureEssenceEntity>) result.getData());
                } else {
//                    if (result.getMsg().contains("系统繁忙")) {
                    getPureEssenceMethod();
//                    } else {
//                        errorShow(result.getMsg());
//                    }
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {
//                errorShow(obj.getMsg());
                getPureEssenceMethod();
            }
        });
    }


    // ... existing code ...
    private void getAllFuShi(MyCallBack finalCallback) {
        getAllFuShiWithRetry(finalCallback, 5); // 最大重试5次，确保全部成功
    }
    
    private void getAllFuShiWithRetry(MyCallBack finalCallback, int maxRetries) {
        List<KeyValueEntity> fsList = new ArrayList<>();
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failCount = new AtomicInteger(0);
        AtomicInteger retryCount = new AtomicInteger(0);
        int totalRequests = 4;
        
        // 存储所有请求类型，用于重试管理
        List<String> allTypes = Arrays.asList("2", "8", "1", "16");
        Set<String> successfulTypes = new HashSet<>();
        Set<String> failedTypes = new HashSet<>(allTypes);
        
        MyCallBack createCallback = new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                if (obj.isSuccess() && obj.getData() != null) {
                    fsList.addAll((Collection<? extends KeyValueEntity>) obj.getData());
                }
                int currentSuccess = successCount.incrementAndGet();
                
                // 检查是否所有请求都完成了
                if (currentSuccess + failCount.get() == totalRequests) {
                    handleCompletion(finalCallback, fsList, successfulTypes, failedTypes, 
                                   maxRetries, retryCount, allTypes);
                }
            }
            
            @Override
            public void onFailure(ResultEntity obj) {
                int currentFail = failCount.incrementAndGet();
                
                // 检查是否所有请求都完成了
                if (successCount.get() + currentFail == totalRequests) {
                    handleCompletion(finalCallback, fsList, successfulTypes, failedTypes, 
                                   maxRetries, retryCount, allTypes);
                }
            }
        };
        
        // 发起所有请求
        requestAllFuShi(createCallback, successfulTypes, failedTypes);
    }
    
    private void requestAllFuShi(MyCallBack callback, Set<String> successfulTypes, Set<String> failedTypes) {
        String[] types = {"2", "8", "1", "16"};
        for (String type : types) {
            final String currentType = type;
            baseInfoSearch.getWeaponFuShi(type, new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    if (obj.isSuccess() && obj.getData() != null) {
                        successfulTypes.add(currentType);
                        failedTypes.remove(currentType);
                    } else {
                        failedTypes.add(currentType);
                        successfulTypes.remove(currentType);
                    }
                    callback.onSuccess(obj);
                }
                
                @Override
                public void onFailure(ResultEntity obj) {
                    failedTypes.add(currentType);
                    successfulTypes.remove(currentType);
                    callback.onFailure(obj);
                }
            });
        }
    }
    
    private void handleCompletion(MyCallBack finalCallback, List<KeyValueEntity> fsList,
                                Set<String> successfulTypes, Set<String> failedTypes,
                                int maxRetries, AtomicInteger retryCount, List<String> allTypes) {
        
        // 检查是否所有请求都成功
        if (successfulTypes.size() == allTypes.size()) {
            // 全部成功
            ResultEntity finalResult = new ResultEntity();
            finalResult.setSuccess(true);
            finalResult.setData(fsList);
            if (retryCount.get() > 0) {
                finalResult.setMsg("重试" + retryCount.get() + "次后全部成功");
            } else {
                finalResult.setMsg("首次请求全部成功");
            }
            finalCallback.onSuccess(finalResult);
        } else if (retryCount.get() >= maxRetries) {
            // 达到最大重试次数仍未全部成功
            ResultEntity finalResult = new ResultEntity();
            finalResult.setSuccess(false);
            finalResult.setData(fsList);
            finalResult.setMsg("重试" + maxRetries + "次后仍有失败，失败类型: " + String.join(",", new ArrayList<>(failedTypes)));
            finalCallback.onFailure(finalResult);
        } else {
            // 有失败且还能重试，执行指数退避重试
            retryFailedRequests(failedTypes, finalCallback, maxRetries, retryCount, 
                              fsList, successfulTypes, allTypes);
        }
    }
    
    private void retryFailedRequests(Set<String> failedTypes, MyCallBack finalCallback,
                                   int maxRetries, AtomicInteger retryCount,
                                   List<KeyValueEntity> fsList, Set<String> successfulTypes, 
                                   List<String> allTypes) {
        retryCount.incrementAndGet();
        
        // 指数退避延迟（毫秒）
        int delay = (int) (Math.pow(2, retryCount.get()) * 1000 + Math.random() * 1000);
        
        handler.postDelayed(() -> {
            Set<String> newSuccessfulTypes = new HashSet<>(successfulTypes);
            Set<String> newFailedTypes = new HashSet<>(failedTypes);
            
            AtomicInteger retrySuccessCount = new AtomicInteger(0);
            AtomicInteger retryFailCount = new AtomicInteger(0);
            int retryTotal = failedTypes.size();
            List<KeyValueEntity> retryResults = new ArrayList<>();
            
            MyCallBack retryCallback = new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    if (obj.isSuccess() && obj.getData() != null) {
                        retryResults.addAll((Collection<? extends KeyValueEntity>) obj.getData());
                        retrySuccessCount.incrementAndGet();
                    } else {
                        retryFailCount.incrementAndGet();
                    }
                    
                    if (retrySuccessCount.get() + retryFailCount.get() == retryTotal) {
                        // 将重试成功的数据合并到主列表
                        fsList.addAll(retryResults);
                        handleRetryCompletion(finalCallback, fsList, newSuccessfulTypes, newFailedTypes,
                                            maxRetries, retryCount, allTypes);
                    }
                }
                
                @Override
                public void onFailure(ResultEntity obj) {
                    retryFailCount.incrementAndGet();
                    
                    if (retrySuccessCount.get() + retryFailCount.get() == retryTotal) {
                        handleRetryCompletion(finalCallback, fsList, newSuccessfulTypes, newFailedTypes,
                                            maxRetries, retryCount, allTypes);
                    }
                }
            };
            
            // 重新发起失败的请求
            for (String type : failedTypes) {
                final String currentType = type;
                baseInfoSearch.getWeaponFuShi(type, new MyCallBack() {
                    @Override
                    public void onSuccess(ResultEntity obj) {
                        if (obj.isSuccess() && obj.getData() != null) {
                            newSuccessfulTypes.add(currentType);
                            newFailedTypes.remove(currentType);
                        }
                        retryCallback.onSuccess(obj);
                    }
                    
                    @Override
                    public void onFailure(ResultEntity obj) {
                        newFailedTypes.add(currentType);
                        newSuccessfulTypes.remove(currentType);
                        retryCallback.onFailure(obj);
                    }
                });
            }
        }, delay);
    }
    
    private void handleRetryCompletion(MyCallBack finalCallback, List<KeyValueEntity> fsList,
                                     Set<String> successfulTypes, Set<String> failedTypes,
                                     int maxRetries, AtomicInteger retryCount, List<String> allTypes) {
        
        if (successfulTypes.size() == allTypes.size()) {
            // 重试后全部成功
            ResultEntity finalResult = new ResultEntity();
            finalResult.setSuccess(true);
            finalResult.setData(fsList);
            finalResult.setMsg("重试" + retryCount.get() + "次后全部成功");
            finalCallback.onSuccess(finalResult);
        } else if (retryCount.get() >= maxRetries) {
            // 达到最大重试次数
            ResultEntity finalResult = new ResultEntity();
            finalResult.setSuccess(false);
            finalResult.setData(fsList);
            finalResult.setMsg("重试" + maxRetries + "次后仍有失败，失败类型: " + String.join(",", new ArrayList<>(failedTypes)));
            finalCallback.onFailure(finalResult);
        } else {
            // 继续重试
            retryFailedRequests(failedTypes, finalCallback, maxRetries, retryCount, 
                              fsList, successfulTypes, allTypes);
        }
    }
// ... existing code ...


    private void getMercenaryMethod() {
        baseInfoSearch.getMercenary(etQq.getText().toString(), new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity result) {
                if (result.isSuccess()) {
                    setMercenary((List<MercenaryEntity>) result.getData());
                } else {
//                    if (!result.getMsg().contains("授权")) {
                    getMercenaryMethod();
//                    } else {
//                        errorShow(result.getMsg());
//                    }
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {
//                errorShow(obj.getMsg());
                getMercenaryMethod();
            }
        });
    }

    private void searchBaseInfo() {
        resetVisibility();
        getMercenaryMethod();
        getBaseInfoMethod();
        getBaseStatusMethod();
        handler.postDelayed(() -> getBaseCombatMethod(), 400);
        handler.postDelayed(() -> {
            getMaxiCostumeMethod();
            getPureEssenceMethod();
        }, 200);
    }

    private void setPureEssence(List<PureEssenceEntity> pureEssenceEntity) {
        StringBuilder text = new StringBuilder();
        text.append("\n******专精******\n");
        for (int i = 0; i < pureEssenceEntity.size(); i++) {
            PureEssenceEntity entity = pureEssenceEntity.get(i);
            text.append(entity.getType_name().substring(0, 2)).append("(").append(entity.getStage()).append("-").append(entity.getLevel()).append(")");
            if (entity.getStorages() != null && entity.getStorages().size() > 0) {
                for (PureEssenceSkillEntity skill : entity.getStorages()) {
                    text.append("(").append(skill.getWeapon_name()).append(" ").append(skill.getStorage_level()).append(")");
                }
            }
            text.append("\n");
        }
        runOnUiThread(() -> {
            baseInfoPureEssence.setVisibility(View.VISIBLE);
            baseInfoPureEssence.setText(text.toString());
        });
    }

    private void setMercenary(List<MercenaryEntity> mercenaryEntity) {
        runOnUiThread(() -> {
            StringBuilder text = new StringBuilder();
            text.append("出战佣兵: ");
            boolean isShow = false;
            for (MercenaryEntity entity : mercenaryEntity) {
                isShow = true;
                if ("1".equals(entity.getStatus())) {
                    text.append(entity.getName() + ";");
                }
            }
            if (isShow){
                if (text.length() > 7) {
                    showMercenaryModel(mercenaryEntity);
                }
                infoMercenaryAll.setVisibility(View.VISIBLE);
                infoMercenary.setVisibility(View.VISIBLE);
                infoMercenary.setText(text.toString());
            }
        });
    }

    private void setMaxiCostume(List<MaxiCostumeEntity> maxCostumeEntity) {
        StringBuilder text = new StringBuilder();
        text.append("******神装******\n");
        for (int i = 0; i < maxCostumeEntity.size(); i++) {
            if (i % 2 == 0) {
                MaxiCostumeEntity entity = maxCostumeEntity.get(i);
                text.append(entity.getMagic_outfit_name() + "(" + entity.getLevel() + ")");
                if (entity.getSkills() != null && entity.getSkills().size() > 0) {
                    for (SkillEntity skill : entity.getSkills()) {
                        text.append("(" + skill.getName() + skill.getStar() + (skill.getXian() > 0 ? " +" + skill.getXian() : "") + ")");
                    }
                }
                text.append("\n");
            }
        }
        runOnUiThread(() -> {
            baseInfoMaxi.setVisibility(View.VISIBLE);
            baseInfoMaxi.setText(text.toString());
        });
    }

    private void errorShow(@NonNull String errorMsg) {
        baseInfoView.post(() -> {
            baseInfoView.setVisibility(View.VISIBLE);
            baseInfoView.setText(errorMsg);
        });
    }


    private void setInfo(BaseInfoEntity baseInfoEntity) {
        setBaseInfo(baseInfoEntity);
        setBadges(baseInfoEntity.getBadges());
        setWeapons(baseInfoEntity.getWeapon());
        setSkills(baseInfoEntity.getSkill());
        setInfoRelation(baseInfoEntity);
    }

    private void setInfoRelation(BaseInfoEntity baseInfoEntity) {

        List<KeyValueEntity> keys = new ArrayList<>();
        if (baseInfoEntity.getMarry().getValue() != null && !"".equals(baseInfoEntity.getMarry().getValue())) {
            keys.add(baseInfoEntity.getMarry());
        }
        if (baseInfoEntity.getShifu().getValue() != null && !"".equals(baseInfoEntity.getShifu().getValue())) {
            keys.add(baseInfoEntity.getShifu());
        }
        if (baseInfoEntity.getTudi().size() > 0) {
            for (int i = 0; i < baseInfoEntity.getTudi().size(); i++) {
                keys.add(baseInfoEntity.getTudi().get(i));
            }
        }
        if (baseInfoEntity.getBrother().size() > 0) {
            for (int i = 0; i < baseInfoEntity.getBrother().size(); i++) {
                keys.add(baseInfoEntity.getBrother().get(i));
            }
        }

        if (keys.size() > 0) {
            GridLayoutManager layoutManager = new GridLayoutManager(this, 1);
            RelationRecyclerAdapter adapter = new RelationRecyclerAdapter(keys, this);
            adapter.setOnItemClickCallback(position -> {
                etQq.setText(keys.get(position).getValue());
                searchBaseInfo();
            });
            runOnUiThread(() -> {
                infoRelation.setVisibility(View.VISIBLE);
                infoRelation.setLayoutManager(layoutManager);

                infoRelation.setAdapter(adapter);
            });
        }
    }

    private void setBaseInfo(BaseInfoEntity baseInfoEntity) {
        String text = String.format("******基本信息******\n昵称: %s(%s)  性别：%s\n等级: %s(%s/%s)", baseInfoEntity.getName(),
                baseInfoEntity.getQq(), baseInfoEntity.getSex() == 1 ? "MM" : "GG", baseInfoEntity.getLevel(),
                baseInfoEntity.getExp() - baseInfoEntity.getBeginexp(),
                baseInfoEntity.getExp() - baseInfoEntity.getBeginexp() + baseInfoEntity.getMaxexp()
//
        );

        StringBuilder tempText = new StringBuilder();
        tempText.append(String.format("%s \n达人: %s 级\n帮派: %s(%s) Lv%s\n职位: %s\n", baseInfoEntity.getJoinground(), baseInfoEntity.getDarenflag(), baseInfoEntity.getFactionname(), baseInfoEntity.getFactionid(),
                baseInfoEntity.getFactionlvl(), baseInfoEntity.getIsboss()));
        if (!"".equals(baseInfoEntity.getAttrtitle()) && baseInfoEntity.getAttrtitle() != null) {
            tempText.append(baseInfoEntity.getAttrtitle() + ": " + baseInfoEntity.getAttrtitleDesc().substring(baseInfoEntity.getAttrtitleDesc().indexOf("：") + 1) + "\n");
        }
        for (StatusEntity s : baseInfoEntity.getStatuses()) {
            if(s.getName().contains("神来拳套")) {
                tempText.append(s.getName() + ": " + s.getDesc().substring(s.getDesc().indexOf("：") + 1).replace("。", "") + "\n");
            }else{
                tempText.append(s.getName() + ": " + s.getTimes() + "\n");
            }
        }
        runOnUiThread(() -> {
            baseInfoView.setVisibility(View.VISIBLE);
            baseInfoView.setText(text);
            factionInfoView.setVisibility(View.VISIBLE);
            factionInfoView.setText(tempText.toString());
        });
    }

    private void setBaseCombat(CombatEntity combatEntity) {
        StringBuilder builderTop = new StringBuilder();
        builderTop.append("******战斗力明细******\n");
        builderTop.append("综合战斗力：").append(combatEntity.getTotal()).append("\n");
        builderTop.append("排名：").append(combatEntity.getPer()).append("【").append(combatEntity.getRankname()).append("】");
        StringBuilder builderLeft = new StringBuilder();
        builderLeft.append("武器：").append(combatEntity.getWeapon()).append("\n");
        builderLeft.append("技能：").append(combatEntity.getSkill()).append("\n");
        builderLeft.append("经脉：").append(combatEntity.getMerid()).append("\n");
        builderLeft.append("佣兵：").append(combatEntity.getMercenary()).append("\n");
        builderLeft.append("等级：").append(combatEntity.getLevel()).append("\n");
        builderLeft.append("神装：").append(combatEntity.getOutfit_fc_bonus()).append("\n");
        builderLeft.append("专精：").append(combatEntity.getWeapon_spe_bonus()).append("\n");
        builderLeft.append("星盘：").append(combatEntity.getAstrolabe_bonus()).append("\n");
        builderLeft.append("觉醒：").append(combatEntity.getAbyss_tide_bonus()).append("\n");
        builderLeft.append("奥义：").append(combatEntity.getBlack_smith_bonus()).append("\n");
        builderLeft.append("神魔：").append(combatEntity.getAncient_god_bonus()).append("\n");
        builderLeft.append("符石：").append(combatEntity.getWeapon_god_bonus()).append("\n");
        builderLeft.append("神将：").append(combatEntity.getGodly_general_bonus()).append("\n");
        builderLeft.append("乱斗：").append(combatEntity.getLuandou_bonus()).append("\n");
        builderLeft.append("封印：").append(combatEntity.getWeapon_seal_bonus()).append("\n");
        builderLeft.append("帮派印记：").append(combatEntity.getFacsig_bonus()).append("\n");
        builderLeft.append("飞升：").append(combatEntity.getAscend_heaven_bonus()).append("\n");
        builderLeft.append("附魔：").append(combatEntity.getEnchant_bonus()).append("\n");
        builderLeft.append("侠客岛：").append(combatEntity.getKnight_island_bonus()).append("\n");
        builderLeft.append("世界树：").append(combatEntity.getWorld_tree_bonus()).append("\n");
        StringBuilder builderRight = new StringBuilder();
        builderRight.append("魂珠：").append(combatEntity.getInlaied()).append("\n");
        builderRight.append("帮修：").append(combatEntity.getFactionTrainSkill()).append("\n");
        builderRight.append("五行：").append(combatEntity.getFive()).append("\n");
        builderRight.append("助阵：").append(combatEntity.getFormation()).append("\n");
        builderRight.append("徒弟：").append(combatEntity.getDis()).append("\n");
        builderRight.append("达人：").append(combatEntity.getVip()).append("\n");
        builderRight.append("徽章：").append(combatEntity.getBadges_bonus()).append("\n");
        builderRight.append("铭刻：").append(combatEntity.getInscription_bonus()).append("\n");
        builderRight.append("门派：").append(combatEntity.getSect_bonus()).append("\n");
        builderRight.append("元婴：").append(combatEntity.getDoppelganger_bonus()).append("\n");
        builderRight.append("佣兵天赋：").append(combatEntity.getMercenary_talent()).append("\n");
        builderRight.append("斗技：").append(combatEntity.getScene_skill_bonus()).append("\n");
        builderRight.append("称号：").append(combatEntity.getTitle_bonus()).append("\n");
        builderRight.append("侠士：").append(combatEntity.getWarriorinn_bonus()).append("\n");
        builderRight.append("铁匠铺：").append(combatEntity.getBlack_smith_bonus()).append("\n");
        builderRight.append("仙武：").append(combatEntity.getImmortals_bonus()).append("\n");
        builderRight.append("深渊：").append(combatEntity.getAbyss_tide_bonus()).append("\n");
        builderRight.append("头像：").append(combatEntity.getProfile_bonus()).append("\n");
        builderRight.append("时空遗迹：").append(combatEntity.getSpace_relic_bonus()).append("\n");
        builderRight.append("龙凤之境：").append(combatEntity.getDragon_phoenix_bonus()).append("\n");

        runOnUiThread(() -> {
            infoCombatTop.setVisibility(View.VISIBLE);
            infoCombatTop.setText(builderTop.toString());
            infoCombatLeft.setVisibility(View.VISIBLE);
            infoCombatLeft.setText(builderLeft.toString());
            infoCombatRight.setVisibility(View.VISIBLE);
            infoCombatRight.setText(builderRight.toString());
        });
    }


    private void setBaseStatus(BaseStatusEntity baseInfoEntity) {
        StringBuilder tempText = new StringBuilder();
        tempText.append("战斗力：" + baseInfoEntity.getCombat() + "\n");
        for (KeyValueEntity s : baseInfoEntity.getBaseattr()) {
            if (!s.getKey().contains("伤")) {
                String[] temp = s.getValue().split(" \\+ ");
                if (temp.length != 2) {
                    tempText.append(s.getKey() + ": " + s.getValue()+"\n");
                }else {
                    tempText.append(s.getKey() + ": " + s.getValue() + " = " + (Integer.valueOf(temp[0]) + Integer.valueOf(temp[1])) + "\n");
                }
            }
            if (s.getKey().contains("伤")) {
                tempText.append(s.getKey() + ": " + s.getValue() + "\n");
            }
        }
        tempText.append("门派：").append(baseInfoEntity.getMenpai().get(0).getValue()).append("\n竞技：").append(baseInfoEntity.getArena_rank());

        StringBuilder weaponText = new StringBuilder();
        weaponText.append("******属性******<br/>");
        WeaponStatusEntity weaponStatus = baseInfoEntity.getWeaponStatus();

        weaponText.append("命中率/武器闪避率<br/>");
        for (int i = 0; i < weaponStatus.getWeapon_hit().size(); i++) {
            KeyValueEntity m = weaponStatus.getWeapon_hit().get(i);
            KeyValueEntity s = weaponStatus.getWeapon_miss().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
        }
        for (int i = 0; i < weaponStatus.getSuhit().size(); i++) {
            KeyValueEntity m = weaponStatus.getSuhit().get(i);
            KeyValueEntity s = weaponStatus.getSumiss().get(i);
            weaponText.append("\t"+m.getKey().replace("命中率","")).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
        }
        weaponText.append("暴击率/抗暴击率<br/>");
        for (int i = 0; i < weaponStatus.getWeapon_crit().size(); i++) {
            KeyValueEntity m = weaponStatus.getWeapon_crit().get(i);
            KeyValueEntity s = weaponStatus.getDec_weapon_crit().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
        }
        for (int i = 0; i < weaponStatus.getSucritrate().size(); i++) {
            KeyValueEntity m = weaponStatus.getSucritrate().get(i);
            KeyValueEntity s = weaponStatus.getDsucritrate().get(i);
            weaponText.append("\t"+m.getKey().replace("暴击率","")).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
        }
        weaponText.append("暴击伤害/抗暴击伤害<br/>");
        for (int i = 0; i < weaponStatus.getCrit_damage().size(); i++) {
            KeyValueEntity m = weaponStatus.getCrit_damage().get(i);
            KeyValueEntity s = weaponStatus.getDec_crit_damage().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
        }
        for (int i = 0; i < weaponStatus.getSucrit().size(); i++) {
            KeyValueEntity m = weaponStatus.getSucrit().get(i);
            KeyValueEntity s = weaponStatus.getDsucrit().get(i);
            weaponText.append("\t"+m.getKey().replace("暴击伤害","")).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
        }
        weaponText.append("伤害值/百分比/抗伤害值/百分比<br/>");
        for (int i = 0; i < weaponStatus.getWeapon_damage().size(); i++) {
            KeyValueEntity m = weaponStatus.getWeapon_damage().get(i);
            KeyValueEntity s = weaponStatus.getDec_weapon_damage().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
        }
        for (int i = 0; i < weaponStatus.getSudamage().size(); i++) {
            KeyValueEntity m = weaponStatus.getSudamage().get(i);
            KeyValueEntity s = weaponStatus.getDsudamage().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","")).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
        }
        StringBuilder weaponText2 = new StringBuilder("<span style='color:red;'>穿透/器穿透</span><br/>");
        weaponText.append("穿透/器穿透<br/>");
        for (int i = 0; i < weaponStatus.getWeapon_penetrate().size(); i++) {
            KeyValueEntity m = weaponStatus.getWeapon_penetrate().get(i);
            KeyValueEntity s = weaponStatus.getDec_weapon_penetrate().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","").replace("投掷型","投掷") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
            weaponText2.append("\t"+m.getKey().replace("武器","").replace("投掷型","投掷") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
        }
        for (int i = 0; i < weaponStatus.getSupenettration().size(); i++) {
            KeyValueEntity m = weaponStatus.getSupenettration().get(i);
            KeyValueEntity s = weaponStatus.getDec_supenettration().get(i);
            weaponText.append("\t"+m.getKey()).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
            weaponText2.append("\t"+m.getKey()).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
        }
        weaponText.append("韧性/抗韧性<br/>");
        for (int i = 0; i < weaponStatus.getWeapon_toughness().size(); i++) {
            KeyValueEntity m = weaponStatus.getWeapon_toughness().get(i);
            KeyValueEntity s = weaponStatus.getDec_weapon_toughness().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","").replace("投掷型","投掷") + ": " + m.getValue() + "/" + s.getValue() + "<br/>");
        }
        for (int i = 0; i < weaponStatus.getSutoughness().size(); i++) {
            KeyValueEntity m = weaponStatus.getSutoughness().get(i);
            KeyValueEntity s = weaponStatus.getDec_sutoughness().get(i);
            weaponText.append("\t"+m.getKey().replace("武器","").replace("投掷型","投掷")).append(": ").append(m.getValue()).append("/").append(s.getValue()).append("<br/>");
        }
        weaponText.append("腐蚀/抵抗<br/>");
        for (KeyValueEntity s : baseInfoEntity.getKuozhanattr()) {
            weaponText.append("\t"+s.getKey().replace("武器","").replace("投掷型","投掷")).append(": ").append(s.getValue()).append("<br/>");
        }

        runOnUiThread(() -> {
            infoAttribute.setVisibility(View.VISIBLE);
            infoAttribute.setText(Html.fromHtml(weaponText.toString(),Html.FROM_HTML_MODE_COMPACT));
            infoCt.setText(Html.fromHtml(weaponText2.toString(),Html.FROM_HTML_MODE_COMPACT));
            tierInfoView.setVisibility(View.VISIBLE);
            tierInfoView.setText(tempText.toString());
        });

    }

    private void setSkills(List<SkillEntity> skills) {
        StringBuilder skillValues = new StringBuilder();
        if (skills.size() > 0) {
            skillValues.append("<br/>******技能******<br/>");
            for (SkillEntity skill : skills) {
                skillValues.append(String.format("【%s】", skill.getName()));
                if (skill.getUpgrades() > 0 || skill.getXian() >= 0) {
                    skillValues.append(String.format("[%s%s]", skill.getUpgrades() > 0 ? "星" + skill.getStar() : "", skill.getXian() >= 0 ? "仙" + (skill.getXian() >= 5 ? "<span style=\"color:red\">" + skill.getXian() + "</span>" : skill.getXian()) : ""));
                }
            }
            runOnUiThread(() -> {
                baseInfoSkill.setVisibility(View.VISIBLE);
                baseInfoSkill.setText(Html.fromHtml(skillValues.toString(),Html.FROM_HTML_MODE_COMPACT));
            });
        }
    }

    // 武器
    private void setWeapons(List<WeaponEntity> weapons) {
        if (weapons.size() > 0) {
            // 异步获取符石信息
            if(etQq.getText().toString().equals(AuthInterceptor.getInstance().getQq())) {
                getAllFuShi(new MyCallBack() {
                    @Override
                    public void onSuccess(ResultEntity result) {
                        List<KeyValueEntity> weaponsKeyValue = (List<KeyValueEntity>) result.getData();
                        if (weaponsKeyValue != null && weaponsKeyValue.size() > 0) {
                            for (WeaponEntity weapon : weapons) {
                                for (KeyValueEntity m : weaponsKeyValue) {
                                    if (m.getKey().equals(weapon.getName())) {
                                        weapon.setKeyValueEntities(m.getKeyValueEntity());
                                    }
                                }
                            }
                        }
                        // 更新UI
                        updateWeaponUI(weapons);
                    }

                    @Override
                    public void onFailure(ResultEntity obj) {
                        // 即使获取符石信息失败，也要显示武器
                        updateWeaponUI(weapons);
                    }
                });
            }else{
                updateWeaponUI(weapons);
            }
        }
    }
    
    private void updateWeaponUI(List<WeaponEntity> weapons) {
        GridLayoutManager layoutManager = new GridLayoutManager(this, 1);
        WeaponRecyclerAdapter adapter = new WeaponRecyclerAdapter(weapons, this);
        runOnUiThread(() -> {
            baseInfoWeapon.setVisibility(View.VISIBLE);
            baseInfoWeapon.setLayoutManager(layoutManager);
            baseInfoWeapon.setAdapter(adapter);
        });
    }

    // 徽章
    private void setBadges(List<BadgesEntity> badges) {
        if (badges.size() > 0) {
            GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
            BadgesRecyclerAdapter adapter = new BadgesRecyclerAdapter(badges, this);
            runOnUiThread(() -> {
                baseInfoBadges.setVisibility(View.VISIBLE);
                baseInfoBadges.setLayoutManager(layoutManager);
                baseInfoBadges.setAdapter(adapter);
            });
        }
    }

    private void resetVisibility() {
        baseInfoView.post(() -> {
            baseInfoView.setVisibility(View.GONE);
            tierInfoView.setVisibility(View.GONE);
            factionInfoView.setVisibility(View.GONE);
            recyclerViewWeapons.setVisibility(View.GONE);
//            infoWeapon.setVisibility(View.GONE);
            tvBaseInfoSkill.setVisibility(View.GONE);
            recyclerViewBadges.setVisibility(View.GONE);
            infoAttribute.setVisibility(View.GONE);
            infoCombatTop.setVisibility(View.GONE);
            infoCombatLeft.setVisibility(View.GONE);
            infoCombatRight.setVisibility(View.GONE);
            infoRelation.setVisibility(View.GONE);
            baseInfoMaxi.setVisibility(View.GONE);
            infoMercenary.setVisibility(View.GONE);
            infoMercenaryAll.setVisibility(View.GONE);
            infoMercenaryAllList.setVisibility(View.GONE);
            baseInfoPureEssence.setVisibility(View.GONE);
        });
    }

    private void pasteText() {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard != null && clipboard.hasPrimaryClip()) {
            ClipData.Item item = clipboard.getPrimaryClip().getItemAt(0);
            String pasteText = item.getText().toString();
            etQq.setText(pasteText);
        }
    }


    private void showMercenaryModel(List<MercenaryEntity> mercenaryEntity) {
        runOnUiThread(() -> {

            StringBuilder htmlTextBuilder = new StringBuilder();
            for (MercenaryEntity mercenaryEntity1 : mercenaryEntity) {
                if (mercenaryEntity1.getLvl().equals("0")) {
                    htmlTextBuilder.append("<span style=\"color:gray\">");
                }
                htmlTextBuilder.append(mercenaryEntity1.getName());
                if (mercenaryEntity1.getTalent_max() > 0) {
                    if (mercenaryEntity1.getDebris_need().equals("0")) {
                        htmlTextBuilder.append("<span style=\"color:red\">");
                    } else {
                        htmlTextBuilder.append("<span>");
                    }
                    htmlTextBuilder.append("+").append(mercenaryEntity1.getTalent_max());
                    htmlTextBuilder.append("</span>");
                }
                htmlTextBuilder.append(" 悟性")
                        .append(mercenaryEntity1.getSavvy()).append(" 等级")
                        .append(mercenaryEntity1.getLvl()).append(" 战力")
                        .append(mercenaryEntity1.getPower()).append(" 碎片")
                        .append(mercenaryEntity1.getDebris()).append("/")
                        .append(mercenaryEntity1.getDebris_need())
                        .append("<br/>");
                if (mercenaryEntity1.getLvl().equals("0")) {
                    htmlTextBuilder.append("</span>");
                }
            }
            infoMercenaryAllList.setText(Html.fromHtml(htmlTextBuilder.toString(),Html.FROM_HTML_MODE_COMPACT));
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
