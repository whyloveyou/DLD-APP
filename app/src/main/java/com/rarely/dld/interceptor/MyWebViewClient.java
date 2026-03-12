package com.rarely.dld.interceptor;

import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class MyWebViewClient extends WebViewClient {
//    @Override
//    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
//        String url = request.getUrl().toString();
//        if (url.startsWith("http://")) {
//            // 将 http:// 修改为 https://
//            url = url.replace("http://", "https://");
//            try {
//                URL newUrl = new URL(url);
//                return super.shouldInterceptRequest(view, new WebResourceRequest(newUrl, request.getRequestHeaders()));
//            } catch (MalformedURLException e) {
//                e.printStackTrace();
//            }
//        }
//        return super.shouldInterceptRequest(view, request);
//    }
//@Override
//public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
//    String url = request.getUrl().toString();
//    Log.d("shouldInterceptRequest", ": "+url);
//    if (url.startsWith("http://")) {
//        // 将 http:// 修改为 https://
//        url = url.replace("http://", "https://");
//        String finalUrl = url;
//        Log.d("  String finalUrl = url;", ": "+finalUrl);
//        // 调用父类的 shouldInterceptRequest 方法，传入修改后的 WebResourceRequest
//        return super.shouldInterceptRequest(view, new WebResourceRequest() {
//            @Override
//            public Uri getUrl() {
//                Log.d("getUrl", ": "+finalUrl);
//                return Uri.parse(finalUrl);
//            }
//
//            @Override
//            public boolean isForMainFrame() {
//                return false;
//            }
//
//            @Override
//            public boolean isRedirect() {
//                return false;
//            }
//
//            @Override
//            public boolean hasGesture() {
//                return false;
//            }
//
//            @Override
//            public String getMethod() {
//                return null;
//            }
//
//            @Override
//            public Map<String, String> getRequestHeaders() {
//                return null;
//            }
//
////            @Override
////            public boolean isForMainFrame() {
////                return request.isForMainFrame();
////            }
////
////            @Override
////            public boolean isRedirect() {
////                return request.isRedirect();
////            }
////
////            @Override
////            public boolean hasGesture() {
////                return request.hasGesture();
////            }
////
////            @Override
////            public String getMethod() {
////                return request.getMethod();
////            }
////
////            @Override
////            public Map<String, String> getRequestHeaders() {
////                return request.getRequestHeaders();
////            }
//        });
//    }
//    return super.shouldInterceptRequest(view, request);
//}
//    @Override
//    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
//        String url = request.getUrl().toString();
//        if (url.startsWith("http://")) {
//            // 将 http:// 修改为 https://
//            url = url.replace("http://", "https://");
//            view.loadUrl(url);
//            return true;
//        }
//        return super.shouldOverrideUrlLoading(view, request);
//    }

}
