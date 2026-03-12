package com.rarely.dld.interceptor;

import com.rarely.dld.bean.ResultEntity;


public interface ObjectCallBack {
    void onSuccess(ResultEntity obj);
    void onFailure(ResultEntity obj);
}
