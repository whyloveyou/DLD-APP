package com.rarely.dld.intf.impl;

import android.util.Log;

import com.rarely.dld.bean.BaseInfoEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.base.BadgesEntity;
import com.rarely.dld.bean.base.SkillEntity;
import com.rarely.dld.bean.base.SoulBeadEntity;
import com.rarely.dld.bean.base.StatusEntity;
import com.rarely.dld.bean.base.WeaponEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.BaseInfoCallBack;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.BaseInfoSearch;
import com.rarely.dld.intf.RewardsSearch;
import com.rarely.dld.util.Utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RewardsSearchImpl implements RewardsSearch {

    @Override
    public void dailyAward(MyCallBack callBack) {
        baseInfoCallBack(Urls.SIGN_URL.getUrl(),callBack);
    }

    @Override
    public void dailyOperator(MyCallBack callBack) {
        baseInfoCallBack(Urls.GIFT_URL.getUrl(),callBack);
    }

    @Override
    public void dailyTalent(MyCallBack callBack) {
        baseInfoCallBack(Urls.TALENT_URL.getUrl(),callBack);
    }

    @Override
    public void dailyNoBooks(MyCallBack callBack) {
        baseInfoCallBack(Urls.NO_WORD_URL.getUrl(),callBack);
    }

    @Override
    public void birthday(MyCallBack callBack) {
        baseInfoCallBack(Urls.BIRTHDAY_URL.getUrl(),callBack);
    }

    @Override
    public void birthdayWish(MyCallBack callBack) {
        baseInfoCallBack(Urls.BIRTHDAY_WISH_URL.getUrl(),callBack);
    }

    @Override
    public void qsinginwl(MyCallBack callBack) {
        baseInfoCallBack(Urls.WU_LIN_SIGN.getUrl(),callBack);
    }

    // 功用方法
    private void baseInfoCallBack(String url,MyCallBack callBack){
        NetworkClient.getRequestClient(url, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                Log.d("TAG", "onSuccess: "+String.valueOf(obj));
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    resultEntity.setResult(obj.getInt("result"));
                    resultEntity.setMsg(obj.getString("msg"));
                    callBack.onSuccess(resultEntity);
                }catch(Exception e){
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
            resultEntity.setMsg(obj.getString("msg"));
        }catch(Exception e){
            resultEntity.setResult(-1);
            resultEntity.setMsg(e.getMessage());
        }
        return resultEntity;

    }
}