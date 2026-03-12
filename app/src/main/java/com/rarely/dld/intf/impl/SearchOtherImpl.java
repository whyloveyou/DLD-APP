package com.rarely.dld.intf.impl;

import com.rarely.dld.bean.*;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.bean.base.WeaponStatusEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.SearchOtherIt;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class SearchOtherImpl implements SearchOtherIt {
    @Override
    public void getBaseStatus(String qq, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.STATS_URL.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    BaseStatusEntity baseStatusEntity = new BaseStatusEntity();
                    if ("0".equals(obj.optString("result"))) {
                        baseStatusEntity.setNickname(obj.getString("nickname"));
                        baseStatusEntity.setLevel(obj.getInt("level"));
                        baseStatusEntity.setCombat(obj.getString("combat"));
                        baseStatusEntity.setArena_rank(obj.getString("arena_rank"));

                        populateListFromJsonArray(baseStatusEntity.getBaseattr(), obj.getJSONArray("baseattr"));
                        populateListFromJsonArray(baseStatusEntity.getMenpai(), obj.getJSONArray("menpai"));

                        WeaponStatusEntity weaponStatusEntity = new WeaponStatusEntity();
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "weaponatk");
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "weapon_dfs");
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "suatk");
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "sudef");

                        baseStatusEntity.setWeaponStatus(weaponStatusEntity);
                        resultEntity.setData(baseStatusEntity);
                    }
                    callBack.onSuccess(resultEntity);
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

    private void populateListFromJsonArray(List<KeyValueEntity> list, JSONArray jsonArray) throws JSONException {
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            list.add(new KeyValueEntity(jsonObject.getString("name"), jsonObject.getString("value")));
        }
    }

    private void populateWeaponStatusEntity(WeaponStatusEntity weaponStatusEntity, JSONObject obj, String jsonArrayName) throws JSONException {
        JSONArray jsonArray = obj.getJSONArray(jsonArrayName);
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            processWeaponStatus(weaponStatusEntity, jsonObject, obj);
        }
    }

    private void processWeaponStatus(WeaponStatusEntity weaponStatusEntity, JSONObject jsonObject, JSONObject obj) throws JSONException {
        if (obj.has("weapon_hit")) {
            setJsonPublic(weaponStatusEntity.getWeapon_hit(), jsonObject.getJSONArray("weapon_hit"));
        } else if (obj.has("weapon_crit")) {
            setJsonPublic(weaponStatusEntity.getWeapon_crit(), jsonObject.getJSONArray("weapon_crit"));
        } else if (obj.has("crit_damage")) {
            setJsonPublic(weaponStatusEntity.getCrit_damage(), jsonObject.getJSONArray("crit_damage"));
        } else if (obj.has("weapon_damage")) {
            setJsonPublic(weaponStatusEntity.getWeapon_damage(), jsonObject.getJSONArray("weapon_damage"));
        } else if (obj.has("weapon_penetrate")) {
            setJsonPublic(weaponStatusEntity.getWeapon_penetrate(), jsonObject.getJSONArray("weapon_penetrate"));
        } else if (obj.has("dec_weapon_toughness")) {
            setJsonPublic(weaponStatusEntity.getDec_weapon_toughness(), jsonObject.getJSONArray("dec_weapon_toughness"));
        } else if (obj.has("weapon_miss")) {
            setJsonPublic(weaponStatusEntity.getWeapon_miss(), jsonObject.getJSONArray("weapon_miss"));
        } else if (obj.has("dec_weapon_crit")) {
            setJsonPublic(weaponStatusEntity.getDec_weapon_crit(), jsonObject.getJSONArray("dec_weapon_crit"));
        } else if (obj.has("dec_crit_damage")) {
            setJsonPublic(weaponStatusEntity.getDec_crit_damage(), jsonObject.getJSONArray("dec_crit_damage"));
        } else if (obj.has("dec_weapon_damage")) {
            setJsonPublic(weaponStatusEntity.getDec_weapon_damage(), jsonObject.getJSONArray("dec_weapon_damage"));
        } else if (obj.has("dec_weapon_penetrate")) {
            setJsonPublic(weaponStatusEntity.getDec_weapon_penetrate(), jsonObject.getJSONArray("dec_weapon_penetrate"));
        } else if (obj.has("weapon_toughness")) {
            setJsonPublic(weaponStatusEntity.getWeapon_toughness(), jsonObject.getJSONArray("weapon_toughness"));
        } else if (obj.has("suhit")) {
            setJsonPublic(weaponStatusEntity.getSuhit(), jsonObject.getJSONArray("suhit"));
        } else if (obj.has("sucritrate")) {
            setJsonPublic(weaponStatusEntity.getSucritrate(), jsonObject.getJSONArray("sucritrate"));
        } else if (obj.has("sucrit")) {
            setJsonPublic(weaponStatusEntity.getSucrit(), jsonObject.getJSONArray("sucrit"));
        } else if (obj.has("sudamage")) {
            setJsonPublic(weaponStatusEntity.getSudamage(), jsonObject.getJSONArray("sudamage"));
        } else if (obj.has("supenettration")) {
            setJsonPublic(weaponStatusEntity.getSupenettration(), jsonObject.getJSONArray("supenettration"));
        } else if (obj.has("dec_sutoughness")) {
            setJsonPublic(weaponStatusEntity.getDec_sutoughness(), jsonObject.getJSONArray("dec_sutoughness"));
        } else if (obj.has("sumiss")) {
            setJsonPublic(weaponStatusEntity.getSumiss(), jsonObject.getJSONArray("sumiss"));
        } else if (obj.has("dsucritrate")) {
            setJsonPublic(weaponStatusEntity.getDsucritrate(), jsonObject.getJSONArray("dsucritrate"));
        } else if (obj.has("dsucrit")) {
            setJsonPublic(weaponStatusEntity.getDsucrit(), jsonObject.getJSONArray("dsucrit"));
        } else if (obj.has("dsudamage")) {
            setJsonPublic(weaponStatusEntity.getDsudamage(), jsonObject.getJSONArray("dsudamage"));
        } else if (obj.has("dec_supenettration")) {
            setJsonPublic(weaponStatusEntity.getDec_supenettration(), jsonObject.getJSONArray("dec_supenettration"));
        } else if (obj.has("sutoughness")) {
            setJsonPublic(weaponStatusEntity.getSutoughness(), jsonObject.getJSONArray("sutoughness"));
        }
    }

    private void setJsonPublic(List<KeyValueEntity> weapon, JSONArray temp) throws JSONException {
        for (int j = 0; j < temp.length(); j++) {
            JSONObject jsonObject1 = temp.getJSONObject(j);
            weapon.add(new KeyValueEntity(jsonObject1.getString("name"), jsonObject1.getString("value")));
        }
    }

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
}
