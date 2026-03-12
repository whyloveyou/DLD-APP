package com.rarely.dld.intf.impl;

import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.WuLinEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.emun.JoinUrls;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.WuLinSearch;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class WuLinSearchImpl implements WuLinSearch {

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
    @Override
    public void getWuLinInfo(Integer area,Integer level,MyCallBack callBack) {
        String json = "{\"lv\":"+area+",\"level\":"+level+"}";
        NetworkClient.postRequestClient(JoinUrls.WU_LIN_INFO.getUrl(),json, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    if(obj.getInt("code")==0) {
                        resultEntity.setResult(0);
                        JSONObject o = obj.getJSONObject("data");
                        JSONArray arr = o.getJSONArray("records");
                        List<WuLinEntity> list = new ArrayList<>();
                        String type = "";
                        if(area==10){
                            addTitle(list,"无");
                        }
                        for (int i = 0; i < arr.length(); i++) {
                            WuLinEntity wuLinEntity = new WuLinEntity();
                            JSONObject jsonObject = arr.getJSONObject(i);
                            wuLinEntity.setArea(jsonObject.optString("area"));
                            wuLinEntity.setCombat(jsonObject.optString("combat"));
                            wuLinEntity.setArea(jsonObject.optString("area"));
                            wuLinEntity.setBadge(jsonObject.optString("badge"));
                            wuLinEntity.setCombat(jsonObject.optString("combat"));
                            wuLinEntity.setFaction(jsonObject.optString("faction"));
                            wuLinEntity.setGod(jsonObject.optString("god"));
                            wuLinEntity.setLevel(jsonObject.optString("level"));
                            wuLinEntity.setLv(jsonObject.optString("lv"));
                            wuLinEntity.setMemo(jsonObject.optString("memo"));
                            wuLinEntity.setName(jsonObject.optString("name"));
                            wuLinEntity.setPenetration(jsonObject.optString("penetration"));
                            wuLinEntity.setQq(jsonObject.optString("qq"));
                            wuLinEntity.setQuench(jsonObject.optString("quench"));
                            wuLinEntity.setStatus(jsonObject.optString("status"));
                            wuLinEntity.setUpdate_time(jsonObject.optString("updateTime"));
                            wuLinEntity.setId(jsonObject.optString("id"));
                            wuLinEntity.setSource(jsonObject.optString("source"));
                            wuLinEntity.setIs_boss(jsonObject.optString("isBoss"));
                            wuLinEntity.setUn_penetration(jsonObject.optString("unPenetration"));
                            if(!type.equals(wuLinEntity.getArea())){
                                type = wuLinEntity.getArea();
                                addTitle(list,type);
                            }
                            list.add(wuLinEntity);
                        }

                        resultEntity.setData(list);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onSuccess(getFailEntity(obj));
                    }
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

    private void addTitle(List<WuLinEntity> list,String type){
        WuLinEntity title = new WuLinEntity();
        title.setName("昵称");
        title.setArea(type+"赛区");
        title.setCombat("战力 ");
        title.setBadge("徽章");
        title.setFaction("帮派");
        title.setLevel("等级");
        title.setLv("");
        title.setMemo("备注");
        title.setPenetration("穿透");
        title.setQq("QQ");
        title.setQuench("淬火");
        title.setStatus("血/速/力/敏");
        title.setUn_penetration("抗穿透");
        title.setGod("神器");
        title.setUpdate_time("更新时间");
        title.setIs_boss("职位");
        title.setId("0");
        list.add(title);
    }
    @Override
    public void getFunctionColor(MyCallBack callBack) {

        NetworkClient.postRequestClient(JoinUrls.FACTION_COLOR_INFO.getUrl(),"", new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    if(obj.getInt("code")==0) {
                        resultEntity.setResult(0);
                        JSONArray arr = obj.getJSONArray("data");
                        List<KeyValueEntity> list = new ArrayList<>();
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject jsonObject = arr.getJSONObject(i);
                            KeyValueEntity keyValueEntity = new KeyValueEntity();
                            keyValueEntity.setKey(jsonObject.optString("factionId"));
                            keyValueEntity.setValue(jsonObject.optString("factionColor"));
                            list.add(keyValueEntity);
                        }
                        resultEntity.setData(list);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onSuccess(getFailEntity(obj));
                    }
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

    @Override
    public void getQQById(String id,MyCallBack callBack) {
        String json = "{\"id\":\""+id+"\"}";
        NetworkClient.postRequestClient(JoinUrls.SEARCH_QQ.getUrl(),json, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    if(obj.getInt("code")==0) {
                        resultEntity.setResult(0);
                        String qq = obj.optString("data");
                        resultEntity.setData(qq);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onSuccess(getFailEntity(obj));
                    }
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

    @Override
    public void saveWuLinQQ(String qq,MyCallBack callBack) {
        String json = "{\"qq\":"+qq+"}";
        NetworkClient.postRequestClient(JoinUrls.SAVE_WULIN_QQ.getUrl(),json, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    if(obj.getInt("code")==0) {
                        resultEntity.setResult(0);
                        String msg = obj.optString("data");
                        resultEntity.setData(msg);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onSuccess(getFailEntity(obj));
                    }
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
}