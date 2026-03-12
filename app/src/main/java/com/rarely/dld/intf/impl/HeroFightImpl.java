package com.rarely.dld.intf.impl;

import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.HeroFightService;

import org.json.JSONObject;

public class HeroFightImpl implements HeroFightService {
    @Override
    public void getFightVideo(String url, MyCallBack callBack) {
        NetworkClient.getRequestClient(url, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity baseInfoEntity = new ResultEntity();
                baseInfoEntity.setSuccess( true);
                try {
                    if (obj.optString("result").equals("0")) {
                        baseInfoEntity.setData(obj.optString("string"));
                        callBack.onSuccess(baseInfoEntity);
                    } else {
                        callBack.onFailure(getFailEntity(obj));
                    }
                }catch (Exception e){
                    e.printStackTrace();
                    callBack.onFailure(getFailEntity(obj));
                }

            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }



    private ResultEntity getFailEntity(JSONObject obj) {
        ResultEntity resultEntity = new ResultEntity();
        try {
            resultEntity.setResult(obj.getInt("result"));
            resultEntity.setMsg(obj.optString("msg"));
        }catch(Exception e){
            resultEntity.setResult(-1);
            resultEntity.setMsg(e.getMessage());
        }
        return resultEntity;
    }
}