package com.rarely.dld;


import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.emun.DisableUrl;
import com.rarely.dld.emun.JoinUrls;
import com.rarely.dld.emun.MobileUrls;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.MyWebViewClient;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.BaseInfoSearch;
import com.rarely.dld.intf.HeroFightService;
import com.rarely.dld.intf.UserInfoIt;
import com.rarely.dld.intf.impl.BaseInfoSearchImpl;
import com.rarely.dld.intf.impl.HeroFightImpl;
import com.rarely.dld.intf.impl.UserInfoImpl;
import com.rarely.dld.other.BackpackActivity;
import com.rarely.dld.other.BaseInfoActivity;
import com.rarely.dld.other.CookieManagerActivity;
import com.rarely.dld.other.HttpUtils;
import com.rarely.dld.other.LandGrabActivity;
import com.rarely.dld.other.SettingActivity;
import com.rarely.dld.other.WuLinActivity;
import com.rarely.dld.other.auto.CloudActivity;
import com.rarely.dld.other.enhance.EnhanceActivity;
import com.rarely.dld.other.page.WuLinLogNewActivity;
import com.rarely.dld.other.rewards.RewardsActivity;
import com.rarely.dld.component.CustomDialog;
import com.rarely.dld.util.NetWorkUtils;
import com.rarely.dld.util.StrToJsonUtil;
import com.rarely.dld.util.ToastUtils;
import com.rarely.dld.util.Utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private boolean isFirst = true;
    private String cookie = "";
    private WebView webView;
    private Button jButton,yjButton, jggButton, kkdButton;
    // 顶部title
    private TextView topTitle, immortalsText;
    private EditText topUrl;
    private ImageView frReloadImg;
    private static final String defaultBackground = "#FFFFFF";
    private String hexColor = defaultBackground, currentVersion;
    private SwipeRefreshLayout swipeRefreshLayout;
    private boolean withoutUnderline = false;
    private boolean withoutExperience = false;
    private boolean consumeMoney = false;
    private boolean open_hero_fight = true;
    private boolean open_hero_fight_splicing = false;
    private boolean save_screenshots = true;
    private boolean consume_no_money = false;
    private String contentHtml;
    private UserInfoIt userInfoIt;
    private HeroFightService heroFightService;

    private BaseInfoSearch baseInfoSearch;
    private ResultEntity resultEntity;
    private Button movableButton;
    private String TAG = "MainActivity";
    private StringBuilder allContent = new StringBuilder();
    private boolean isJump = false;
    // 在类的字段部分添加以下声明
    private static final String WATERMARK_TEXT = "难得学院"; // 水印文字
    private static final int WATERMARK_TEXT_SIZE = 40; // 水印文字大小

    private static final int REQUEST_STORAGE_PERMISSION = 1001;

    private boolean isMergingFightPages = false;
    private boolean hasStartedMerging = false;
    private int pinJieCount = 0;
    // 记录拼接的内容
    StringBuilder allPageContent = new StringBuilder();

    //    private int offsetX, offsetY; // 用于记录触摸点相对按钮左上角的偏移量
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        setContentView(R.layout.activity_main);
        userInfoIt = new UserInfoImpl();
        heroFightService = new HeroFightImpl();
        baseInfoSearch = new BaseInfoSearchImpl();
        createWebView();
        setItemListen();
        initSetting();
        initDownR();
        Intent intent = getIntent();
        if (intent != null) {
            String newCookie = intent.getStringExtra("newCookie");
            if (newCookie != null) {
                showCookieInputDialog(newCookie); // 调用你的方法
            }
        }
    }

    private void getNowVersion() {
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            String versionName = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void initDownR() {
        swipeRefreshLayout = findViewById(R.id.swipe_refresh_layout);
        // 设置下拉刷新的监听器
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // 在这里执行下拉刷新时的操作，比如从网络获取最新数据

            // 检查 WebView 是否已经滚动到顶部
            if (webView.getScrollY() == 0) {
                // 在顶部时执行刷新操作
                fetchData();
            } else {
                // 不在顶部，取消刷新
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }

    // 将按钮移动到最近的边缘（左侧或右侧）
    private void moveButtonToEdge(View v) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) v.getLayoutParams();
        int centerX = layoutParams.leftMargin + v.getWidth() / 2;
        int screenWidth = getResources().getDisplayMetrics().widthPixels;

        // 如果按钮中心点距离左边缘更近，则贴近左边缘
        if (centerX <= screenWidth / 2) {
            layoutParams.leftMargin = 0; // 贴近左边缘
        } else {
            layoutParams.leftMargin = screenWidth - v.getWidth(); // 贴近右边缘
        }
        v.setLayoutParams(layoutParams);
    }

    private void fetchData() {
        // 模拟从网络获取数据的操作
//        new Handler().postDelayed(() -> {
        // 刷新完成后隐藏刷新动画
        webView.reload();
        swipeRefreshLayout.setRefreshing(false);
//        }, 1); // 模拟网络请求耗时2秒
    }

    private void setItemListen() {
        // 劫镖
        jButton = findViewById(R.id.btn_jb);
        yjButton = findViewById(R.id.btn_yjb);
        kkdButton = findViewById(R.id.btn_kkd);
        jggButton = findViewById(R.id.btn_jgg);
        jButton.setOnClickListener(this);
        yjButton.setOnClickListener(this);
        kkdButton.setOnClickListener(this);
        jggButton.setOnClickListener(this);

        findViewById(R.id.fr_search).setOnClickListener(this);
        findViewById(R.id.fr_share).setOnClickListener(this);
        findViewById(R.id.fr_reload).setOnClickListener(this);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        // 获取菜单中的第三个项（索引从0开始）
        bottomNavigationView.getMenu().getItem(2).setChecked(true);

        // 菜单点击展示
        findViewById(R.id.mu_menu).setOnClickListener(v -> {
            showBottomSheetDialog();
        });
        findViewById(R.id.mu_next).setOnClickListener(this);
        findViewById(R.id.mu_last).setOnClickListener(this);
        findViewById(R.id.mu_index).setOnClickListener(this);
        findViewById(R.id.mu_setting).setOnClickListener(this);
    }

    private void handleEnterKeyPress() {
        // 处理回车键被按下后的逻辑
        if (Utils.isValidURL(topUrl.getText().toString())) {
            webView.loadUrl(topUrl.getText().toString());
        }
        resetToolbar();
    }

    private void createWebView() {
        topTitle = findViewById(R.id.fr_title);
        frReloadImg = findViewById(R.id.fr_reload);
        topUrl = findViewById(R.id.fr_url);
        immortalsText = findViewById(R.id.immortals_text);
        topTitle.setOnClickListener(v -> {
            v.setVisibility(View.GONE);
            frReloadImg.setVisibility(View.GONE);
            topUrl.setVisibility(View.VISIBLE);
            topUrl.setSelection(0, topUrl.length());
            topUrl.requestFocus();
        });
        topUrl.setOnEditorActionListener((v, actionId, event) -> {
            if (null != event && (actionId == EditorInfo.IME_ACTION_DONE || event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                // 在这里处理回车键被按下的逻辑
                handleEnterKeyPress();
                return true;  // 返回 true 表示已处理事件
            }
            return false;  // 返回 false 表示未处理事件
        });

        topUrl.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                // EditText 失去焦点时的处理
                resetToolbar();
            }
        });
        webView = findViewById(R.id.webView);
        WebChromeClient webChromeClient = new WebChromeClient() {
            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                // 设置title
                topTitle.setText(title);
            }

