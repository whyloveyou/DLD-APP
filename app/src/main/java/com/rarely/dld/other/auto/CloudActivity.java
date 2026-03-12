package com.rarely.dld.other.auto;


import android.content.Intent;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;


import com.rarely.dld.R;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.util.ToastUtils;

public class CloudActivity extends BaseActivity{

    private WebView cloudWebView;
    private String originalUrl; // 保存原始URL
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_cloud);
        setupActionBar();
        createWebView();
    }
    private void createWebView(){
        cloudWebView = findViewById(R.id.cloudWebView);

//        originalUrl = "https://e09.cn/cloud.html?cookie="+AuthInterceptor.getInstance().getCookie()+"&auth="+ AuthInterceptor.getInstance().getAuthorization();
        originalUrl = "https://e09.cn/cloud.html?cookie="+AuthInterceptor.getInstance().getCookie()+"&auth="+ AuthInterceptor.getInstance().getAuthorization();
        // 动态设置 WebView 宽度为屏幕宽度
        WebSettings settings = cloudWebView.getSettings();
        // 启用JavaScript（现代网站依赖）
        settings.setJavaScriptEnabled(true);
        // 启用DOM存储（HTML5本地存储需要）
        settings.setDomStorageEnabled(true);
        // 允许文件访问（部分网站可能引用本地资源）
        settings.setAllowFileAccess(true);
        // 支持通过JS打开新窗口
        settings.setJavaScriptCanOpenWindowsAutomatically(true);

        // 移动端专用设置
        settings.setUseWideViewPort(true);  // 使用viewport元标签
        settings.setLoadWithOverviewMode(true);  // 页面加载时缩放到屏幕宽度
        settings.setSupportZoom(false);  // 移动端通常不需要缩放
        settings.setBuiltInZoomControls(false);  // 禁用内置缩放控件
        settings.setDisplayZoomControls(false);  // 隐藏缩放控件

        // 移动端渲染优化
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setDatabaseEnabled(true);

        // 禁用过度滚动效果（移动端下拉刷新效果）
        cloudWebView.setOverScrollMode(WebView.OVER_SCROLL_NEVER);

        // 设置用户代理字符串为移动端
        settings.setUserAgentString("Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.120 Mobile Safari/537.36");

        // 设置WebViewClient处理页面加载事件
        cloudWebView.setWebViewClient(new WebViewClient() {
            // 页面开始加载
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                // 可以在这里显示加载进度条
            }

            // 页面加载完成
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // 页面加载成功，隐藏错误提示（如果有的话）
            }

            // 处理页面加载错误
            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                // 检查是否是主框架的错误
                if (request.isForMainFrame()) {
                    // 显示自定义错误页面或提示
                    showLoadErrorPage(view);
                }
            }

            // 处理HTTP错误（如404、500等）
            @Override
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                super.onReceivedHttpError(view, request, errorResponse);
                // 检查是否是主框架的错误
                if (request.isForMainFrame()) {
                    // 显示自定义错误页面或提示
                    showLoadErrorPage(view);
                }
            }

            // 处理SSL错误
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                // 可以选择继续加载或显示错误
                // 显示错误提示
                showLoadErrorPage(view);
            }
        });

        cloudWebView.loadUrl(originalUrl);
        findViewById(R.id.btn_auto_log).setOnClickListener((View view)->{
            startActivity(new Intent(CloudActivity.this, AutoLogActivity.class));
        });
//        cloudWebView.loadUrl(MobileUrls.INDEX_URL.getUrl());
//        cloudWebView.loadUrl("https://layui.dev/docs/2/form/");
    }

    // 显示加载失败的自定义页面

    // 显示加载失败的自定义页面
    // 显示加载失败的自定义页面
    private void showLoadErrorPage(WebView webView) {
        String errorHtml = "<html>" +
                "<head>" +
                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
                "<style>" +
                "body { display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; background-color: #f5f5f5; font-family: Arial, sans-serif; }" +
                ".error-container { text-align: center; padding: 20px; }" +
                ".error-icon { font-size: 48px; color: #ff6b6b; margin-bottom: 20px; }" +
                ".error-title { font-size: 24px; color: #333; margin-bottom: 10px; }" +
                ".error-message { font-size: 16px; color: #666; margin-bottom: 20px; }" +
                ".retry-button { background-color: #4CAF50; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }" +
                ".retry-button:active { background-color: #45a049; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='error-container'>" +
                "<div class='error-icon'>⚠️</div>" +
                "<div class='error-title'>加载失败</div>" +
                "<div class='error-message'>页面加载出现问题，请稍后重试</div>" +
                "<button class='retry-button' id='retryBtn'>重新加载</button>" +
                "</div>" +
                "<script>" +
                "document.getElementById('retryBtn').addEventListener('click', function() {" +
                "    AndroidInterface.retryLoad();" +  // 调用Android接口
                "});" +
                "</script>" +
                "</body>" +
                "</html>";

        // 添加JavaScript接口
        webView.addJavascriptInterface(new WebAppInterface(), "AndroidInterface");
        webView.loadDataWithBaseURL(null, errorHtml, "text/html", "UTF-8", null);

    }
    // JavaScript接口类
    public class WebAppInterface {
        @JavascriptInterface
        public void retryLoad() {
            runOnUiThread(() -> {
                cloudWebView.loadUrl(originalUrl);
            });
        }
    }
    private void show(String msg) {
        runOnUiThread(() -> {
            ToastUtils.show(CloudActivity.this, msg);
        });
    }

}