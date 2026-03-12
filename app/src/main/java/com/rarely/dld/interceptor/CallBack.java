package com.rarely.dld.interceptor;

import org.json.JSONObject;

public interface CallBack {
    void onSuccess(JSONObject obj);
    void onFailure(JSONObject obj);
}