//            @Override
//            public void onReceivedIcon(WebView view, Bitmap icon) {
//                Log.d("ICON", "onReceivedIcon: "+icon);
//                super.onReceivedIcon(view, icon);
//                // 在这里处理图标，例如设置到ImageView
//                ImageView faviconView = findViewById(R.id.fr_icon);
//                if (icon != null) {
//                    // 如果收到了图标，设置到 ImageView 中显示
//                    faviconView.setVisibility(View.VISIBLE);
//                    faviconView.setImageBitmap(icon);
//                } else {
//                    // 或者隐藏 ImageView
//                     faviconView.setVisibility(View.GONE);
//                }
//            }
        };
        // 设置WebChromeClient
        webView.setWebChromeClient(webChromeClient);
        Intent intent = getIntent();
        if (intent != null && intent.getData() != null) {
            webView.loadUrl(intent.getData().toString());
        } else {
            webView.loadUrl(MobileUrls.INDEX_URL.getUrl());
//            webView.loadUrl("https://e09.cn/cloud.html?auth=22");
//            webView.loadUrl("https://graph.qq.com/oauth2.0/show?which=Login&display=pc&response_type=code&client_id=102067279&redirect_uri=https%3A%2F%2Fdld.qzapp.z.qq.com%2Findex.php&scope=all");
        }
        // 允许WebView接收第三方Cookies
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        // 加载网页
        WebSettings webSettings = webView.getSettings();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            webSettings.setMixedContentMode(WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
        }
//        允许网页使用HTML5的本地存储功能，解决您遇到
        webSettings.setDomStorageEnabled(true);
//        允许网页使用Web SQL Database或IndexedDB等客户端数据库功能
        webSettings.setDatabaseEnabled(true);
//        允许用户通过手势或按钮缩放网页内容
        webSettings.setSupportZoom(true);
//        网页能够根据viewport设置调整布局，适配移动设备
        webSettings.setUseWideViewPort(true);
//        页面加载时会缩小到整个页面宽度显示，而不是只显示部分
        webSettings.setLoadWithOverviewMode(true);
//        允许网页通过JavaScript代码打开新窗口或标签页
        webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
//        使用默认缓存策略，根据网络状态决定是否使用缓存
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);
//        允许网页获取用户的地理位置信息
//        webSettings.setGeolocationEnabled(true);
        webSettings.setAllowFileAccess(true);
//        允许WebView访问本地文件系统
        webSettings.setAllowContentAccess(true);
////        许本地文件访问其他本地文件
//        webSettings.setAllowFileAccessFromFileURLs(true);
////        允许本地文件访问任何来源的内容，解除同源策略限制
//        webSettings.setAllowUniversalAccessFromFileURLs(true);

        webSettings.setJavaScriptEnabled(true); // 开启JavaScript支持
        webView.addJavascriptInterface(new MyJavaScriptInterface(), "Android");
        webView.setWebViewClient(new MyWebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                topUrl.setText(url);
                if (url.contains("cmd=viewfight") && open_hero_fight) {
                    hasStartedMerging = true;
                    pinJieCount = 0;
                    if (url.contains("type=24") && url.contains("page=1")) {
                        // 群侠
                        toPinJieUrl(1);
                    }
                    if (url.contains("type=5") && url.contains("hide_knight=1") && !url.contains("page=")) {
                        // 武林
                        toPinJieUrl(2);
                    }
                    if (url.contains("type=1") && url.contains("hide_knight=1") && !url.contains("page=")) {
                        // 普通乐斗
                        toPinJieUrl(3);
                    }
                    if (url.contains("type=30") && !url.contains("page=")) {
                        // 普通乐斗
                        toPinJieUrl(4);
                    }
                }else{
                    hasStartedMerging = false;
                }
                String tempStr = "javascript:var style = document.createElement('style'); style.innerHTML = '";
//                if (!hexColor.equalsIgnoreCase(defaultBackground)) {
//                    tempStr+="body{background:" + hexColor + "}";
//                }
                if (withoutUnderline){
                    tempStr+=" body a { text-decoration: none; } ";
                }
                tempStr+="'; document.head.appendChild(style);";
//                String a = "javascript:var style = document.createElement('style'); style.innerHTML = 'body a { text-decoration: none; } body{background:" + hexColor + "}'; document.head.appendChild(style);"
                webView.loadUrl(tempStr);
                if (url.contains("xui.ptlogin2.qq.com/cgi-bin/xlogin")) {
                    // 退出登录
                    AuthInterceptor.getInstance().setQq("");
                    isFirst = true;
                    if (isJump) {
                        isJump = false;
                        webView.loadUrl("https://graph.qq.com/oauth2.0/show?which=Login&display=pc&response_type=code&client_id=102067279&redirect_uri=https%3A%2F%2Fdld.qzapp.z.qq.com%2Findex.php&scope=all");
                    }
                }
                webView.loadUrl("javascript:window.Android.getPageContent(document.documentElement.outerHTML);");
                super.onPageFinished(view, url);
                cookie = CookieManager.getInstance().getCookie(url);
                showButton(url);
                AuthInterceptor.getInstance().setCookie(cookie);
                if (cookie != null) {
                    for (String s : cookie.split("; ")) {
                        if (s.split("=")[0].equals("newuin")) {
                            String qqTemp = s.split("=")[1];
                            AuthInterceptor.getInstance().setQq(qqTemp);
                            if (isFirst) {
                                try {
//                                if (!qqTemp.equals(AuthInterceptor.getInstance().getQq())) {
                                    userInfoIt.saveUserInfo(new MyCallBack() {
                                        @Override
                                        public void onSuccess(ResultEntity obj) {
//                                            show("cookie上传成功！");
                                            isFirst = false;
                                            // Do nothing
                                        }
                                        @Override
                                        public void onFailure(ResultEntity obj) {
                                            // Do nothing
                                        }
                                    });
//                                }
                                } catch (Exception e) {
                                }
                            }
                        }
                    }
                }
            }

            // 点击链接触发次动作
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                if (url.startsWith("wtloginmqq://ptlogin/qlogin")) {
                    Intent intent1 = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    startActivity(intent1);
                    return true;
                } else if (withoutExperience && DisableUrl.isDisableExp(url)) {
                    show("您已开启不获取经验～");
                    return true;
                } else if (consumeMoney && DisableUrl.isDisableMoney(contentHtml, url)) {
                    show("您已开启不消耗豆豆/斗币");
                    return true;
                } else if (consume_no_money && url.contains("cmd=buy") && url.contains("type=8")) {
                    show("您已开启不用鹅币购买");
                    return true;
                } else {
                    // 如果URL不是你想拦截的，让WebView加载它
                    return false;
                }
            }
        });
