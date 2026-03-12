package com.rarely.dld.intf.impl;

import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.PublicRequest;
public class PublicRequestImpl implements PublicRequest {
    @Override
    public void postRequest(String url,String json,MyCallBack callBack) {
        NetworkClient.postRequestClientInterior(url,json, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                callBack.onSuccess(obj);
            }

            @Override
            public void onFailure(ResultEntity obj) {
                callBack.onFailure(obj);
            }
        });
    }
    @Override
    public void getRequest(String url,MyCallBack callBack) {
        NetworkClient.getRequestClientInterior(url, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                callBack.onSuccess(obj);
            }

            @Override
            public void onFailure(ResultEntity obj) {
                callBack.onFailure(obj);
            }
        });
    }
}