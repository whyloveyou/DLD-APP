package com.rarely.dld.other;

import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;

import org.json.JSONException;
import org.json.JSONObject;

public class HttpUtils {
    public static void getRequest(String url, MyCallBack callBack) {
        NetworkClient.getRequestClient(url, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    resultEntity.setData(obj.get("data"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                callBack.onSuccess(resultEntity);
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }
    public static void postRequestClient(String url, String json, MyCallBack callBack) {
        NetworkClient.postRequestClientInterior(url, json, new MyCallBack() {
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

    private static ResultEntity getFailEntity(JSONObject obj) {
        ResultEntity resultEntity = new ResultEntity();
        resultEntity.setSuccess(false);
        try {
            resultEntity.setResult(obj.optInt("result"));
            resultEntity.setMsg(obj.optString("msg"));
        } catch (Exception e) {
            resultEntity.setResult(-1);
            resultEntity.setMsg(e.getMessage());
        }
        return resultEntity;
    }
}
