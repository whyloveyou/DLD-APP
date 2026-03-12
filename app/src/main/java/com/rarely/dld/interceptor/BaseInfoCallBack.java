package com.rarely.dld.interceptor;

import com.rarely.dld.bean.BaseInfoEntity;

import org.json.JSONException;

public interface BaseInfoCallBack {
    void onSuccess(BaseInfoEntity obj) ;
    void onFailure(BaseInfoEntity obj) ;
}
