package com.rarely.dld.bean.base;

import java.util.ArrayList;
import java.util.List;

public class WeaponEntity {
    private String name;
    // 星
    private Integer star;
    // 仙
    private Integer xian;
    // 过期时间
    private String expired;
    // 伤害
    private String damage;
    // 描述
    private String desc;
    private String weapon_id;
    // 图片等级
    private Integer imgLevel;
    private String imgPath;
    private String insc_level;
    private String insc_desc;
    // 下一等级描述
    private String next;

    // 魂珠
    private List<SoulBeadEntity> listSoulBeadEntity = new ArrayList<>();
    private List<KeyValueEntity> keyValueEntities = new ArrayList<>();

    public List<KeyValueEntity> getKeyValueEntities() {
        return keyValueEntities;
    }

    public void setKeyValueEntities(List<KeyValueEntity> keyValueEntities) {
        this.keyValueEntities = keyValueEntities;
    }

    public String getInsc_level() {
        return insc_level;
    }

    public void setInsc_level(String insc_level) {
        this.insc_level = insc_level;
    }

    public String getInsc_desc() {
        return insc_desc;
    }

    public void setInsc_desc(String insc_desc) {
        this.insc_desc = insc_desc;
    }

    // 升级0不可升级，1可升级
    private Integer upgrades;

    public String getWeapon_id() {
        return weapon_id;
    }

    public void setWeapon_id(String weapon_id) {
        this.weapon_id = weapon_id;
    }

    public Integer getImgLevel() {
        return imgLevel;
    }

    public void setImgLevel(Integer imgLevel) {
        this.imgLevel = imgLevel;
    }

    public String getImgPath() {
        return imgPath;
    }

    public void setImgPath(String imgPath) {
        this.imgPath = imgPath;
    }

    public List<SoulBeadEntity> getListSoulBeadEntity() {
        return listSoulBeadEntity;
    }

    public void setListSoulBeadEntity(List<SoulBeadEntity> listSoulBeadEntity) {
        this.listSoulBeadEntity = listSoulBeadEntity;
    }

    public Integer getUpgrades() {
        return upgrades;
    }

    public void setUpgrades(Integer upgrades) {
        this.upgrades = upgrades;
    }

    public String getDamage() {
        return damage;
    }

    public void setDamage(String damage) {
        this.damage = damage;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getStar() {
        return star;
    }

    public void setStar(Integer star) {
        this.star = star;
    }

    public Integer getXian() {
        return xian;
    }

    public void setXian(Integer xian) {
        this.xian = xian;
    }

    public String getExpired() {
        return expired;
    }

    public void setExpired(String expired) {
        this.expired = expired;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getNext() {
        return next;
    }

    public void setNext(String next) {
        this.next = next;
    }

    public List<SoulBeadEntity> getListSoulBead() {
        return listSoulBeadEntity;
    }

    public void setListSoulBead(List<SoulBeadEntity> listSoulBeadEntity) {
        this.listSoulBeadEntity = listSoulBeadEntity;
    }
}
