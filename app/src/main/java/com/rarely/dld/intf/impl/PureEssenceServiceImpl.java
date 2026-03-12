package com.rarely.dld.intf.impl;

import com.rarely.dld.emun.EnhanceUrls;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.PureEssenceService;

import org.json.JSONObject;

public class PureEssenceServiceImpl implements PureEssenceService {
    @Override
    public void getUserComUrl(String url,CallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.USER_CON_URL.getUrl()+url, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                callBack.onSuccess(obj);
            }
            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(obj);
            }
        });
    }
}