////         监听 WebView 的滚动事件
        webView.setOnScrollChangeListener((v, scrollX, scrollY, oldScrollX, oldScrollY) ->
                // 检查 WebView 是否滚动到顶部
                swipeRefreshLayout.setEnabled(scrollY == 0)// 允许下拉刷新
        );
    }

    // 底部按钮点击事件
    private void showBottomSheetDialog() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View contentView = getLayoutInflater().inflate(R.layout.dialog_bottom_sheet, null);
        bottomSheetDialog.setContentView(contentView);
        contentView.findViewById(R.id.tools_jie).setOnClickListener(v -> {
            toJieBiao();
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_login).setOnClickListener(v -> {
            CustomDialog customDialog = new CustomDialog(MainActivity.this, 1);
            customDialog.setMessage("确定要重新登录吗？<br/><br/>");
            customDialog.setConfirmClickListener(v1 -> {
                // 一键登录点击
                isFirst = true;
                customDialog.dismiss();
                // 在确认按钮点击时执行的操作
                webView.loadUrl(MobileUrls.USER_EXIT.getAllUrl());
                CookieManager.getInstance().removeAllCookies(null);
                Intent intent1 = new Intent(Intent.ACTION_VIEW, Uri.parse(Urls.LOGIN_URL.getAllUrl()));
                startActivity(intent1);
            });
            customDialog.show();
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_backpack).setOnClickListener(v -> {
            Intent intent1 = new Intent(MainActivity.this, BackpackActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_lj).setOnClickListener(v -> {
//            ToastUtils.show(this, "正在开发中");
            Intent intent1 = new Intent(MainActivity.this, RewardsActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_wl).setOnClickListener(v -> {
            Intent intent1 = new Intent(MainActivity.this, WuLinActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_wl_log).setOnClickListener(v -> {
            if (cookie == null || cookie.isEmpty()) {
                show("请先登录");
                return;
            }
            Intent intent1 = new Intent(MainActivity.this, WuLinLogNewActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_land).setOnClickListener(v -> {
            Intent intent1 = new Intent(MainActivity.this, LandGrabActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_login_sao).setOnClickListener(v -> {
            CustomDialog customDialog = new CustomDialog(MainActivity.this, 1);
            customDialog.setMessage("即将退出登录，进行扫码登录<br/><br/>");
            customDialog.setConfirmClickListener(v1 -> {
                // 扫码登录点击
                isFirst = true;
                isJump = true;
                webView.loadUrl(MobileUrls.USER_EXIT.getAllUrl());
                CookieManager.getInstance().removeAllCookies(null);
                customDialog.dismiss();
            });
            customDialog.show();
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_login_cookie).setOnClickListener(v -> {
            // 此处弹框可输入文本
//            showCookieInputDialog();
            Intent intent1 = new Intent(MainActivity.this, CookieManagerActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_wending).setOnClickListener(v -> {
            if (cookie == null || cookie.isEmpty()) {
                show("请先登录");
                return;
            }
            Intent intent1 = new Intent(MainActivity.this, CloudActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        contentView.findViewById(R.id.tools_enhance).setOnClickListener(v -> {
            Intent intent1 = new Intent(MainActivity.this, EnhanceActivity.class);
            startActivity(intent1);
            bottomSheetDialog.dismiss();
        });
        bottomSheetDialog.show();
    }
    private void showCookieInputDialog(String newCookie) {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.removeAllCookies(null);
        List<String> list = new ArrayList<>();
        list = Arrays.asList(newCookie.split(";"));
        isFirst = true;
        for (String s : list) {
            cookieManager.setCookie(MobileUrls.INDEX_URL.getUrl(), s.trim());
            cookieManager.setCookie(MobileUrls.CHARGEINDEX.getAllUrl(), s.trim());
        }
        webView.loadUrl(MobileUrls.INDEX_URL.getUrl()); // 重新加载页面以应用新的Cookie
    }
    private void show(String msg) {
        dismissLoadingDialog();
        runOnUiThread(() -> {
            ToastUtils.show(MainActivity.this, msg);
        });
    }

    private void resetToolbar() {
        topUrl.setVisibility(View.GONE);
        topTitle.setVisibility(View.VISIBLE);
        frReloadImg.setVisibility(View.VISIBLE);
        // 获取输入法管理器
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        // 隐藏键盘
        imm.hideSoftInputFromWindow(topUrl.getWindowToken(), 0);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && webView.canGoBack()) {
            // WebView可以返回，调用goBack()方法
            webView.goBack();
            showButton(webView.getUrl());
            return true; // 表示事件已被处理
        }
        // 如果WebView不能返回或者按键不是返回键，让系统处理
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
//            ToastUtils.show(this, "不能在返回了哦～");
            show("不能在返回了哦～");
        }
    }

    // 显示功能按钮
    public void showButton(String currentUrl) {
        if (currentUrl.equals(MobileUrls.HIJACK_PAGE.getUrl())) {
            jButton.setVisibility(View.VISIBLE);
            yjButton.setVisibility(View.VISIBLE);
        } else {
            jButton.setVisibility(View.GONE);
            yjButton.setVisibility(View.GONE);
        }
        if (currentUrl.contains(MobileUrls.NAN_NAN_BANG_URL.getAllUrl())) {
            kkdButton.setVisibility(View.VISIBLE);
        }else if (currentUrl.contains(MobileUrls.NAN_QIANG_BANG_URL.getAllUrl())) {
            kkdButton.setVisibility(View.VISIBLE);
        } else {
            kkdButton.setVisibility(View.GONE);
        }
        if (currentUrl.contains(Urls.LOTTERY_PAGE.getAllUrl())) {
            jggButton.setVisibility(View.VISIBLE);
        } else {
            jggButton.setVisibility(View.GONE);
        }
        if (currentUrl.contains(Urls.IMMORTALS_PAGE.getAllUrl())) {
            immortalsText.setVisibility(View.VISIBLE);
            NetworkClient.getRequestClient(Urls.PACKAGE_URL.getUrl() + AuthInterceptor.getInstance().getQq(), new CallBack() {
                @Override
                public void onSuccess(JSONObject obj) {
                    runOnUiThread(() -> {
                        List<BackpackEntity> backpackEntities = new ArrayList<>();
                        try {
                            if ("0".equals(obj.getString("result"))) {
                                List<String> names = new ArrayList<>();
                                names.add("残片");
                                names.add("制作书");
                                names.add("问道石");
                                backpackEntities = getBackpackEntities(obj,names);
                                String temp = "";
                                String wds="", ss="",cs="",sh="",zzs="";
                                if (backpackEntities.size() > 0) {
                                    for (BackpackEntity backpackEntity : backpackEntities) {
                                        if (backpackEntity.getName().contains("问道石")) {
                                            wds = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("史诗")) {
                                            ss = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("传说")) {
                                            cs = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("神话")) {
                                            sh = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("制作书")) {
                                            zzs += backpackEntity.getName() + "：" + backpackEntity.getNum() + "<br/>";
                                        }
                                    }
                                    if (!"".equals(wds)) {
                                        temp += "" + wds + "<br>";
                                    }
                                    if (!"".equals(ss)) {
                                        temp += "<span style='color:#16b777'>" + ss + "</span><br>";
                                    }
                                    if (!"".equals(cs)) {
                                        temp += "<span style='color:#002EA6'>" + cs + "</span><br>";
                                    }
                                    if (!"".equals(sh)) {
                                        temp += "<span style='color:#FF0000'>" + sh + "</span><br>";
                                    }
                                    if (!"".equals(zzs)) {
                                        temp += "<span style='color:#FFA500'>" + zzs + "</span><br>";
                                    }
                                }
                                immortalsText.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
                @Override
                public void onFailure(JSONObject obj) {
                    // Do nothing
                }
            });
        } else if (currentUrl.contains(Urls.WEAPON_SPECIALIZE_PAGE.getAllUrl())) {
            immortalsText.setVisibility(View.VISIBLE);
            NetworkClient.getRequestClient(Urls.PACKAGE_URL.getUrl() + AuthInterceptor.getInstance().getQq(), new CallBack() {
                @Override
                public void onSuccess(JSONObject obj) {
                    runOnUiThread(() -> {
                        List<BackpackEntity> backpackEntities = new ArrayList<>();
                        try {
                            if ("0".equals(obj.getString("result"))) {
                                String temp = "";
                                List<String> names = new ArrayList<>();
                                names.add("专精");
                                backpackEntities = getBackpackEntities(obj,names);
                                String d="", z="",x="",t="",q="";
                                if (backpackEntities.size() > 0) {
                                    for (BackpackEntity backpackEntity : backpackEntities) {
                                        if (backpackEntity.getName().contains("大")) {
                                            d = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("中")) {
                                            z = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("小")) {
                                            x = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("投")) {
                                            t = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("千")) {
                                            q = backpackEntity.getName() + "：" + backpackEntity.getNum()+"<br/>";
                                        }
                                    }
                                    if (!"".equals(d)) {
                                        temp += "<span style='color:#FF0000'>" + d + "</span><br>";
                                    }
                                    if (!"".equals(z)) {
                                        temp += "<span style='color:#FF0000'>" + z + "</span><br>";
                                    }
                                    if (!"".equals(x)) {
                                        temp += "<span style='color:#FF0000'>" + x + "</span><br>";
                                    }
                                    if (!"".equals(t)) {
                                        temp += "<span style='color:#FF0000'>" + t + "</span><br>";
                                    }
                                    if (!"".equals(q)) {
                                        temp += "<span style='color:#FF0000'>" + q + "</span><br>";
                                    }
                                }
                                immortalsText.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
                @Override
                public void onFailure(JSONObject obj) {
                    // Do nothing
                }
            });
        } else if (currentUrl.contains(Urls.DRAGONPHOENIX_PAGE.getAllUrl())) {
            immortalsText.setVisibility(View.VISIBLE);
            NetworkClient.getRequestClient(Urls.DRAGON_MARTIAL_URL.getUrl(), new CallBack() {
                @Override
                public void onSuccess(JSONObject obj) {
                    runOnUiThread(() -> {

                        try {
                            List<KeyValueEntity> keyValueEntities = new ArrayList<>();

                            if ("0".equals(obj.getString("result"))) {

                                List<String> names = new ArrayList<>();
                                try {
                                    JSONArray jsonArray = obj.getJSONArray("battleList");
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                                        KeyValueEntity keyValueEntity = new KeyValueEntity();
                                        keyValueEntity.setKey(jsonObject.optString("uin"));
                                        keyValueEntity.setValue(jsonObject.getString("name"));
                                        keyValueEntities.add(keyValueEntity);
                                    }
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
//                                String temp = "";
//                                keyValueEntities.forEach(keyValueEntity -> {
//                                    temp += "<a href='http://example.com/"+keyValueEntity.getKey()+"'>"+keyValueEntity.getValue()+"</a><br/>";
//                                });
//                                immortalsText.setMovementMethod(LinkMovementMethod.getInstance());
//                                immortalsText.setText(Html.fromHtml(temp, Html.FROM_HTML_MODE_COMPACT), TextView.BufferType.SPANNABLE);

                                StringBuilder temp = new StringBuilder();
                                keyValueEntities.forEach(keyValueEntity -> {
                                    temp.append("<a href='http://example.com/").append(keyValueEntity.getKey()).append("'>")
                                            .append(keyValueEntity.getValue()).append("</a><br/><br/>");
                                });

                                Spanned spanned = Html.fromHtml(temp.toString(), Html.FROM_HTML_MODE_COMPACT);
                                SpannableStringBuilder ssb = new SpannableStringBuilder(spanned);

                                for (URLSpan span : spanned.getSpans(0, spanned.length(), URLSpan.class)) {
                                    int start = spanned.getSpanStart(span);
                                    int end = spanned.getSpanEnd(span);
                                    int flags = spanned.getSpanFlags(span);

                                    String url = span.getURL();

                                    // 自定义点击逻辑
                                    ClickableSpan mySpan = new ClickableSpan() {
                                        @Override
                                        public void onClick(@NonNull View widget) {
                                            // 提取 QQ 值（从 href 中提取）
                                            String qq = url.replace("http://example.com/", "");

                                            // 跳转到 BaseInfoActivity
                                            Intent intent = new Intent(MainActivity.this, BaseInfoActivity.class);
                                            intent.putExtra("qq", qq);
                                            startActivity(intent);
                                        }

                                        @Override
                                        public void updateDrawState(@NonNull TextPaint ds) {
                                            super.updateDrawState(ds);
                                            ds.setColor(Color.BLUE); // 设置链接颜色
                                            ds.setUnderlineText(false); // 去掉下划线
                                        }
                                    };

                                    ssb.setSpan(mySpan, start, end, flags);
                                    ssb.removeSpan(span);
                                }

                                immortalsText.setText(ssb);
                                immortalsText.setMovementMethod(LinkMovementMethod.getInstance());
//                                immortalsText.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
                @Override
                public void onFailure(JSONObject obj) {
                    // Do nothing
                }
            });
        } else if (currentUrl.contains(Urls.OUTFIT_PAGE.getAllUrl())) {
            immortalsText.setVisibility(View.VISIBLE);
            NetworkClient.getRequestClient(Urls.PACKAGE_URL.getUrl() + AuthInterceptor.getInstance().getQq(), new CallBack() {
                @Override
                public void onSuccess(JSONObject obj) {
                    runOnUiThread(() -> {
                        List<BackpackEntity> backpackEntities = new ArrayList<>();
                        try {
                            if ("0".equals(obj.getString("result"))) {
                                List<String> names = new ArrayList<>();
                                names.add("进阶");
                                names.add("神秘精华");
                                backpackEntities = getBackpackEntities(obj,names);
                                String temp = "";
                                String a1="", a2="",a3="",a4="",a5="",a6="",a7="";
                                if (backpackEntities.size() > 0) {
                                    for (BackpackEntity backpackEntity : backpackEntities) {
                                        if (backpackEntity.getName().contains("神兵原石")) {
                                            a1 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("软猥金丝")) {
                                            a2 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("凤凰羽毛")) {
                                            a3 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("潜能果实")) {
                                            a4 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("上古玉髓")) {
                                            a5 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("奔流气息")) {
                                            a6 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        } else if (backpackEntity.getName().contains("神秘精华")) {
                                            a7 = backpackEntity.getName() + "：" + backpackEntity.getNum();
                                        }
                                    }
                                    if (!"".equals(a1)) {
                                        temp += "<span style='color:#FF0000'>" + a1 + "</span><br>";
                                    }
                                    if (!"".equals(a2)) {
                                        temp += "<span style='color:#FF0000'>" + a2 + "</span><br>";
                                    }
                                    if (!"".equals(a3)) {
                                        temp += "<span style='color:#FF0000'>" + a3 + "</span><br>";
                                    }
                                    if (!"".equals(a4)) {
                                        temp += "<span style='color:#FF0000'>" + a4 + "</span><br>";
                                    }
                                    if (!"".equals(a5)) {
                                        temp += "<span style='color:#FF0000'>" + a5 + "</span><br>";
                                    }
                                    if (!"".equals(a6)) {
                                        temp += "<span style='color:#FF0000'>" + a6 + "</span><br>";
                                    }
                                    if (!"".equals(a7)) {
                                        temp += "<span style='color:#FF0000'>" + a7 + "</span><br>";
                                    }
                                }
                                immortalsText.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
                @Override
                public void onFailure(JSONObject obj) {
                    // Do nothing
                }
            });
        } else if (currentUrl.contains(Urls.SPACERELIC_PAGE.getAllUrl())) {
            immortalsText.setVisibility(View.VISIBLE);
            NetworkClient.getRequestClient(Urls.USER_CON_URL.getUrl() + "spacerelic&op=reliccollection", new CallBack() {
                @Override
                public void onSuccess(JSONObject obj) {
                    runOnUiThread(() -> {
                        List<BackpackEntity> backpackEntities = new ArrayList<>();
                        try {
                            if ("0".equals(obj.getString("result"))) {
                                String temp = "";
                                String have="", noneHave="";
                                JSONArray jsonArray = obj.getJSONArray("relicinfo");
                                if (jsonArray.length() > 0) {
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                                        if (jsonObject.optInt("isGet", 0) == 1) {
                                            have += jsonObject.optString("name","")+"<br/>";
                                        }else{
                                            noneHave += jsonObject.optString("name","")+"<br/>";
                                        }
                                    }

                                }
                                if (!"".equals(have)) {
                                    temp += "<span style='color:#FF0000'>" + have + "</span><br>";
                                }
                                if (!"".equals(noneHave)) {
                                    temp += "<span style='color:#222222'>" + noneHave + "</span><br>";
                                }
                                immortalsText.setText(Html.fromHtml(temp,Html.FROM_HTML_MODE_COMPACT));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
                @Override
                public void onFailure(JSONObject obj) {
                    // Do nothing
                }
            });
        } else {
            immortalsText.setText(Html.fromHtml("",Html.FROM_HTML_MODE_COMPACT));
            immortalsText.setVisibility(View.GONE);
        }
    }

    public void onForwardButtonClick() {
        if (webView.canGoForward()) {
            webView.goForward();
        } else {
            show("已经是最新页面了～");
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_kkd:
                toKKD();
                break;
            case R.id.btn_jb:
                toJieBiao();
                break;
            case R.id.btn_yjb:
                toCloudJieBiao();
                break;
            case R.id.btn_jgg:
                showLottery();
                break;
            case R.id.mu_last:
                onBackPressed();
                break;
            case R.id.mu_next:
                onForwardButtonClick();
                break;
            case R.id.mu_index:
                webView.loadUrl(MobileUrls.INDEX_URL.getUrl());
                break;
            case R.id.fr_search:
                goSearch();
                break;
            case R.id.fr_share:
                goShare();
                break;
            case R.id.fr_reload:
                webView.reload();
                break;
            case R.id.mu_setting:
                Intent intent = new Intent(MainActivity.this, SettingActivity.class);
                startActivity(intent);
                break;
            default:
                show("啊啊啊" + view.getId());
        }
    }

    private void toKKD() {
        kkdButton.setVisibility(View.GONE);
        // 获取url参数
        String url = JoinUrls.NAN_KUANG.getUrl();
        if(webView.getUrl().contains(MobileUrls.NAN_QIANG_BANG_URL.getAllUrl())) {
            url = JoinUrls.QIANG_KUANG.getUrl();
        }
        HttpUtils.getRequest(url, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                show(obj.getData().toString());
            }

            @Override
            public void onFailure(ResultEntity obj) {

            }
        });
    }
    private void toCloudJieBiao() {
        yjButton.setVisibility(View.GONE);
        String json = "{\"qq\":\""+AuthInterceptor.getInstance().getQq()+"\"}";
        HttpUtils.postRequestClient("https://dld.byaa.cn/other/hijacker",json, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                show(obj.getData().toString());
            }

            @Override
            public void onFailure(ResultEntity obj) {

            }
        });
    }

    private void showLottery() {
        baseInfoSearch.getNineBoxList(new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                resultEntity = obj;
                List<BackpackEntity> list = (List<BackpackEntity>) resultEntity.getData();
                if (list.size() > 0) {
                    showModel();
                } else {
                    show("暂未开启九宫格～");
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {
                showLottery();
            }
        });
    }

    private void showModel() {
        runOnUiThread(() -> {
            CustomDialog customDialog = new CustomDialog(MainActivity.this, 2);
            StringBuilder htmlTextBuilder = new StringBuilder();
            htmlTextBuilder.append("<strong>").append(resultEntity.getMsg()).append("</strong>");
            List<BackpackEntity> list = (List<BackpackEntity>) resultEntity.getData();
            if (list.size() > 0) {
                htmlTextBuilder.append("<br/><br/>");
                for (BackpackEntity backpackEntity : list) {
                    if (backpackEntity.getPrice().equals("99")) {
                        htmlTextBuilder.append("<span style=\"color:red\">");
                        if (backpackEntity.getNum().equals("")) {
                            htmlTextBuilder.append(backpackEntity.getName()).append("*").append(backpackEntity.getDesc()).append("<br/>");
                        } else {
                            htmlTextBuilder.append(backpackEntity.getNum()).append("倍暴击<br/>");
                        }
                        htmlTextBuilder.append("</span>");
                    } else {
                        htmlTextBuilder.append("<span style=\"color:#dddddd\">");
                        if (backpackEntity.getNum().equals("")) {
                            htmlTextBuilder.append(backpackEntity.getPrice()).append(") ").append(backpackEntity.getName()).append("*").append(backpackEntity.getDesc()).append(" ✓<br/>");
                        } else {
                            htmlTextBuilder.append(backpackEntity.getPrice()).append(") ").append(backpackEntity.getNum()).append("倍暴击").append(" ✓<br/>");
                        }
                        htmlTextBuilder.append("</span>");
                    }
                }
            }
            // 排序
            customDialog.setMessage(htmlTextBuilder.toString());
            customDialog.setConfirmClickListener(v1 -> {
                customDialog.dismiss();
            });
            customDialog.show();

        });
    }
    private Dialog loadingDialog;
    private void showLoadingDialog(String message) {
        if (loadingDialog == null) {
            loadingDialog = new Dialog(this, android.R.style.Theme_Translucent_NoTitleBar);
            loadingDialog.setContentView(R.layout.dialog_loading);
            loadingDialog.setCancelable(false);
            loadingDialog.setCanceledOnTouchOutside(false);

            // 设置窗口参数
            Window window = loadingDialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.6f; // 背景虚化程度
                window.setAttributes(params);
                window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            }
        }

        TextView textView = loadingDialog.findViewById(R.id.loading_text);
        textView.setText(message);

        if (!loadingDialog.isShowing()) {
            loadingDialog.show();
        }
    }

    private void dismissLoadingDialog() {
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
        }
    }
    private void goShare() {
        showLoadingDialog("正在生成页面截图...");

        // 获取当前页面的HTML内容
        webView.evaluateJavascript(
                "(function() { return document.documentElement.outerHTML; })();",
                new ValueCallback<String>() {
                    @Override
                    public void onReceiveValue(String html) {
                        // 清理HTML内容
                        String cleanHtml = cleanHtmlContent(html);
                        // 创建临时NestedScrollView并截图
                        captureHtmlInNestedScrollView(cleanHtml);
                    }
                }
        );
    }
//
//    private String cleanHtmlContent(String html) {
//        // 去除JavaScript字符串的包装并解码
//        return html.replaceAll("^\"|\"$", "")
//                .replace("\\\"", "\"")
//                .replace("\\n", "")
//                .replace("\\t", "")
//                .replace("\\\\", "\\");
//    }
private String cleanHtmlContent(String html) {
    // 去除JavaScript字符串的包装
    String cleanHtml = html.replaceAll("^\"|\"$", "");

    // 解码Unicode转义序列
    cleanHtml = decodeUnicodeEscapes(cleanHtml);
    // 处理其他转义字符
    cleanHtml = cleanHtml.replace("\\\"", "\"")
            .replace("\\n", "")
            .replace("\\t", "")
            .replace("\\\\", "\\");

    cleanHtml = injectBackgroundStyle(cleanHtml);
    return cleanHtml;
}
    private String injectBackgroundStyle(String htmlContent) {
        String backgroundStyle = "<style>" +
                "body { background: url(https://fightimg.pet.qq.com/style/pgconvert.png) repeat-x #FFF !important;}" +
                "</style>";

        // 查找<head>标签并插入样式
        if (htmlContent.contains("<head>")) {
            htmlContent = htmlContent.replace("<head>", "<head>" + backgroundStyle);
        } else if (htmlContent.contains("<html>")) {
            htmlContent = htmlContent.replace("<html>", "<html><head>" + backgroundStyle + "</head>");
        } else {
            htmlContent = "<html><head>" + backgroundStyle + "</head>" + htmlContent;
        }

        return htmlContent;
    }
    private String decodeUnicodeEscapes(String str) {
        // 使用正则表达式匹配Unicode转义序列并替换
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            if (i <= str.length() - 6 && str.substring(i, i + 6).startsWith("\\u")) {
                try {
                    // 提取Unicode码点
                    String hexCode = str.substring(i + 2, i + 6);
                    int codePoint = Integer.parseInt(hexCode, 16);
                    result.append((char) codePoint);
                    i += 6;
                } catch (NumberFormatException e) {
                    // 如果解析失败，保留原始字符
                    result.append(str.charAt(i));
                    i++;
                }
            } else {
                result.append(str.charAt(i));
                i++;
            }
        }
        return result.toString();
    }

private void captureHtmlInNestedScrollView(String htmlContent) {
    webView.post(() -> {
        try {
            // 创建临时的NestedScrollView
            NestedScrollView tempNestedScrollView = new NestedScrollView(MainActivity.this);

            // 创建WebView用于显示完整内容
            WebView tempWebView = new WebView(MainActivity.this);
            WebSettings tempWebSettings = tempWebView.getSettings();
            tempWebSettings.setJavaScriptEnabled(true);
            tempWebSettings.setBuiltInZoomControls(false);
            tempWebSettings.setDisplayZoomControls(false);

            // 设置字体缩放与主WebView相同
            SharedPreferences prefs = getSharedPreferences("setting", MODE_PRIVATE);
            int fontSize = prefs.getInt("fontSize", 75); // 使用与主WebView相同的设置
            tempWebSettings.setTextZoom(fontSize);

            // 设置临时WebView的尺寸
            RelativeLayout.LayoutParams webViewParams = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.MATCH_PARENT,
                    RelativeLayout.LayoutParams.WRAP_CONTENT
            );
            tempWebView.setLayoutParams(webViewParams);

            // 将WebView添加到NestedScrollView中
            tempNestedScrollView.addView(tempWebView);

            // 获取主布局并添加临时NestedScrollView
            RelativeLayout mainContainer = findViewById(R.id.screenshot_container);
            RelativeLayout.LayoutParams nestedParams = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.MATCH_PARENT,
                    RelativeLayout.LayoutParams.WRAP_CONTENT
            );
            tempNestedScrollView.setLayoutParams(nestedParams);
            tempNestedScrollView.setId(View.generateViewId());

            // 将临时NestedScrollView添加到主布局中（放在WebView后面）
            mainContainer.addView(tempNestedScrollView);

            // 设置WebView客户端以监听页面加载完成
            tempWebView.setWebViewClient(new WebViewClient() {
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    // 延迟一段时间确保页面完全渲染
                    view.postDelayed(() -> {
                        try {
                            // 启用绘图缓存
                            tempNestedScrollView.setDrawingCacheEnabled(true);
                            tempNestedScrollView.buildDrawingCache();

                            // 获取完整内容尺寸
                            int width = tempNestedScrollView.getChildAt(0).getWidth();
                            int height = tempNestedScrollView.getChildAt(0).getHeight();

                            if (width > 0 && height > 0) {
                                // 创建足够大的位图来容纳整个内容
                                Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(bitmap);

                                // 绘制整个内容
                                tempNestedScrollView.getChildAt(0).draw(canvas);

                                // 添加水印
                                addWatermark(canvas, width, height);

                                // 保存截图到本地
                                if(save_screenshots) {
                                    saveScreenshotToFile(bitmap);
                                }
                                // 分享截图
                                saveAndShareScreenshot(bitmap);
                            } else {
                                show("页面内容尚未加载完成，请稍后再试");
                            }

                            // 清理资源
                            cleanupTempViews(mainContainer, tempNestedScrollView, tempWebView);

                        } catch (Exception e) {
                            e.printStackTrace();
                            show("截图生成失败: " + e.getMessage());
                            cleanupTempViews(mainContainer, tempNestedScrollView, tempWebView);
                        }
                    }, 1000); // 等待1秒确保渲染完成
                }
            });

            // 加载HTML内容到临时WebView
            tempWebView.loadDataWithBaseURL(webView.getUrl(), htmlContent, "text/html", "UTF-8", null);

        } catch (Exception e) {
            e.printStackTrace();
            show("截图生成失败: " + e.getMessage());
        }
    });
}


    private void cleanupTempViews(RelativeLayout mainContainer, NestedScrollView tempNestedScrollView, WebView tempWebView) {
        try {
            // 在主线程中清理临时视图
            runOnUiThread(() -> {
                try {
                    // 移除临时WebView
                    if (tempWebView != null) {
                        tempWebView.stopLoading();
                        tempWebView.destroy();
                    }

                    // 移除临时NestedScrollView
                    if (tempNestedScrollView != null && mainContainer != null) {
                        mainContainer.removeView(tempNestedScrollView);
                    }

                    // 禁用绘图缓存
                    if (tempNestedScrollView != null) {
                        tempNestedScrollView.setDrawingCacheEnabled(false);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    private void goShare() {
//        View contentView = findViewById(R.id.webView);
//        ImageView watermarkView = findViewById(R.id.main_watermark_view);
//        captureScrollViewScreenshot(contentView, watermarkView);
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

    private int dpToPx(int dp) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        return Math.round(dp * (displayMetrics.xdpi / DisplayMetrics.DENSITY_DEFAULT));
    }

    // 保存截图到本地存储
    private void saveScreenshotToFile(Bitmap bitmap) {
        FileOutputStream fos = null;
        try {
            // 使用应用私有目录保存文件
            File privateDir = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "screenshots");
            if (!privateDir.exists()) {
                privateDir.mkdirs();
            }

            String fileName = "screenshot_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".png";
            File privateFile = new File(privateDir, fileName);

            fos = new FileOutputStream(privateFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            fos.close();

            // 可选：将文件复制到公共目录供用户查看
            copyToPublicDirectory(privateFile);

            Log.d("Screenshot", "Screenshot saved at " + privateFile.getAbsolutePath());
            show("截图已保存: " + privateFile.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
            show("保存截图失败: " + e.getMessage());
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 将文件复制到公共图片目录（可选）
    private void copyToPublicDirectory(File sourceFile) {
        try {
            File publicDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "WebViewScreenshots");
            if (!publicDir.exists()) {
                publicDir.mkdirs();
            }

            File destFile = new File(publicDir, sourceFile.getName());

            // 复制文件
            FileInputStream fis = new FileInputStream(sourceFile);
            FileOutputStream fos = new FileOutputStream(destFile);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }

            fis.close();
            fos.close();

            // 通知媒体扫描器
            Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
            Uri contentUri = Uri.fromFile(destFile);
            mediaScanIntent.setData(contentUri);
            sendBroadcast(mediaScanIntent);

            Log.d("Screenshot", "Screenshot copied to public directory: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("Screenshot", "Failed to copy screenshot to public directory: " + e.getMessage());
        }
    }

    // 修改分享截图方法
    private void saveAndShareScreenshot(Bitmap bitmap) {
        try {
            // 关闭加载对话框
//            dismissLoadingDialog();
            // 创建文件名
            String fileName = "screenshot_" + System.currentTimeMillis() + ".png";

            // 保存到应用私有目录（FileProvider可以访问）
            File imagesDir = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "shares");
            if (!imagesDir.exists()) {
                imagesDir.mkdirs();
            }
            File file = new File(imagesDir, fileName);

            // 保存位图到文件
            try (FileOutputStream out = new FileOutputStream(file)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
            }

            // 释放位图资源
            bitmap.recycle();

            // 创建分享意图
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/png");

            // 使用 FileProvider 生成内容 URI（适配 Android 7.0+）
            Uri uri = FileProvider.getUriForFile(
                    this,
                    "com.rarely.dld.fileprovider",
                    file
            );

            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // 启动分享选择器
            Intent chooserIntent = Intent.createChooser(shareIntent, "分享页面截图");
            startActivity(chooserIntent);

            show("截图已保存并准备分享");

        } catch (Exception e) {
            e.printStackTrace();
            show("截图保存失败: " + e.getMessage());
        }
    }


    private void addWatermark(Canvas canvas, int width, int height) {
        try {
            // 从资源直接加载水印图片
            ImageView watermarkView = findViewById(R.id.main_watermark_view);
            Drawable drawable = watermarkView.getDrawable();

            if (drawable != null) {
                // 设置水印图片大小
                int watermarkWidth = 200;
                int watermarkHeight = 200;

                // 计算水印位置（右上角）
                int x = width - watermarkWidth - 70; // 距离右边50像素
                int y = 70; // 距离顶部50像素

                // 设置水印图片边界
                drawable.setBounds(x, y, x + watermarkWidth, y + watermarkHeight);

                // 设置半透明效果（0-255，100约为39%透明度）
                drawable.setAlpha(100);

                // 绘制水印
                drawable.draw(canvas);
            } else {
                // 如果没有图片水印，使用文字水印作为备选
                drawTextWatermark(canvas, width, height);
            }
        } catch (Exception e) {
            e.printStackTrace();
            // 如果图片水印失败，回退到文字水印
            drawTextWatermark(canvas, width, height);
        }
    }

    private void drawTextWatermark(Canvas canvas, int width, int height) {
        Paint paint = new Paint();
        paint.setColor(Color.GRAY);
        paint.setTextSize(WATERMARK_TEXT_SIZE);
        paint.setAlpha(100); // 设置半透明效果
        paint.setAntiAlias(true);

        Rect textBounds = new Rect();
        paint.getTextBounds(WATERMARK_TEXT, 0, WATERMARK_TEXT.length(), textBounds);

        // 计算文字水印位置（右上角）
        int x = width - textBounds.width() - 50; // 距离右边50像素
        int y = 50 + textBounds.height(); // 距离顶部50像素

        canvas.drawText(WATERMARK_TEXT, x, y, paint);
    }


    // 前往搜索页
    private void goSearch() {
        String url = webView.getUrl();
        Intent intent = new Intent(MainActivity.this, BaseInfoActivity.class);
        String qq = AuthInterceptor.getInstance().getQq();
        if (url.contains("cmd=viewfight")) {
            webView.evaluateJavascript("(function() { return document.documentElement.outerHTML; })();", html -> {
                // 处理获取到的 HTML 内容
                String q = "";
                String subHtml = html.substring(html.indexOf("乐斗过程"));
                try {
                    List<String> list = getNextContent(subHtml);
                    for (String hh : list) {
                        Log.d(TAG, "goSearch: " + hh + "/" + AuthInterceptor.getInstance().getQq());
                        if (!hh.equals(AuthInterceptor.getInstance().getQq()) && hh.length() >= 5) {
                            q = hh;
                            break;
                        }
                    }
                } catch (Exception e) {
                    Log.d(TAG, "goSearch: " + e.getMessage());
                }
                if (q.isEmpty() || q.length() < 5) {
                    q = AuthInterceptor.getInstance().getQq();
                }
                intent.putExtra("qq", q);
                startActivity(intent);
            });
        } else {
            if (url.contains("B_UID")) {
                String[] split = url.split("&");
                for (String s : split) {
                    if (s.contains("B_UID")) {
                        String s1 = s.split("=")[1];
                        if (!s1.equals("0")) qq = s1;
                    }
                }
            } else if (url.contains("passerby_uin")) {
                String[] split = url.split("&");
                for (String s : split) {
                    if (s.contains("passerby_uin")) {
                        String s1 = s.split("=")[1];
                        if (!s1.equals("0")) qq = s1;
                    }
                }
            }
            intent.putExtra("qq", qq);
            startActivity(intent);
        }
    }

    public List<String> getNextContent(String text) {
        StringBuilder result = new StringBuilder();
        List<String> list = new ArrayList<>();
        int startIndex = 0; // 从文本开始的位置
        int endIndex;

        // 循环查找括号
        while ((startIndex = text.indexOf("(", startIndex)) != -1) {
            endIndex = text.indexOf(")", startIndex); // 找到对应的结束括号
            // 如果没有找到结束括号，退出循环
            if (endIndex == -1) {
                break;
            }
            // 提取括号内的内容
            String content = text.substring(startIndex + 1, endIndex);
            list.add(content); // 添加到结果中，使用逗号分隔
            // 更新下一个起始位置
            startIndex = endIndex + 1;
        }

        // 返回结果，去掉最后一个多余的逗号和空格
        if (result.length() > 0) {
            result.setLength(result.length() - 2); // 去掉最后的 ", "
        } else {
            list.add("0"); // 没有找到任何内容
        }
        return list; // 返回找到的所有内容
    }
    private List<BackpackEntity> getBackpackEntities(JSONObject obj, List<String> list) {
        List<BackpackEntity> backpackEntities = new ArrayList<>();
        try {
            JSONArray jsonArray = null;
            jsonArray = obj.getJSONArray("bag");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                BackpackEntity backpackEntity = new BackpackEntity();
                backpackEntity.setId(jsonObject.getString("id"));
                backpackEntity.setName(jsonObject.getString("name"));
                backpackEntity.setNum(jsonObject.getString("num"));
                backpackEntity.setPic(jsonObject.getString("pic"));
                backpackEntity.setPrice(jsonObject.getString("price"));
                backpackEntity.setStorage(jsonObject.getString("storage"));
                backpackEntity.setType(jsonObject.getString("type"));
                backpackEntity.setGoods_type(jsonObject.getString("goods_type"));
                backpackEntity.setCanuse(jsonObject.getString("canuse"));
                backpackEntity.setDesc(jsonObject.getString("desc"));
                for (String s : list) {
                    if (backpackEntity.getName().contains(s)||backpackEntity.getDesc().contains(s)) {
                        backpackEntities.add(backpackEntity);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return backpackEntities;
    }

    public int findSecondOccurrence(String text, String substring) {
        // 查找第一次出现的位置
        int firstIndex = text.indexOf(substring);

        // 如果没有找到第一次，返回 -1
        if (firstIndex == -1) {
            return -1;
        }

        // 从第一次出现后的下一个字符开始查找第二次
        return text.indexOf(substring, firstIndex + substring.length());
    }

    private void initSetting() {
        SharedPreferences prefs = getSharedPreferences("setting", MODE_PRIVATE);
        WebSettings webSettings = webView.getSettings();
        webSettings.setDefaultTextEncodingName("utf-8");
        webSettings.setTextZoom(prefs.getInt("fontSize", 75));
        hexColor = prefs.getString("hexColor", defaultBackground);
        currentVersion = prefs.getString("currentVersion", "0");
        withoutExperience = prefs.getBoolean("withoutExperience", false);
        withoutUnderline = prefs.getBoolean("withoutUnderline", false);
        consumeMoney = prefs.getBoolean("consumeMoney", false);
        consume_no_money = prefs.getBoolean("consume_no_money", false);
        open_hero_fight = prefs.getBoolean("open_hero_fight", true);
        open_hero_fight_splicing = prefs.getBoolean("open_hero_fight_splicing", false);
        save_screenshots = prefs.getBoolean("save_screenshots", true);

        String tempStr = "javascript:var style = document.createElement('style'); style.innerHTML = '";

        if (withoutUnderline){
            tempStr+=" body a { text-decoration: none; } ";
        }
        tempStr+="'; document.head.appendChild(style);";
//                String a = "javascript:var style = document.createElement('style'); style.innerHTML = 'body a { text-decoration: none; } body{background:" + hexColor + "}'; document.head.appendChild(style);"
        webView.loadUrl(tempStr);
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        initSetting();
    }

    private void toJieBiao() {
        if (cookie == null || cookie.isEmpty()) {
            show("请先登录");
            return;
        }
        Intent hijacker = new Intent(MainActivity.this, HijackerActivity.class);
        startActivity(hijacker);
    }
    private void toPinJieUrl(int type) {
        // 获取当前页面的 HTML 内容
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                allPageContent.setLength(0);
                String id = NetWorkUtils.getParam(webView.getUrl(), "id");
                if (Utils.isNotEmpty(id)) {
                    String url = "";
                    if (type == 1){
                        url = Urls.KNIGHTFIGHT_PAGE.getUrl();
                    }else if (type == 2){
                        url = Urls.SHOWWULINREP_PAGE.getUrl();
                    }else if (type == 3){
                        url = Urls.VIEWFIGHT_PAGE.getUrl();
                    }else if (type == 4){
                        url = Urls.KNIGHTARENA_PAGE.getUrl();
                    }
                    heroFightService.getFightVideo(url + id, new MyCallBack() {
                        @Override
                        public void onSuccess(ResultEntity obj) {
                            if (obj.isSuccess()) {
                                allPageContent.append(StrToJsonUtil.getQunXia(obj.getData().toString()));
                                if (open_hero_fight_splicing) {
                                    // 确保在主线程中获取webView的URL
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            fetchPageContent(webView.getUrl());
                                        }
                                    });
                                }else {
                                    // 向html添加一段内容到最前面
                                    String escapedContent = escapeJavaScriptString(allPageContent.toString());
                                    new Handler(Looper.getMainLooper()).post(() -> webView.loadUrl("javascript:document.body.insertAdjacentHTML('afterbegin', '" + escapedContent + "');"));
                                }
                            } else {
                                toPinJieUrl(type);
                            }
                        }

                        @Override
                        public void onFailure(ResultEntity obj) {
                            toPinJieUrl(type);
                        }
                    });
                }
            }
        });
    }

    // 添加JavaScript字符串转义方法
    private String escapeJavaScriptString(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")   // 首先转义反斜杠
                .replace("'", "\\'")      // 转义单引号
                .replace("\"", "\\\"")    // 转义双引号
                .replace("\n", "\\n")     // 转义换行符
                .replace("\r", "\\r")     // 转义回车符
                .replace("\t", "\\t");    // 转义制表符
    }
    private void fetchPageContent(String nextPageUrl) {
        pinJieCount += 1;
        if(open_hero_fight_splicing) {
            show("正在拼接第" + pinJieCount + "页...");
        }
        // 使用 OkHttp 或 Retrofit 发起网络请求获取下一页的内容
        OkHttpClient client = new OkHttpClient();
        if (!nextPageUrl.contains("http")) {
            nextPageUrl = "https:" + nextPageUrl;
        }
        nextPageUrl =nextPageUrl.replaceAll("&amp;","&");
        final String finalNextURL = nextPageUrl;
        Log.d(TAG, "fetchPageContent: " + finalNextURL);

        Request request = new Request.Builder()
                .url(finalNextURL.replace("\"", ""))
                .addHeader("Cookie", cookie)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String nextPageContent = response.body().string();

                    // 检查返回内容是否包含“系统繁忙”
                    if (nextPageContent.contains("系统繁忙")) {
                        retryFetch(finalNextURL);  // 调用重试方法
                    } else {
                        // 拼接下一页的内容
                        if(nextPageContent.contains("上一页") && nextPageContent.contains("下一页")){
                                // 保留"回合"之前的内容和"回合"之后的内容，删除中间部分
                            nextPageContent = NetWorkUtils.removeGuocheng(nextPageContent.substring(nextPageContent.indexOf("回合"), nextPageContent.indexOf("<a")));
                        }else if(nextPageContent.contains("下一页")){
                            nextPageContent = NetWorkUtils.removeGuocheng(nextPageContent.substring(nextPageContent.indexOf("【乐斗过程】"), nextPageContent.indexOf("<a")));
                        }else if (nextPageContent.contains("上一页")){
                            int index = 0;
                            if (nextPageContent.contains("回合")){
                                index = nextPageContent.indexOf("回合");
                            }else{
                                index = nextPageContent.indexOf("战斗结束");
                            }
                            nextPageContent = nextPageContent.substring(index, nextPageContent.indexOf("</card>"));
                        }
                        allPageContent.append(nextPageContent).append("\n");
                        // 继续获取下一页
                        checkNextPage(finalNextURL);
                    }
                } else {
                    // 请求失败，重新加载
                    retryFetch(finalNextURL);
                }
            }
        });
    }
    // 检查下一页链接并继续
    private void checkNextPage(String currentPageUrl) {
        if (!currentPageUrl.contains("http")) {
            currentPageUrl = "https:" + currentPageUrl;
        }
        currentPageUrl =currentPageUrl.replaceAll("&amp;","&");
        final String finalNextURL = currentPageUrl;
        // 通过请求获取当前页面HTML，查找“下一页”链接
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(finalNextURL.replace("\"", ""))
                .addHeader("Cookie", cookie)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String pageContent = response.body().string();
                    if (hasStartedMerging) {
                        // 使用正则或 JS 解析方法查找“下一页”链接
                        Pattern nextPagePattern = Pattern.compile("<a.*?href=\"(.*?)\".*?>下一页</a>");
                        Matcher matcher = nextPagePattern.matcher(pageContent);
                        if (matcher.find() && open_hero_fight_splicing) {
                            String nextPageUrl = matcher.group(1);
                            fetchPageContent(nextPageUrl);
                        } else {
                            // 没有下一页，拼接所有页面内容并展示
                            String html = "<html><body><div id='content-container' style='font-size: 19px;'>" + allPageContent.toString() + "</div></body></html>";
                            String finalContent = NetWorkUtils.addColor(html);
                            runOnUiThread(() -> {
                                try {
                                    // 创建JSON对象来安全传递内容
                                    JSONObject json = new JSONObject();
                                    json.put("content", finalContent);
                                    json.put("title", webView.getTitle());

                                    String javascript =
                                            "var data = " + json.toString() + ";" +
                                                    "document.body.innerHTML = data.content;" +
                                                    "document.title = data.title;";

                                    webView.evaluateJavascript(javascript, null);
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            });
//                            runOnUiThread(() -> webView.loadDataWithBaseURL(MobileUrls.INDEX_URL.getUrl(), finalContent, "text/html", "UTF-8", null));
                        }
                    }
                } else {
                    // 请求失败，重试
                    retryFetch(finalNextURL);
                }
            }
        });
    }

    // 重试方法
    private void retryFetch(String url) {
        // 延迟 3 秒后重试加载页面
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Log.d(TAG, "页面加载失败，正在重试...");
            fetchPageContent(url);
        }, 1000);
    }
    // JavaScript 接口类
    class MyJavaScriptInterface {
        @JavascriptInterface
        public void getPageContent(String htmlContent) {
            // 在这里处理获取到的页面 HTML 内容
            contentHtml = htmlContent;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

}