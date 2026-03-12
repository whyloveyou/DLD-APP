package com.rarely.dld.intf.impl;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.join.UserCookieEntity;
import com.rarely.dld.emun.JoinUrls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;

import com.rarely.dld.intf.UserInfoIt;

import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;



public class UserInfoImpl implements UserInfoIt {
    @Override
    public void saveUserInfo(MyCallBack callBack) {
        try {
            String json = "{\"qq\":\"" + AuthInterceptor.getInstance().getQq() + "\",\"cookie\":\"" + AuthInterceptor.getInstance().getCookie() + "\"}";
            NetworkClient.postRequestClient(JoinUrls.LOGIN_URL.getUrl(), json, new CallBack() {
                @Override
                public void onSuccess(JSONObject obj) {
                    ResultEntity resultEntity = new ResultEntity();
                    try {
                        if (obj.getInt("code") == 0) {
                            resultEntity.setMsg(obj.optString("msg"));
                            UserCookieEntity userCookieEntity = new UserCookieEntity();
                            JSONObject data = obj.getJSONObject("data");
                            userCookieEntity.setCookie(data.optString("cookie"));
                            userCookieEntity.setId(data.optString("id"));
                            userCookieEntity.setWending(data.optInt("wending", 0));
                            userCookieEntity.setLevel(data.optInt("level"));
                            userCookieEntity.setQq(data.optString("qq"));
                            userCookieEntity.setVipTime(data.optString("vipTime", ""));
                            userCookieEntity.setWulin(data.optInt("wulin", 0));
                            userCookieEntity.setFeisheng(data.optInt("feisheng", 0));
                            userCookieEntity.setJin(data.optInt("jin", 0));
                            userCookieEntity.setQunxia(data.optInt("qunxia", 0));
                            userCookieEntity.setXie(data.optInt("xie", 0));
                            userCookieEntity.setFree(data.optInt("free", 0));
                            userCookieEntity.setMengzhu(data.optInt("mengzhu", 0));
                            userCookieEntity.setLibationAll(data.optInt("libationAll", 0));
                            userCookieEntity.setInn(data.optInt("inn", 0));
                            userCookieEntity.setChivalry(data.optInt("chivalry", 0));
                            userCookieEntity.setXunxian(data.optInt("xunxian", 0));
                            userCookieEntity.setPilgrimage(data.optInt("pilgrimage", 0));
                            userCookieEntity.setShang(data.optInt("shang", 0));
                            userCookieEntity.setShangsail(data.optString("shangsail", ""));
                            userCookieEntity.setShangbuy(data.optString("shangbuy", ""));
                            userCookieEntity.setLibation(data.optString("libation", ""));
                            userCookieEntity.setCombat(data.optString("combat", ""));
                            userCookieEntity.setFaction(data.optString("faction", ""));
                            userCookieEntity.setWdzw(data.optInt("wdzw", 0));
                            userCookieEntity.setQunxiong(data.optInt("qunxiong", 0));
                            userCookieEntity.setXialv(data.optInt("xialv", 0));
                            userCookieEntity.setRewards(data.optInt("rewards", 0));
                            userCookieEntity.setPaiqian(data.optInt("paiqian", 0));
                            userCookieEntity.setFactionId(data.optString("factionId", "0"));
                            userCookieEntity.setPaiqianXia(data.optString("paiqianXia", ""));
                            userCookieEntity.setKuang(data.optInt("kuang", 0));
                            userCookieEntity.setExchangeShop(data.optString("exchangeShop", ""));
//                        dw_sy_open,dw_lilian,dw_huanjing,dw_gf;
                            userCookieEntity.setDwSyOpen(data.optString("dwSyOpen", ""));
                            userCookieEntity.setDwLilian(data.optString("dwLilian", ""));
                            userCookieEntity.setDwHuanjing(data.optString("dwHuanjing", ""));
                            userCookieEntity.setDwGf(data.optString("dwGf", ""));
//                          dw, dwLj,dwMxzl,dwSyDh,dwSyFh,dwCds,dwHjmz,dwYabiao,dwJbName,dw_sy_ceng,dw_jb_power;
                            userCookieEntity.setDw(data.optInt("dw", 0));
                            userCookieEntity.setDwSyCeng(data.optInt("dwSyCeng", 0));
                            userCookieEntity.setDwLj(data.optInt("dwLj", 0));
                            userCookieEntity.setDwMxzl(data.optInt("dwMxzl", 0));
                            userCookieEntity.setDwSyDh(data.optInt("dwSyDh", 0));
                            userCookieEntity.setDwSyFh(data.optInt("dwSyFh", 0));
                            userCookieEntity.setDwCds(data.optInt("dwCds", 0));
                            userCookieEntity.setDwHjmz(data.optInt("dwHjmz", 0));
                            userCookieEntity.setDwYabiao(data.optInt("dwYabiao", 0));
                            userCookieEntity.setDwJbName(data.optInt("dwJbName", 0));
                            userCookieEntity.setDwJbPower(data.optInt("dwJbPower", 0));


                            AuthInterceptor.getInstance().setAuthorization(data.optString("accessToken"));
                            resultEntity.setData(userCookieEntity);
                        }
                        callBack.onSuccess(resultEntity);
                    } catch (Exception e) {
                        e.printStackTrace();
                        resultEntity.setMsg(e.getMessage());
                        resultEntity.setSuccess(false);
                        resultEntity.setResult(-1);
                        callBack.onFailure(resultEntity);
                    }

                }

                @Override
                public void onFailure(JSONObject obj) {
                    callBack.onFailure(new ResultEntity(-1, false, "系统异常！"));
                }
            });
        }catch (Exception e){
            callBack.onFailure(new ResultEntity(-1, false, "系统异常！"));
        }
    }


