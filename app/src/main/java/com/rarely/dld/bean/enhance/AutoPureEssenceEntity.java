package com.rarely.dld.bean.enhance;

import com.rarely.dld.bean.base.KeyValueEntity;

import java.util.ArrayList;
import java.util.List;

public class AutoPureEssenceEntity {
//    auto_buy_weapon: "0"
//base_attrs: [{desc: "大型武器伤害 +72"}, {desc: "大型武器减免 +72"}, {desc: "生命值 +135"}, {desc: "大型武器命中 +26.6%"},…]
//bless: "0"
//bless_expire: "祝福活动期间内不清零"
//bless_limit: "1500"
//fighting_capacity: "70"
//level: "3"
//msg: ""
//name: "五阶·炉火纯青"
//pre_attrs: [{desc: "大型武器伤害 +84"}, {desc: "大型武器减免 +84"}, {desc: "生命值 +170"}, {desc: "大型武器命中 +28.3%"},…]
//pre_fight: "75"
//pre_level: "4"
//pre_name: "五阶·炉火纯青"
//result: "0"
//storages: [{storage_id: "1009", storage_name: "专精·控制", storage_level: "6", fighting_capacity: "4.6",…},…]
//success_rate_desc: ""
//update_goods_get: "百米锦标赛"
//update_goods_have: "59"
//update_goods_id: "3655"
//update_goods_name: "大型武器符文石"
//update_goods_needs: "14"
//weapon_type_id: "3"
//weapon_type_name: "大型武器专精"
    private String auto_buy_weapon;
    private List<KeyValueEntity> base_attrs = new ArrayList<>();
    private String bless;
    private String bless_expire;
    private String bless_limit;
    private String fighting_capacity;
    private String level;
    private String msg;
    private String name;
    private List<KeyValueEntity> pre_attrs = new ArrayList<>();
    private String pre_fight;
    private String pre_level;
    private String pre_name;
    private String result;
    private List<AutoPureEssenceStorageEntity> storages = new ArrayList<>();
    private String success_rate_desc;
    private String update_goods_get;
    private String update_goods_have;
    private String update_goods_id;
    private String update_goods_name;
    private String update_goods_needs;
    private String weapon_type_id;
    private String weapon_type_name;

    public String getAuto_buy_weapon() {
        return auto_buy_weapon;
    }

    public void setAuto_buy_weapon(String auto_buy_weapon) {
        this.auto_buy_weapon = auto_buy_weapon;
    }

    public List<KeyValueEntity> getBase_attrs() {
        return base_attrs;
    }

    public void setBase_attrs(List<KeyValueEntity> base_attrs) {
        this.base_attrs = base_attrs;
    }

    public String getBless() {
        return bless;
    }

    public void setBless(String bless) {
        this.bless = bless;
    }

    public String getBless_expire() {
        return bless_expire;
    }

    public void setBless_expire(String bless_expire) {
        this.bless_expire = bless_expire;
    }

    public String getBless_limit() {
        return bless_limit;
    }

    public void setBless_limit(String bless_limit) {
        this.bless_limit = bless_limit;
    }

    public String getFighting_capacity() {
        return fighting_capacity;
    }

    public void setFighting_capacity(String fighting_capacity) {
        this.fighting_capacity = fighting_capacity;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<KeyValueEntity> getPre_attrs() {
        return pre_attrs;
    }

    public void setPre_attrs(List<KeyValueEntity> pre_attrs) {
        this.pre_attrs = pre_attrs;
    }

    public String getPre_fight() {
        return pre_fight;
    }

    public void setPre_fight(String pre_fight) {
        this.pre_fight = pre_fight;
    }

    public String getPre_level() {
        return pre_level;
    }

    public void setPre_level(String pre_level) {
        this.pre_level = pre_level;
    }

    public String getPre_name() {
        return pre_name;
    }

    public void setPre_name(String pre_name) {
        this.pre_name = pre_name;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public List<AutoPureEssenceStorageEntity> getStorages() {
        return storages;
    }

    public void setStorages(List<AutoPureEssenceStorageEntity> storages) {
        this.storages = storages;
    }

    public String getSuccess_rate_desc() {
        return success_rate_desc;
    }

    public void setSuccess_rate_desc(String success_rate_desc) {
        this.success_rate_desc = success_rate_desc;
    }

    public String getUpdate_goods_get() {
        return update_goods_get;
    }

    public void setUpdate_goods_get(String update_goods_get) {
        this.update_goods_get = update_goods_get;
    }

    public String getUpdate_goods_have() {
        return update_goods_have;
    }

    public void setUpdate_goods_have(String update_goods_have) {
        this.update_goods_have = update_goods_have;
    }

    public String getUpdate_goods_id() {
        return update_goods_id;
    }

    public void setUpdate_goods_id(String update_goods_id) {
        this.update_goods_id = update_goods_id;
    }

    public String getUpdate_goods_name() {
        return update_goods_name;
    }

    public void setUpdate_goods_name(String update_goods_name) {
        this.update_goods_name = update_goods_name;
    }

    public String getUpdate_goods_needs() {
        return update_goods_needs;
    }

    public void setUpdate_goods_needs(String update_goods_needs) {
        this.update_goods_needs = update_goods_needs;
    }

    public String getWeapon_type_id() {
        return weapon_type_id;
    }

    public void setWeapon_type_id(String weapon_type_id) {
        this.weapon_type_id = weapon_type_id;
    }

    public String getWeapon_type_name() {
        return weapon_type_name;
    }

    public void setWeapon_type_name(String weapon_type_name) {
        this.weapon_type_name = weapon_type_name;
    }
}
