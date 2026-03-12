package com.rarely.dld.intf.impl;

import android.util.Log;

import com.google.gson.JsonArray;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.bean.BaseInfoEntity;
import com.rarely.dld.bean.BaseStatusEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.base.BadgesEntity;
import com.rarely.dld.bean.base.CombatEntity;
import com.rarely.dld.bean.base.InscAttrEntity;
import com.rarely.dld.bean.base.InscInfoEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.bean.base.MaxiCostumeEntity;
import com.rarely.dld.bean.base.MercenaryEntity;
import com.rarely.dld.bean.base.SkillEntity;
import com.rarely.dld.bean.base.SoulBeadEntity;
import com.rarely.dld.bean.base.StatusEntity;
import com.rarely.dld.bean.base.WeaponEntity;
import com.rarely.dld.bean.base.WeaponStatusEntity;
import com.rarely.dld.bean.enhance.PureEssenceEntity;
import com.rarely.dld.bean.enhance.PureEssenceSkillEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.BaseInfoCallBack;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.BaseInfoSearch;
import com.rarely.dld.util.Utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BaseInfoSearchImpl implements BaseInfoSearch {
    @Override
    public void getBaseInfoForHijacker(String qq) {

    }

    @Override
    public void getBaseInfo(String qq, BaseInfoCallBack callBack) {
        BaseInfoEntity baseInfoEntity = new BaseInfoEntity();
        NetworkClient.getRequestClient(Urls.USER_INFO.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    if (obj.optString("result").equals("0")) {
                        baseInfoEntity.setResult(true);
                        baseInfoEntity.setQq(obj.optString("uin"));
                        JSONObject marry = obj.getJSONObject("marry");
                        if(!marry.optString("parternuin").equals("0")){
                            baseInfoEntity.setMarry(new KeyValueEntity("侠侣："+marry.optString("partername"),marry.optString("parternuin")));
                        }
                        JSONObject shifu = obj.getJSONObject("shifu");
                        if(shifu.has("uin")){
                            baseInfoEntity.setShifu(new KeyValueEntity("师傅："+shifu.optString("name"),shifu.optString("uin")));
                        }
                        JSONArray tudi = obj.getJSONArray("tudi");
                        List<KeyValueEntity> tudiList = new ArrayList<>();
                        for (int i = 0; i < tudi.length(); i++){
                            JSONObject jsonObject = tudi.getJSONObject(i);
                            tudiList.add(new KeyValueEntity("徒弟："+jsonObject.optString("name"),jsonObject.optString("uin")));
                        }
                        baseInfoEntity.setTudi(tudiList);
                        JSONObject brother = obj.getJSONObject("brother");
                        if(brother.has("brotherList")) {
                            JSONArray brotherList = brother.getJSONArray("brotherList");
                            List<KeyValueEntity> brotherLists = new ArrayList<>();
                            for (int i = 0; i < brotherList.length(); i++) {
                                JSONObject jsonObject = brotherList.getJSONObject(i);
                                brotherLists.add(new KeyValueEntity("结拜：" + jsonObject.optString("brothername"), jsonObject.optString("brotheruin")));
                            }
                            baseInfoEntity.setBrother(brotherLists);
                        }
                        JSONObject result = obj.getJSONObject("baseinfo");
                        JSONArray badges = obj.getJSONArray("badges");
                        List<BadgesEntity> badgesEntityList = new ArrayList<>();
                        for (int i = 0; i < badges.length(); i++) {
                            JSONObject jsonObject = badges.getJSONObject(i);
                            BadgesEntity bg = new BadgesEntity();
                            if (jsonObject.optInt("status") == 1) {
                                bg.setName(jsonObject.optString("name"));
                                bg.setLevel(jsonObject.optInt("level"));
                                bg.setAchievement_id(jsonObject.optInt("achievement_id"));
                                bg.setStatus(jsonObject.optInt("status"));
                                bg.setType(jsonObject.optInt("type"));
                                badgesEntityList.add(bg);
                            }
                        }
                        JSONArray status = obj.getJSONArray("status");
                        List<StatusEntity> statusEntities = new ArrayList<>();
                        for (int i = 0; i < status.length(); i++) {
                            JSONObject jsonObject = status.getJSONObject(i);
                            StatusEntity bg = new StatusEntity();
                            bg.setName(jsonObject.optString("name"));
                            bg.setDesc(jsonObject.optString("desc"));
                            bg.setId(jsonObject.optString("id"));
                            bg.setPic(jsonObject.optString("pic"));
                            bg.setTimes(jsonObject.optString("times"));
                            statusEntities.add(bg);
                        }
                        baseInfoEntity.setStatuses(statusEntities);
                        baseInfoEntity.setBadges(badgesEntityList);
                        baseInfoEntity.setCombat(result.optString("combat"));
                        baseInfoEntity.setBasehp(result.optInt("basehp"));
                        baseInfoEntity.setHp(result.optInt("hp"));
                        baseInfoEntity.setMinjie(result.optInt("minjie"));
                        baseInfoEntity.setSpeed(result.optInt("speed"));
                        baseInfoEntity.setStrong(result.optInt("strong"));
                        baseInfoEntity.setLilian(result.optInt("lilian"));
                        baseInfoEntity.setName(result.optString("name"));
                        baseInfoEntity.setSex(result.optInt("sex"));
                        baseInfoEntity.setSect(result.optString("sect"));
                        baseInfoEntity.setAuto(result.optString("auto"));
                        baseInfoEntity.setExp(result.optInt("exp"));
                        baseInfoEntity.setMaxexp(result.optInt("maxexp"));
                        baseInfoEntity.setBasestrong(result.optInt("basestrong"));
                        baseInfoEntity.setBaseminjie(result.optInt("baseminjie"));
                        baseInfoEntity.setBasespeed(result.optInt("basespeed"));
                        baseInfoEntity.setShowtitle(result.optInt("showtitle"));
                        baseInfoEntity.setShowtitlename(result.optString("showtitlename"));
                        baseInfoEntity.setAttrtitle(result.optString("attrtitle"));
                        baseInfoEntity.setAttrtitleDesc(result.optString("attrtitleDesc"));
                        baseInfoEntity.setImageid(result.optString("imageid"));
                        baseInfoEntity.setTitle(result.optString("title"));
                        baseInfoEntity.setDoudou(result.optInt("doudou"));
                        baseInfoEntity.setGooseb(result.optInt("gooseb"));
                        baseInfoEntity.setDoubi(result.optInt("doubi"));
                        baseInfoEntity.setDayconsumedoudou(result.optString("dayconsumedoudou"));
                        baseInfoEntity.setPeroid(result.optString("peroid"));
                        baseInfoEntity.setGround(result.optString("ground"));
                        baseInfoEntity.setWulinlevel(result.optInt("wulinlevel"));
                        baseInfoEntity.setJoinground(result.optString("joinground"));
                        baseInfoEntity.setPercent(result.optString("percent"));
                        baseInfoEntity.setLefttime(result.optInt("lefttime"));
                        baseInfoEntity.setGiftflag(result.optString("giftflag"));
                        baseInfoEntity.setWashuser(result.optString("washuser"));
                        baseInfoEntity.setYueli(result.optInt("yueli"));
                        baseInfoEntity.setGiftbuttonname(result.optString("giftbuttonname"));
                        baseInfoEntity.setFightflag(result.optString("fightflag"));
                        baseInfoEntity.setViewedguide(result.optString("viewedguide"));
                        baseInfoEntity.setDarenflag(result.optString("darenflag"));
                        baseInfoEntity.setQzoneflag(result.optString("qzoneflag"));
                        baseInfoEntity.setPetflag(result.optString("petflag"));
                        baseInfoEntity.setQqvipflag(result.optString("qqvipflag"));
                        baseInfoEntity.setQgameflag(result.optString("qgameflag"));
                        baseInfoEntity.setUpdate(result.optString("update"));
                        baseInfoEntity.setBady_update(result.optString("bady_update"));
                        baseInfoEntity.setRobflag(result.optString("robflag"));
                        baseInfoEntity.setMarsterevent(result.optString("marsterevent"));
                        baseInfoEntity.setExpflag(result.optString("expflag"));
                        baseInfoEntity.setPosnum(result.optString("posnum"));
                        baseInfoEntity.setVitgoods(result.optString("vitgoods"));
                        baseInfoEntity.setFactionlvl(result.optString("factionlvl"));
                        baseInfoEntity.setFactionname(result.optString("factionname"));
                        baseInfoEntity.setFactionid(result.optString("factionid"));
                        baseInfoEntity.setIphone_gift_flag(result.optString("iphone_gift_flag"));
                        baseInfoEntity.setHavehuoli(result.optString("havehuoli"));
                        baseInfoEntity.setFirstback(result.optString("firstback"));
                        baseInfoEntity.setShow_sms_callback_reward(result.optString("show_sms_callback_reward"));
                        baseInfoEntity.setKaipingusertype(result.optString("kaipingusertype"));
                        baseInfoEntity.setInAwardTimeOfGoAway(result.optString("InAwardTimeOfGoAway"));
                        baseInfoEntity.setDevil_inside_flag(result.optString("devil_inside_flag"));
                        baseInfoEntity.setIsboss(result.optString("isboss"));
                        baseInfoEntity.setBirthday_present_popup(result.optString("birthday_present_popup"));
                        baseInfoEntity.setKnightfight(result.optString("knightfight"));
                        baseInfoEntity.setVipinfo(result.optString("vipinfo"));
                        baseInfoEntity.setToolbarinfo(result.optString("toolbarinfo"));
                        baseInfoEntity.setBeginexp(result.optInt("beginexp"));
                        baseInfoEntity.setEnergy(result.optInt("energy"));
                        baseInfoEntity.setSp(result.optInt("sp"));
                        JSONArray inscList = obj.optJSONArray("insc_info");
                        List<InscInfoEntity> listInscInfoEntity = new ArrayList<>();
                        if(inscList!=null && inscList.length()>0) {
                            for (int i = 0; i < inscList.length(); i++) {
                                JSONObject jsonObject = inscList.optJSONObject(i);
                                InscInfoEntity inscEntity = new InscInfoEntity();
                                inscEntity.setSkill_name(jsonObject.optString("skill_name"));
                                inscEntity.setSkill_level(jsonObject.optString("skill_level"));
                                inscEntity.setWeapon_id(jsonObject.optString("weapon_id"));
                                JSONArray attr_list = jsonObject.optJSONArray("attr_list");
                                List<InscAttrEntity> listAttrEntity = new ArrayList<>();
                                for (int j = 0; j < attr_list.length(); j++) {
                                    JSONObject jsonObject1 = attr_list.optJSONObject(j);
                                    InscAttrEntity attrInfoEntity = new InscAttrEntity();
                                    attrInfoEntity.setName(jsonObject1.optString("name"));
                                    attrInfoEntity.setValue(jsonObject1.optString("value"));
                                    attrInfoEntity.setLevel(jsonObject1.optString("level"));
                                    listAttrEntity.add(attrInfoEntity);
                                }
                                inscEntity.setAttr_list(listAttrEntity);
                                listInscInfoEntity.add(inscEntity);
                            }
                        }
                        baseInfoEntity.setInscInfo(listInscInfoEntity);
                        String wu = obj.optString("goods");
                        String skill = obj.optString("skill");
                        String[] goods = wu.split(";");
                        String[] skills = skill.split(";");
                        List<WeaponEntity> listWeaponEntity = new ArrayList<>();
                        List<SkillEntity> listSkillEntity = new ArrayList<>();
                        for (String s : goods) {
                            WeaponEntity weaponEntity = new WeaponEntity();
                            String[] w = s.split(",");
                            weaponEntity.setName(w[0]);
                            weaponEntity.setUpgrades(Integer.valueOf(w[1]));
                            weaponEntity.setStar(Integer.valueOf(w[2]));
                            weaponEntity.setWeapon_id(w[3]);
                            weaponEntity.setDesc(w[4]);
                            weaponEntity.setDamage(weaponEntity.getDesc().split("\n")[0].split("  ")[1].split(":")[1]);
                            if (weaponEntity.getDesc().split("到期时间：").length > 1) {
                                weaponEntity.setExpired(weaponEntity.getDesc().split("到期时间：")[1]);
                            } else {
                                weaponEntity.setExpired("");
                            }
                            for (InscInfoEntity inscInfoEntity : listInscInfoEntity){
                                if (inscInfoEntity.getWeapon_id().equals(weaponEntity.getWeapon_id())){
                                    for (InscAttrEntity attrInfoEntity : inscInfoEntity.getAttr_list()){
                                        if(attrInfoEntity.getName().equals("该武器伤害")){
                                            weaponEntity.setInsc_level(attrInfoEntity.getLevel());
                                            weaponEntity.setInsc_desc(attrInfoEntity.getValue());
                                        }
                                    }
                                }
                            }
                            weaponEntity.setNext(w[5]);
                            weaponEntity.setXian(Integer.parseInt(w[9]));
                            String[] hz = w[7].split("\\|\\|");
                            List<SoulBeadEntity> listSoul = new ArrayList<>();
                            for (String h : hz) {
                                if (null != h && !"".equals(h)) {
                                    String[] r = h.split("\\|");
                                    SoulBeadEntity soulBeadEntity = new SoulBeadEntity();
                                    soulBeadEntity.setName(r[0]);
                                    soulBeadEntity.setLevel(Integer.valueOf(r[1]));
                                    listSoul.add(soulBeadEntity);
                                }
                            }
                            weaponEntity.setListSoulBead(listSoul);
                            listWeaponEntity.add(weaponEntity);
                        }
                        baseInfoEntity.setWeapon(Utils.weaponListSort(listWeaponEntity));
                        for (String s : skills) {
                            String[] w = s.split(",");
                            // 是否拥有
                            if ("1".equals(w[4])) {
                                SkillEntity skillEntity1 = new SkillEntity();
                                skillEntity1.setName(w[0]);
                                skillEntity1.setDesc(w[2]);
                                skillEntity1.setUpgrades(Integer.valueOf(w[5]));
                                skillEntity1.setExpired(w[3]);
                                skillEntity1.setStar(Integer.valueOf(w[6]));
                                skillEntity1.setXian(Integer.parseInt(w[w.length - 1]));
                                listSkillEntity.add(skillEntity1);
                            }
                        }
                        baseInfoEntity.setSkill(listSkillEntity.stream()
                                .sorted((s1, s2) -> Integer.compare(s2.getStar(), s1.getStar()))
                                .collect(Collectors.toList()));
                        callBack.onSuccess(baseInfoEntity);
                    } else {
                        baseInfoEntity.setResult(false);
                        baseInfoEntity.setMsg(obj.optString("msg"));
                        callBack.onSuccess(baseInfoEntity);
                    }
                }catch (Exception e){
                    e.printStackTrace();
//                    callBack.onFailure(getFailEntity(obj));
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                try {
                    baseInfoEntity.setResult(false);
                    baseInfoEntity.setMsg(obj.optString("msg"));
                    callBack.onFailure(baseInfoEntity);
                    Log.d("onFailure", String.valueOf(obj));
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
    }

    @Override
    public void getLandGrabList(Integer type,MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.NO_LIMIT_URL.getUrl()+type, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    if (obj.optInt("result") == 0) {
                        List<BaseInfoEntity> list = new ArrayList<>();
                        JSONArray jsonArray = obj.getJSONArray("manors");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject result = jsonArray.getJSONObject(i);
                            BaseInfoEntity baseInfoEntity = new BaseInfoEntity();
                            // 守地盘的人
                            baseInfoEntity.setName(result.optString("ownername"));
                            // 守地盘等级
                            baseInfoEntity.setLevel(result.optInt("ownerlevel"));
                            // 地盘等级
                            baseInfoEntity.setStrong(result.optInt("level"));
                            // 防守了几次
                            baseInfoEntity.setMinjie(result.optInt("invadetimes"));
                            // id
                            baseInfoEntity.setAttrtitleDesc(result.optString("id"));
                            // 地盘名称
                            baseInfoEntity.setAttrtitle(result.optString("name"));
                            // 抢地盘获取经验
                            baseInfoEntity.setSpeed(result.optInt("expgain"));
                            list.add(baseInfoEntity);
                        }
                        resultEntity.setData(list);
                        callBack.onSuccess(resultEntity);
                    } else {
                        callBack.onFailure(getFailEntity(obj));
                    }
                }catch (Exception e){

                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }
    @Override
    public void getLandGrabHistory(MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.LAND_GRAB_HISTORY.getUrl(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    if (obj.optInt("result") == 0) {
                        List<KeyValueEntity> list = new ArrayList<>();
                        JSONArray jsonArray = obj.getJSONArray("info");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject result = jsonArray.getJSONObject(i);
                            KeyValueEntity keyValueEntity = new KeyValueEntity();
                            try {
                                String[] times = result.optString("time").split("/");
                                if(times.length == 5){
//                                    年月日时分
                                    keyValueEntity.setKey(times[0] +"年"+ times[1] + "月" + times[2] + "日 " + times[3] + ":" + times[4]);
                                }else if (times.length == 4) {
                                    keyValueEntity.setKey(times[0] + "月" + times[1] + "日 " + times[2] + ":" + times[3]);
                                }else if (times.length==2){
                                    keyValueEntity.setKey("今天"+times[0] + ":" + times[1]);
                                }else{
                                    keyValueEntity.setKey(result.optString("time"));
                                }
                            }catch(Exception e){
                                keyValueEntity.setKey(result.optString("time"));
                            }
                            keyValueEntity.setValue(result.optString("desc"));
                            list.add(keyValueEntity);
                        }
                        resultEntity.setData(list);
                        callBack.onSuccess(resultEntity);
                    } else {
                        callBack.onFailure(getFailEntity(obj));
                    }
                }catch (Exception e){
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
    public void getLandGrab(String id,MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.LAND_GRAB_URL.getUrl()+id, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    resultEntity.setResult(obj.optInt("result"));
                    if(obj.has("drop")) {
                        resultEntity.setMsg(obj.optString("drop"));
                    }else{
                        resultEntity.setMsg(obj.optString("msg"));
                    }
                    callBack.onSuccess(resultEntity);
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

    @Override
    public void getNineBoxList(MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.NINE_BOX_GRID.getUrl(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                ResultEntity resultEntity = new ResultEntity();
                try {
                    Log.d("TAG", "onSuccess: "+String.valueOf(obj));
                    resultEntity.setResult(obj.optInt("result",-1));
                    resultEntity.setMsg(obj.optString("act_time","活动已结束"));
                    List<BackpackEntity> list = new ArrayList<>();
                    JSONArray jsonArray1 = obj.getJSONArray("box_rewards");
                    for (int i = 0; i < jsonArray1.length(); i++){
                        BackpackEntity backpackEntity = new BackpackEntity();
                        JSONObject result = jsonArray1.getJSONObject(i);
                        backpackEntity.setId(result.optString("goods_id",""));
                        backpackEntity.setDesc(result.optString("goods_num",""));
                        backpackEntity.setName(result.optString("goods_name",""));
                        backpackEntity.setType(result.optString("type",""));
                        backpackEntity.setNum(result.optString("times",""));
                        backpackEntity.setPrice("99");
                        list.add(backpackEntity);
                    }
                    JSONArray jsonArray = obj.getJSONArray("opened_boxes");
                    for (int i = 0; i < jsonArray.length(); i++){
//                        boolean has = false;
                        JSONObject result = jsonArray.getJSONObject(i);
                        for (int j = 0; j < list.size(); j++){
                            if(result.optString("type").equals("1")){
                                if(result.optString("goods_id").equals(list.get(j).getId())&& list.get(j).getPrice().equals("99")){
                                    list.get(j).setPrice(String.valueOf(i+1));
                                    break;
                                }
                            }else{
                                if(result.optString("times").equals(list.get(j).getNum()) && list.get(j).getPrice().equals("99")){
                                    list.get(j).setPrice(String.valueOf(i+1));
//                                    has = true;
                                    break;
                                }
                            }
                        }
                    }
                    list = list.stream()
                            .sorted((s1, s2) -> Integer.compare(Integer.valueOf(s1.getPrice()), Integer.valueOf(s2.getPrice())))
                            .collect(Collectors.toList());
                    resultEntity.setData(list);
                    callBack.onSuccess(resultEntity);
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

    @Override
    public void getLandGrabPrize(MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.LAND_GRAB_PRIZE.getUrl(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    resultEntity.setResult(obj.optInt("result"));
                    if(obj.has("name")){
                        resultEntity.setMsg(obj.optString("name"));
                    }else{
                        resultEntity.setMsg(obj.optString("msg"));
                    }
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
    @Override
    public void getMaxiCostume(String qq,MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.MAXI_COSTUME.getUrl()+qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    resultEntity.setResult(obj.optInt("result"));
                    if(resultEntity.getResult()==0) {
                        JSONArray jsonArray = obj.getJSONArray("magic_outfits");
                        List<MaxiCostumeEntity> list = new ArrayList<>();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            MaxiCostumeEntity maxCostumeEntity = new MaxiCostumeEntity();
                            maxCostumeEntity.setBase_attrs(jsonObject.optString("base_attrs"));
                            maxCostumeEntity.setBless(jsonObject.optString("bless"));
                            maxCostumeEntity.setBless_expire(jsonObject.optString("bless_expire"));
                            maxCostumeEntity.setBless_forever(jsonObject.optString("bless_forever"));
                            maxCostumeEntity.setBless_gain_if_lose(jsonObject.optString("bless_gain_if_lose"));
                            maxCostumeEntity.setBless_limit(jsonObject.optString("bless_limit"));
                            maxCostumeEntity.setLevel(jsonObject.optInt("level"));
                            maxCostumeEntity.setMagic_outfit_id(jsonObject.optString("magic_outfit_id"));
                            maxCostumeEntity.setMagic_outfit_name(jsonObject.optString("magic_outfit_name"));
                            maxCostumeEntity.setName(jsonObject.optString("name"));
                            maxCostumeEntity.setNew_bless(jsonObject.optString("new_bless"));
                            maxCostumeEntity.setOld_bless(jsonObject.optString("old_bless"));
                            maxCostumeEntity.setUpdate_consume(jsonObject.optString("update_consume"));
                            maxCostumeEntity.setUpdate_good_have(jsonObject.optString("update_good_have"));
                            maxCostumeEntity.setUpdate_good_id(jsonObject.optString("update_good_id"));
                            maxCostumeEntity.setUpdate_good_name(jsonObject.optString("update_good_name"));
                            maxCostumeEntity.setUpdate_success_rate(jsonObject.optString("update_success_rate"));
                            maxCostumeEntity.setBonus_fighting_capacity(jsonObject.optString("bonus_fighting_capacity"));
                            maxCostumeEntity.setBonus_good_have(jsonObject.optString("bonus_good_have"));
                            maxCostumeEntity.setBonus_good_id(jsonObject.optString("bonus_good_id"));
                            maxCostumeEntity.setBonus_good_limit(jsonObject.optString("bonus_good_limit"));
                            maxCostumeEntity.setBonus_good_name(jsonObject.optString("bonus_good_name"));
                            maxCostumeEntity.setBonus_good_used(jsonObject.optString("bonus_good_used"));
                            maxCostumeEntity.setFighting_capacity(jsonObject.optString("fighting_capacity"));
                            maxCostumeEntity.setHp(jsonObject.optInt("hp"));
                            JSONArray skills = jsonObject.getJSONArray("skills");
                            List<SkillEntity> skillEntities = new ArrayList<>();
                            for (int j = 0; j < skills.length(); j++) {
                                JSONObject skill = skills.getJSONObject(j);
                                SkillEntity skillEntity = new SkillEntity();
                                skillEntity.setName(skill.optString("skill_name"));
                                skillEntity.setStar(skill.optInt("skill_level"));
                                skillEntity.setXian(skill.optInt("suit_level"));
                                skillEntities.add(skillEntity);
                            }
                            maxCostumeEntity.setSkills(skillEntities);
                            list.add(maxCostumeEntity);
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
    public void getPureEssence(String qq,MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.PURE_ESSENCE.getUrl()+qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try{
                    ResultEntity resultEntity = new ResultEntity();
                    resultEntity.setResult(obj.optInt("result"));
                    if(resultEntity.getResult()==0) {
                        JSONArray jsonArray = obj.getJSONArray("dst_weapons0");
                        if (jsonArray.length()==0){
                            jsonArray = obj.getJSONArray("src_weapons0");
                        }
                        List<PureEssenceEntity> list = new ArrayList<>();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            PureEssenceEntity pureEssenceEntity = new PureEssenceEntity();
                            pureEssenceEntity.setFighting_capacity(jsonObject.optString("fighting_capacity"));
                            pureEssenceEntity.setLevel(jsonObject.optString("level"));
                            pureEssenceEntity.setName(jsonObject.optString("name"));
                            pureEssenceEntity.setStage(jsonObject.optString("stage"));
                            pureEssenceEntity.setType(jsonObject.optString("type_id"));
                            pureEssenceEntity.setType_name(jsonObject.optString("type_name"));
                            JSONArray skills = jsonObject.getJSONArray("storages");
                            List<PureEssenceSkillEntity> skillEntities = new ArrayList<>();
                            for (int j = 0; j < skills.length(); j++) {
                                JSONObject skill = skills.getJSONObject(j);
                                PureEssenceSkillEntity skillEntity = new PureEssenceSkillEntity();
                                skillEntity.setActive_info(skill.optString("active_info"));
                                skillEntity.setFighting_capacity(skill.optString("fighting_capacity"));
                                skillEntity.setStorage_id(skill.optString("storage_id"));
                                skillEntity.setStorage_level(skill.optString("storage_level"));
                                skillEntity.setStorage_name(skill.optString("storage_name"));
                                skillEntity.setWeapon_id(skill.optString("weapon_id"));
                                skillEntity.setWeapon_name(skill.optString("weapon_name"));
                                JSONArray attr = skill.getJSONArray("base_attrs");
                                List<String> attrEntity = new ArrayList<>();
                                for (int k = 0; k < attr.length(); k++) {
                                    JSONObject attrs = attr.getJSONObject(k);
                                    attrEntity.add(attrs.optString("desc"));
                                }
                                skillEntity.setBase_attrs(attrEntity);
                                skillEntities.add(skillEntity);
                            }
                            pureEssenceEntity.setStorages(skillEntities);
                            list.add(pureEssenceEntity);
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
    public void addUser(String qq, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.ADD_USER_URL.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity(0,true,obj.optString("msg"));
                    callBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    callBack.onSuccess(getFailEntity(obj));
                }
            }
            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }

    @Override
    public void deleteUser(String qq, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.DELETE_USER_URL.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity(0,true,obj.optString("msg"));
                    callBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    callBack.onSuccess(getFailEntity(obj));
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }

    @Override
    public void getBaseStatus(String qq, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.STATS_URL.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    BaseStatusEntity baseStatusEntity = new BaseStatusEntity();
                    if ("0".equals(obj.optString("result"))) {
                        baseStatusEntity.setNickname(obj.optString("nickname",""));
                        baseStatusEntity.setLevel(obj.optInt("level",0));
                        baseStatusEntity.setCombat(obj.optString("combat","0"));
                        baseStatusEntity.setArena_rank(obj.optString("arena_rank",""));
                        baseStatusEntity.setHp_add(obj.optString("hp_add",""));

                        baseStatusEntity.setBaseattr(setJsonPublic( obj.getJSONArray("baseattr")));
                        baseStatusEntity.setKuozhanattr(setJsonPublic( obj.getJSONArray("kuozhanattr")));
                        baseStatusEntity.setMenpai(setJsonPublic(obj.getJSONArray("menpai")));

                        WeaponStatusEntity weaponStatusEntity = new WeaponStatusEntity();
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "weaponatk");
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "weapon_dfs");
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "suatk");
                        populateWeaponStatusEntity(weaponStatusEntity, obj, "sudef");

                        baseStatusEntity.setWeaponStatus(weaponStatusEntity);
                        resultEntity.setData(baseStatusEntity);
                    }else{
                        resultEntity = getFailEntity(obj);
                    }
                    callBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    callBack.onSuccess(getFailEntity(obj));
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });
    }

    @Override
    public void getMercenary(String qq, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.MERCENARY_URL.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    List<MercenaryEntity> list = new ArrayList<>();
                    if ("0".equals(obj.optString("result"))) {
                        JSONArray jsonArray = obj.getJSONArray("array");
                        addMercenary(list,jsonArray);
                        JSONArray jsonArray1 = obj.getJSONArray("debris_arr");
                        addMercenary(list,jsonArray1);
                    }else{
                        resultEntity = getFailEntity(obj);
                    }
                    resultEntity.setData(list);
                    callBack.onSuccess(resultEntity);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });

    }
    @Override
    public void getWeaponFuShi(String type, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.WEAPONGOD_URL.getUrl() + type, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    List<KeyValueEntity> list = new ArrayList<>();
                    if ("0".equals(obj.optString("result"))) {
                        JSONArray jsonArray = obj.getJSONArray("weapon_array");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            KeyValueEntity keyValueEntity = new KeyValueEntity();
                            keyValueEntity.setKey(jsonObject.optString("name",""));
                            List<KeyValueEntity> fsList = new ArrayList<>();
                            JSONArray hole_array = jsonObject.getJSONArray("hole_array");
                            for (int j = 0; j < hole_array.length(); j++) {
                                JSONObject jsonObject1 = hole_array.getJSONObject(j);
                                KeyValueEntity keyValueEntity1 = new KeyValueEntity();
                                keyValueEntity1.setKey(jsonObject1.getJSONObject("stone_str").optString("stone_name",""));
                                keyValueEntity1.setValue(jsonObject1.optString("level",""));
                                fsList.add(keyValueEntity1);
                            }
                            keyValueEntity.setKeyValueEntity(fsList);
                            list.add(keyValueEntity);
                        }
                    }else{
                        resultEntity = getFailEntity(obj);
                    }
                    resultEntity.setData(list);
                    callBack.onSuccess(resultEntity);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                callBack.onFailure(getFailEntity(obj));
            }
        });

    }
    private void addMercenary( List<MercenaryEntity> list,JSONArray jsonArray){
        try {
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                MercenaryEntity mapEntity = new MercenaryEntity();
                mapEntity.setId(jsonObject.optString("id",""));
                mapEntity.setName(jsonObject.optString("name",""));
                mapEntity.setLvl(jsonObject.optString("lvl",""));
                mapEntity.setPower(jsonObject.optString("power",""));
                mapEntity.setQuality(jsonObject.optString("quality",""));
                mapEntity.setSavvy(jsonObject.optString("savvy",""));
                mapEntity.setExp(jsonObject.optString("exp",""));
                mapEntity.setRexp(jsonObject.optString("rexp",""));
                mapEntity.setStatus(jsonObject.optString("status",""));
                mapEntity.setAdvanced(jsonObject.optString("advanced",""));
                mapEntity.setTrigger(jsonObject.optString("trigger",""));
                mapEntity.setGet_time(jsonObject.optString("get_time",""));
                mapEntity.setExpire_time(jsonObject.optString("expire_time",""));
                mapEntity.setSuprob(jsonObject.optString("suprob",""));
                mapEntity.setDebris(jsonObject.optString("debris",""));
                mapEntity.setDebris_need(jsonObject.optString("debris_need",""));
                JSONArray jsonArray1 = jsonObject.getJSONArray("talent");
                mapEntity.setTalent_max(0);
                for (int j = 0; j < jsonArray1.length(); j++) {
                    JSONObject jsonObject1 = jsonArray1.getJSONObject(j);
                    if (jsonObject1.optInt("tlevel", 0) > 0) {
                        mapEntity.setTalent_max(mapEntity.getTalent_max() + 1);
                    }
                }
                list.add(mapEntity);

            }
        }catch (JSONException e){
            e.printStackTrace();
        }
    }

    @Override
    public void getBaseCombat(String qq, MyCallBack callBack) {
        NetworkClient.getRequestClient(Urls.COMBAT_URL.getUrl() + qq, new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    ResultEntity resultEntity = new ResultEntity();
                    CombatEntity combatEntity = new CombatEntity();
                    if ("0".equals(obj.optString("result"))) {
                        combatEntity.setRankname(obj.optString("rankname"));
                        combatEntity.setTotal(obj.optString("total"));
                        combatEntity.setPer(obj.optString("per"));
                        combatEntity.setSkill(obj.optString("skill"));
                        combatEntity.setWeapon(obj.optString("weapon"));
                        combatEntity.setLevel(obj.optString("level"));
                        combatEntity.setDis(obj.optString("dis"));
                        combatEntity.setMercenary(obj.optString("mercenary"));
                        combatEntity.setFormation(obj.optString("formation"));
                        combatEntity.setMerid(obj.optString("merid"));
                        combatEntity.setFive(obj.optString("five"));
                        combatEntity.setInlaied(obj.optString("inlaied"));
                        combatEntity.setOutfit_fc_bonus(obj.optString("outfit_fc_bonus"));
                        combatEntity.setFactionTrainSkill(obj.optString("factionTrainSkill"));
                        combatEntity.setWeapon_spe_bonus(obj.optString("weapon_spe_bonus"));
                        combatEntity.setWeapon_seal_bonus(obj.optString("weapon_seal_bonus"));
                        combatEntity.setBadges_bonus(obj.optString("badges_bonus"));
                        combatEntity.setBlack_smith_bonus(obj.optString("black_smith_bonus"));
                        combatEntity.setAstrolabe_bonus(obj.optString("astrolabe_bonus"));
                        combatEntity.setInscription_bonus(obj.optString("inscription_bonus"));
                        combatEntity.setWeapon_awaken_bonus(obj.optString("weapon_awaken_bonus"));
                        combatEntity.setSect_bonus(obj.optString("sect_bonus"));
                        combatEntity.setSkill_enhance_bonus(obj.optString("skill_enhance_bonus"));
                        combatEntity.setDoppelganger_bonus(obj.optString("doppelganger_bonus"));
                        combatEntity.setAncient_god_bonus(obj.optString("ancient_god_bonus"));
                        combatEntity.setMercenary_talent(obj.optString("mercenary_talent"));
                        combatEntity.setVip(obj.optString("vip"));
                        combatEntity.setWeapon_god_bonus(obj.optString("weapon_god_bonus"));
                        combatEntity.setScene_skill_bonus(obj.optString("scene_skill_bonus"));
                        combatEntity.setGodly_general_bonus(obj.optString("godly_general_bonus"));
                        combatEntity.setLuandou_bonus(obj.optString("luandou_bonus"));
                        combatEntity.setTitle_bonus(obj.optString("title_bonus"));
                        combatEntity.setWarriorinn_bonus(obj.optString("warriorinn_bonus"));
                        combatEntity.setFacsig_bonus(obj.optString("facsig_bonus"));
                        combatEntity.setImmortals_bonus(obj.optString("immortals_bonus"));
                        combatEntity.setAscend_heaven_bonus(obj.optString("ascend_heaven_bonus"));
                        combatEntity.setAbyss_tide_bonus(obj.optString("abyss_tide_bonus"));
                        combatEntity.setEnchant_bonus(obj.optString("enchant_bonus"));
                        combatEntity.setProfile_bonus(obj.optString("profile_bonus"));
                        combatEntity.setKnight_island_bonus(obj.optString("knight_island_bonus"));
                        combatEntity.setSpace_relic_bonus(obj.optString("space_relic_bonus"));
                        combatEntity.setWorld_tree_bonus(obj.optString("world_tree_bonus"));
                        combatEntity.setDragon_phoenix_bonus(obj.optString("dragon_phoenix_bonus"));

                        resultEntity.setData(combatEntity);
                    }else{
                        resultEntity = getFailEntity(obj);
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

//    private List<KeyValueEntity> setJsonPublicBase(JSONArray jsonArray) throws JSONException {
//        List<KeyValueEntity> list = new ArrayList<>();
//        for (int i = 0; i < jsonArray.length(); i++) {
//            JSONObject jsonObject = jsonArray.getJSONObject(i);
//            list.add(new KeyValueEntity(jsonObject.optString("name"), jsonObject.optString("value")));
//        }
//        return list;
//    }

    private void populateWeaponStatusEntity(WeaponStatusEntity weaponStatusEntity, JSONObject obj, String jsonArrayName) throws JSONException {
        JSONArray jsonArray = obj.getJSONArray(jsonArrayName);
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            processWeaponStatus(weaponStatusEntity, jsonObject);
        }
    }

    private void processWeaponStatus(WeaponStatusEntity weaponStatusEntity, JSONObject jsonObject) throws JSONException {
        if (jsonObject.has("weapon_hit")) {
            weaponStatusEntity.setWeapon_hit(setJsonPublic(jsonObject.getJSONArray("weapon_hit")));
        } else if (jsonObject.has("weapon_crit")) {
            weaponStatusEntity.setWeapon_crit(setJsonPublic(jsonObject.getJSONArray("weapon_crit")));
        } else if (jsonObject.has("crit_damage")) {
            weaponStatusEntity.setCrit_damage(setJsonPublic( jsonObject.getJSONArray("crit_damage")));
        } else if (jsonObject.has("weapon_damage")) {
            weaponStatusEntity.setWeapon_damage(setJsonPublic(jsonObject.getJSONArray("weapon_damage")));
        } else if (jsonObject.has("weapon_penetrate")) {
            weaponStatusEntity.setWeapon_penetrate(setJsonPublic(jsonObject.getJSONArray("weapon_penetrate")));
        } else if (jsonObject.has("dec_weapon_toughness")) {
            weaponStatusEntity.setDec_weapon_toughness(setJsonPublic(jsonObject.getJSONArray("dec_weapon_toughness")));
        } else if (jsonObject.has("weapon_miss")) {
            weaponStatusEntity.setWeapon_miss(setJsonPublic(jsonObject.getJSONArray("weapon_miss")));
        } else if (jsonObject.has("dec_weapon_crit")) {
            weaponStatusEntity.setDec_weapon_crit(setJsonPublic(jsonObject.getJSONArray("dec_weapon_crit")));
        } else if (jsonObject.has("dec_crit_damage")) {
            weaponStatusEntity.setDec_crit_damage(setJsonPublic(jsonObject.getJSONArray("dec_crit_damage")));
        } else if (jsonObject.has("dec_weapon_damage")) {
            weaponStatusEntity.setDec_weapon_damage(setJsonPublic(jsonObject.getJSONArray("dec_weapon_damage")));
        } else if (jsonObject.has("dec_weapon_penetrate")) {
            weaponStatusEntity.setDec_weapon_penetrate(setJsonPublic(jsonObject.getJSONArray("dec_weapon_penetrate")));
        } else if (jsonObject.has("weapon_toughness")) {
            weaponStatusEntity.setWeapon_toughness(setJsonPublic(jsonObject.getJSONArray("weapon_toughness")));
        } else if (jsonObject.has("suhit")) {
            weaponStatusEntity.setSuhit(setJsonPublic(jsonObject.getJSONArray("suhit")));
        } else if (jsonObject.has("sucritrate")) {
            weaponStatusEntity.setSucritrate(setJsonPublic(jsonObject.getJSONArray("sucritrate")));
        } else if (jsonObject.has("sucrit")) {
            weaponStatusEntity.setSucrit(setJsonPublic(jsonObject.getJSONArray("sucrit")));
        } else if (jsonObject.has("sudamage")) {
            weaponStatusEntity.setSudamage(setJsonPublic(jsonObject.getJSONArray("sudamage")));
        } else if (jsonObject.has("supenettration")) {
            weaponStatusEntity.setSupenettration(setJsonPublic(jsonObject.getJSONArray("supenettration")));
        } else if (jsonObject.has("dec_sutoughness")) {
            weaponStatusEntity.setDec_sutoughness(setJsonPublic(jsonObject.getJSONArray("dec_sutoughness")));
        } else if (jsonObject.has("sumiss")) {
            weaponStatusEntity.setSumiss(setJsonPublic(jsonObject.getJSONArray("sumiss")));
        } else if (jsonObject.has("dsucritrate")) {
            weaponStatusEntity.setDsucritrate(setJsonPublic(jsonObject.getJSONArray("dsucritrate")));
        } else if (jsonObject.has("dsucrit")) {
            weaponStatusEntity.setDsucrit(setJsonPublic(jsonObject.getJSONArray("dsucrit")));
        } else if (jsonObject.has("dsudamage")) {
            weaponStatusEntity.setDsudamage(setJsonPublic(jsonObject.getJSONArray("dsudamage")));
        } else if (jsonObject.has("dec_supenettration")) {
            weaponStatusEntity.setDec_supenettration(setJsonPublic(jsonObject.getJSONArray("dec_supenettration")));
        } else if (jsonObject.has("sutoughness")) {
            weaponStatusEntity.setSutoughness(setJsonPublic(jsonObject.getJSONArray("sutoughness")));
        }
    }

    private List<KeyValueEntity> setJsonPublic(JSONArray jsonArray) throws JSONException {
        List<KeyValueEntity> list = new ArrayList<>();
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            if("".equals(jsonObject.optString("value"))) {
                list.add(new KeyValueEntity(jsonObject.optString("name"), jsonObject.optString("fs")+"/"+jsonObject.optString("dy")));
            }else{
                list.add(new KeyValueEntity(jsonObject.optString("name"), jsonObject.optString("value")));
            }
        }
        return list;
    }

    private ResultEntity getFailEntity(JSONObject obj) {
        ResultEntity resultEntity = new ResultEntity();
        resultEntity.setSuccess(false);
        try {
            resultEntity.setResult(obj.optInt("result"));
            resultEntity.setMsg(obj.optString("msg"));
        }catch(Exception e){
            resultEntity.setResult(-1);
            resultEntity.setMsg(e.getMessage());
        }
        return resultEntity;

    }
}