    @Override
    public void postRequestClient(String url,String json, MyCallBack callBack) {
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
    @Override
    public void getUserInfo(MyCallBack callBack) {
        NetworkClient.postRequestClient(JoinUrls.SAVEWENDING.getUrl(), "", new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    if (obj.getInt("code") == 0) {
                        resultEntity.setMsg(obj.optString("msg"));
                        UserCookieEntity userCookieEntity = new UserCookieEntity();
                        JSONObject data = obj.getJSONObject("data");
                        userCookieEntity.setCookie(data.optString("cookie"));
                        userCookieEntity.setId(data.optString("id"));
                        userCookieEntity.setWending(data.optInt("wending"));
                        userCookieEntity.setLevel(data.optInt("level"));
                        userCookieEntity.setQq(data.optString("qq"));
                        userCookieEntity.setVipTime(data.optString("vip_time"));
                        resultEntity.setData(userCookieEntity);
                    }
                    callBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    resultEntity.setMsg(e.getMessage());
                    resultEntity.setSuccess(false);
                    resultEntity.setResult(-1);
                    callBack.onFailure(resultEntity);
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(new ResultEntity(-1,false,"系统异常！"));
            }
        });
    }
    @Override
    public void saveWendingData(UserCookieEntity userCookieEntity,MyCallBack callBack) {
        JSONObject jsonObject = new JSONObject();
        List<String> attributeNames = userCookieEntity.getAttributeNames();
        for (String attributeName : attributeNames) {
            try {
                Method method = userCookieEntity.getClass().getMethod("get" + capitalize(attributeName));
                Object value = method.invoke(userCookieEntity);
                jsonObject.put(attributeName, value);
            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                // 处理异常
                e.printStackTrace();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        String json = jsonObject.toString();

        NetworkClient.postRequestClient(JoinUrls.SAVEWENDING.getUrl(), json, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    if (obj.getInt("code") == 0) {
                        resultEntity.setMsg(obj.optString("msg"));
                        resultEntity.setData(userCookieEntity);
                    }
                    callBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    resultEntity.setMsg(e.getMessage());
                    resultEntity.setSuccess(false);
                    resultEntity.setResult(-1);
                    callBack.onFailure(resultEntity);
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(new ResultEntity(-1,false,"系统异常！"));
            }
        });
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
