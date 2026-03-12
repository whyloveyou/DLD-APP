package com.rarely.dld.intf.impl;

import android.util.Log;

import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.enhance.GodEntity;
import com.rarely.dld.bean.enhance.GodSkillEntity;
import com.rarely.dld.emun.EnhanceUrls;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.EnhanceService;
import com.rarely.dld.other.BackpackActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class EnhanceServiceImpl implements EnhanceService {

    private ResultEntity getFailEntity(JSONObject obj) {
        ResultEntity resultEntity = new ResultEntity();
        try {
            resultEntity.setResult(obj.getInt("result"));
            resultEntity.setMsg(obj.getString("msg"));
        } catch (Exception e) {
            resultEntity.setResult(-1);
            resultEntity.setMsg(e.getMessage());
        }
        return resultEntity;
    }

    @Override
    public void getGodInfoList(MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.GOD_INFO.getUrl(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    if (obj.getInt("result") == 0) {
                        resultEntity.setResult(0);
                        JSONArray arr = obj.getJSONArray("magic_outfits");
                        List<GodEntity> list = new ArrayList<>();
                        for (int i = 0; i < arr.length(); i++) {
                            GodEntity god = new GodEntity();
                            JSONObject jsonObject = arr.getJSONObject(i);
                            god.setMagic_outfit_id(jsonObject.getString("magic_outfit_id"));
                            god.setMagic_outfit_name(jsonObject.getString("magic_outfit_name"));
                            god.setLevel(jsonObject.getString("level"));
                            god.setAuto_buy_advance_good(obj.getString("auto_buy_advance_good"));
                            god.setName(jsonObject.getString("name"));
                            god.setHp(jsonObject.getString("hp"));
                            god.setFighting_capacity(jsonObject.getString("fighting_capacity"));
                            god.setUpdate_good_id(jsonObject.getString("update_good_id"));
                            god.setUpdate_good_name(jsonObject.getString("update_good_name"));
                            god.setUpdate_consume(jsonObject.getString("update_consume"));
                            god.setUpdate_good_have(jsonObject.getString("update_good_have"));
                            god.setBless(jsonObject.getString("bless"));
                            god.setOld_bless(jsonObject.getString("old_bless"));
                            god.setNew_bless(jsonObject.getString("new_bless"));
                            god.setBless_limit(jsonObject.getString("bless_limit"));
                            god.setBless_forever(jsonObject.getString("bless_forever"));
                            god.setBless_gain_if_lose(jsonObject.getString("bless_gain_if_lose"));
                            god.setBless_expire(jsonObject.getString("bless_expire"));
                            god.setBonus_good_id(jsonObject.getString("bonus_good_id"));
                            god.setBonus_good_name(jsonObject.getString("bonus_good_name"));
                            god.setBonus_good_limit(jsonObject.getString("bonus_good_limit"));
                            god.setBonus_fighting_capacity(jsonObject.getString("bonus_fighting_capacity"));
                            god.setBonus_good_used(jsonObject.getString("bonus_good_used"));
                            god.setBonus_good_have(jsonObject.getString("bonus_good_have"));
                            god.setUpdate_success_rate(jsonObject.getString("update_success_rate"));
                            List<GodSkillEntity> skills = new ArrayList<>();
                            JSONArray arr1 = jsonObject.getJSONArray("skills");
                            for (int j = 0; j < arr1.length(); j++) {
                                GodSkillEntity godSkill = new GodSkillEntity();
                                JSONObject jsonObject1 = arr1.getJSONObject(j);
                                godSkill.setAuto_buy_skill_good(obj.getString("auto_buy_skill_good"));
                                godSkill.setSkill_id(jsonObject1.getString("skill_id"));
                                godSkill.setSkill_name(jsonObject1.getString("skill_name"));
                                godSkill.setSkill_level(jsonObject1.getString("skill_level"));
                                godSkill.setSkill_desc(jsonObject1.getString("skill_desc"));
                                godSkill.setSucess_desc(jsonObject1.getString("sucess_desc"));
                                godSkill.setSuit_level(jsonObject1.getString("suit_level"));
                                godSkill.setUpdate_consume_good_num(jsonObject1.getString("update_consume_good_num"));
                                godSkill.setSkill_fighting_capacity(jsonObject1.getString("skill_fighting_capacity"));
                                godSkill.setNext_skill_id(jsonObject1.getString("next_skill_id"));
                                godSkill.setNext_skill_name(jsonObject1.getString("next_skill_name"));
                                godSkill.setNext_skill_level(jsonObject1.getString("next_skill_level"));
                                godSkill.setNext_skill_fighting_capacity(jsonObject1.getString("next_skill_fighting_capacity"));
                                godSkill.setNext_skill_desc(jsonObject1.getString("next_skill_desc"));
                                godSkill.setNext_update_consume_good_id(jsonObject1.getString("next_update_consume_good_id"));
                                godSkill.setNext_update_consume_good_num(jsonObject1.getString("next_update_consume_good_num"));
                                godSkill.setNext_sucess_desc(jsonObject1.getString("next_sucess_desc"));
                                skills.add(godSkill);
                            }
                            god.setSkills(skills);
                            list.add(god);
                        }
                        resultEntity.setData(list);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onFailure(getFailEntity(obj));
                    }
                } catch (Exception e) {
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
    public void getZhuanJingInfoList(MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.GOD_INFO.getUrl(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    if (obj.getInt("result") == 0) {
                        resultEntity.setResult(0);
                        JSONArray arr = obj.getJSONArray("magic_outfits");
                        List<GodEntity> list = new ArrayList<>();
                        for (int i = 0; i < arr.length(); i++) {
                            GodEntity god = new GodEntity();
                            JSONObject jsonObject = arr.getJSONObject(i);
                            god.setMagic_outfit_id(jsonObject.getString("magic_outfit_id"));
                            god.setMagic_outfit_name(jsonObject.getString("magic_outfit_name"));
                            god.setLevel(jsonObject.getString("level"));
                            god.setAuto_buy_advance_good(obj.getString("auto_buy_advance_good"));
                            god.setName(jsonObject.getString("name"));
                            god.setHp(jsonObject.getString("hp"));
                            god.setFighting_capacity(jsonObject.getString("fighting_capacity"));
                            god.setUpdate_good_id(jsonObject.getString("update_good_id"));
                            god.setUpdate_good_name(jsonObject.getString("update_good_name"));
                            god.setUpdate_consume(jsonObject.getString("update_consume"));
                            god.setUpdate_good_have(jsonObject.getString("update_good_have"));
                            god.setBless(jsonObject.getString("bless"));
                            god.setOld_bless(jsonObject.getString("old_bless"));
                            god.setNew_bless(jsonObject.getString("new_bless"));
                            god.setBless_limit(jsonObject.getString("bless_limit"));
                            god.setBless_forever(jsonObject.getString("bless_forever"));
                            god.setBless_gain_if_lose(jsonObject.getString("bless_gain_if_lose"));
                            god.setBless_expire(jsonObject.getString("bless_expire"));
                            god.setBonus_good_id(jsonObject.getString("bonus_good_id"));
                            god.setBonus_good_name(jsonObject.getString("bonus_good_name"));
                            god.setBonus_good_limit(jsonObject.getString("bonus_good_limit"));
                            god.setBonus_fighting_capacity(jsonObject.getString("bonus_fighting_capacity"));
                            god.setBonus_good_used(jsonObject.getString("bonus_good_used"));
                            god.setBonus_good_have(jsonObject.getString("bonus_good_have"));
                            god.setUpdate_success_rate(jsonObject.getString("update_success_rate"));
                            List<GodSkillEntity> skills = new ArrayList<>();
                            JSONArray arr1 = jsonObject.getJSONArray("skills");
                            for (int j = 0; j < arr1.length(); j++) {
                                GodSkillEntity godSkill = new GodSkillEntity();
                                JSONObject jsonObject1 = arr1.getJSONObject(j);
                                godSkill.setAuto_buy_skill_good(obj.getString("auto_buy_skill_good"));
                                godSkill.setSkill_id(jsonObject1.getString("skill_id"));
                                godSkill.setSkill_name(jsonObject1.getString("skill_name"));
                                godSkill.setSkill_level(jsonObject1.getString("skill_level"));
                                godSkill.setSkill_desc(jsonObject1.getString("skill_desc"));
                                godSkill.setSucess_desc(jsonObject1.getString("sucess_desc"));
                                godSkill.setSuit_level(jsonObject1.getString("suit_level"));
                                godSkill.setUpdate_consume_good_num(jsonObject1.getString("update_consume_good_num"));
                                godSkill.setSkill_fighting_capacity(jsonObject1.getString("skill_fighting_capacity"));
                                godSkill.setNext_skill_id(jsonObject1.getString("next_skill_id"));
                                godSkill.setNext_skill_name(jsonObject1.getString("next_skill_name"));
                                godSkill.setNext_skill_level(jsonObject1.getString("next_skill_level"));
                                godSkill.setNext_skill_fighting_capacity(jsonObject1.getString("next_skill_fighting_capacity"));
                                godSkill.setNext_skill_desc(jsonObject1.getString("next_skill_desc"));
                                godSkill.setNext_update_consume_good_id(jsonObject1.getString("next_update_consume_good_id"));
                                godSkill.setNext_update_consume_good_num(jsonObject1.getString("next_update_consume_good_num"));
                                godSkill.setNext_sucess_desc(jsonObject1.getString("next_sucess_desc"));
                                skills.add(godSkill);
                            }
                            god.setSkills(skills);
                            list.add(god);
                        }
                        resultEntity.setData(list);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onFailure(getFailEntity(obj));
                    }
                } catch (Exception e) {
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
    public void getShopInfoList(Integer type, MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.SHOP_INFO.getUrl()+type, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    if (obj.getInt("result") == 0) {
                        resultEntity.setResult(0);
                        JSONObject jsonObject = obj.getJSONObject("values");
                        JSONArray names = jsonObject.names();
                        Integer count = jsonObject.getInt(names.get(0).toString());
                        resultEntity.setData(count);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onFailure(getFailEntity(obj));
                    }
                } catch (Exception e) {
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
    public void getBackpackInfoList(MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.PACKAGE_URL.getUrl() + AuthInterceptor.getInstance().getQq(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj)  {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    if (obj.getInt("result") == 0) {
                        resultEntity.setResult(0);
                        JSONArray jsonArray = obj.getJSONArray("bag");
                        List<BackpackEntity> backpackEntities = new ArrayList<>();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            BackpackEntity backpackEntity = new BackpackEntity();
                            backpackEntity.setId(jsonObject.getString("id"));
                            backpackEntity.setName(jsonObject.getString("name"));
                            backpackEntity.setNum(jsonObject.getString("num"));
                            backpackEntity.setPic(jsonObject.getString("pic"));
                            backpackEntity.setPrice(jsonObject.getString("price"));
                            backpackEntity.setStorage(jsonObject.getString("storage"));
                            backpackEntity.setType(jsonObject.getString("type"));
                            backpackEntity.setGoods_type(jsonObject.getString("goods_type"));
                            backpackEntity.setCanuse(jsonObject.getString("canuse"));
                            backpackEntity.setDesc(jsonObject.getString("desc"));
                            backpackEntities.add(backpackEntity);
                        }
                        resultEntity.setData(backpackEntities);
                        callBack.onSuccess(resultEntity);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                    callBack.onFailure(getFailEntity(obj));
                }
            }

            @Override
            public void onFailure(JSONObject obj)  {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }
    @Override
    public void getShopAthleticsList(MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.SHOP_ATHLETICS.getUrl(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    if (obj.getInt("result") == 0) {
                        resultEntity.setResult(0);
                        Integer count = obj.getInt("reward_points");
                        resultEntity.setData(count);
                        callBack.onSuccess(resultEntity);
                    }else{
                        callBack.onFailure(getFailEntity(obj));
                    }
                } catch (Exception e) {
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
    public void toUpMaxiCostume(String lastUrl,MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.ENHANCE_UP.getUrl()+lastUrl, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    callBack.onSuccess(getFailEntity(obj));
                } catch (Exception e) {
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
    public void toUpMaxiCostumeSkill(String lastUrl,MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.ENHANCE_SKILL_UP.getUrl()+lastUrl, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    callBack.onSuccess(getFailEntity(obj));
                } catch (Exception e) {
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
    public void toExchangeArena(String lastUrl, MyCallBack callBack) {
        Log.d("TAG", "toExchangeArena: "+EnhanceUrls.SHOP_ATHLETICS_INFO.getUrl()+lastUrl);
        NetworkClient.getRequestClient(EnhanceUrls.SHOP_ATHLETICS_INFO.getUrl()+lastUrl, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    callBack.onSuccess(getFailEntity(obj));
                } catch (Exception e) {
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
    public void toExchangeArenaOther(String lastUrl, MyCallBack callBack) {
        Log.d("TAG", "toExchangeArenaOther: "+EnhanceUrls.SHOP_KICK_INFO.getUrl()+lastUrl);
        NetworkClient.getRequestClient(EnhanceUrls.SHOP_KICK_INFO.getUrl()+lastUrl, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    callBack.onSuccess(getFailEntity(obj));
                } catch (Exception e) {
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
    public void toAutoOpenClose(String lastUrl, MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.AUTO_OPEN_CLOSE.getUrl()+lastUrl, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    callBack.onSuccess(getFailEntity(obj));
                } catch (Exception e) {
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
    public void toSel(String lastUrl, MyCallBack callBack) {
        NetworkClient.getRequestClient(EnhanceUrls.AUTO_OPEN_CLOSE.getUrl()+lastUrl, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    callBack.onSuccess(getFailEntity(obj));
                } catch (Exception e) {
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