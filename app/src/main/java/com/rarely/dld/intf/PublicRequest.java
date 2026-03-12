package com.rarely.dld.intf;


import com.rarely.dld.interceptor.MyCallBack;

public interface PublicRequest {
    // 获取劫镖信息
    void postRequest(String url,String json, MyCallBack myCallBack);
    void getRequest(String url, MyCallBack myCallBack);
}
