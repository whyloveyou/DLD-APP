package com.rarely.dld.interceptor;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor{
    private String cookie;
    private String qq;
    private String authorization;

    public String getAuthorization() {
        return authorization;
    }

    public void setAuthorization(String authorization) {
        this.authorization = authorization;
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq;
    }

    private static AuthInterceptor interceptor;
    private AuthInterceptor() {

    }

    public String getCookie() {
        return cookie;
    }

    public void setCookie(String cookie) {
        this.cookie = cookie;
    }

    public static AuthInterceptor getInstance(){
        if(interceptor == null){
            interceptor = new AuthInterceptor();
        }
        return interceptor;
    }
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request originalRequest = chain.request();
        // 构建新的请求，可以在此处添加或修改请求头
        Request newRequest = originalRequest.newBuilder()
                .header("Cookie", getInstance().getCookie()==null ?"":getInstance().getCookie())
                .method(originalRequest.method(), originalRequest.body())
                .build();

        // 继续请求链
        return chain.proceed(newRequest);
    }
}
