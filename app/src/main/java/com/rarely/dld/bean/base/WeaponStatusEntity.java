package com.rarely.dld.bean.base;

import java.util.List;

public class WeaponStatusEntity {
    private String name;
    // 武器
    //武器命中率
    private List<KeyValueEntity> weapon_hit;
    //武器暴击率
    private List<KeyValueEntity> weapon_crit;
    //暴击伤害
    private List<KeyValueEntity> crit_damage;
    //武器伤害值/百分比
    private List<KeyValueEntity> weapon_damage;
    //武器穿透
    private List<KeyValueEntity> weapon_penetrate;
    //抗武器韧性
    private List<KeyValueEntity> dec_weapon_toughness;

    // 武器闪避率
    private List<KeyValueEntity> weapon_miss;
    //抗暴击率
    private List<KeyValueEntity> dec_weapon_crit;
    //抗暴击伤害
    private List<KeyValueEntity> dec_crit_damage;
    //抗伤害值/百分比
    private List<KeyValueEntity> dec_weapon_damage;
    //抗穿透
    private List<KeyValueEntity> dec_weapon_penetrate;
    //抗武器韧性
    private List<KeyValueEntity> weapon_toughness;


    // 技能
    // 命中率
    private List<KeyValueEntity> suhit;
    //暴击率
    private List<KeyValueEntity> sucritrate;
    //暴击伤害
    private List<KeyValueEntity> sucrit;
    //伤害值/百分比
    private List<KeyValueEntity> sudamage;
    //穿透
    private List<KeyValueEntity> supenettration;
    //抗武器韧性
    private List<KeyValueEntity> dec_sutoughness;

    // 闪避率
    private List<KeyValueEntity> sumiss;
    //抗暴击率
    private List<KeyValueEntity> dsucritrate;
    //抗暴击伤害
    private List<KeyValueEntity> dsucrit;
    //抗伤害值/百分比
    private List<KeyValueEntity> dsudamage;
    //抗穿透
    private List<KeyValueEntity> dec_supenettration;
    //抗抗武器韧性
    private List<KeyValueEntity> sutoughness;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<KeyValueEntity> getWeapon_hit() {
        return weapon_hit;
    }

    public void setWeapon_hit(List<KeyValueEntity> weapon_hit) {
        this.weapon_hit = weapon_hit;
    }

    public List<KeyValueEntity> getWeapon_crit() {
        return weapon_crit;
    }

    public void setWeapon_crit(List<KeyValueEntity> weapon_crit) {
        this.weapon_crit = weapon_crit;
    }

    public List<KeyValueEntity> getCrit_damage() {
        return crit_damage;
    }

    public void setCrit_damage(List<KeyValueEntity> crit_damage) {
        this.crit_damage = crit_damage;
    }

    public List<KeyValueEntity> getWeapon_damage() {
        return weapon_damage;
    }

    public void setWeapon_damage(List<KeyValueEntity> weapon_damage) {
        this.weapon_damage = weapon_damage;
    }

    public List<KeyValueEntity> getWeapon_penetrate() {
        return weapon_penetrate;
    }

    public void setWeapon_penetrate(List<KeyValueEntity> weapon_penetrate) {
        this.weapon_penetrate = weapon_penetrate;
    }

    public List<KeyValueEntity> getDec_weapon_toughness() {
        return dec_weapon_toughness;
    }

    public void setDec_weapon_toughness(List<KeyValueEntity> dec_weapon_toughness) {
        this.dec_weapon_toughness = dec_weapon_toughness;
    }

    public List<KeyValueEntity> getWeapon_miss() {
        return weapon_miss;
    }

    public void setWeapon_miss(List<KeyValueEntity> weapon_miss) {
        this.weapon_miss = weapon_miss;
    }

    public List<KeyValueEntity> getDec_weapon_crit() {
        return dec_weapon_crit;
    }

    public void setDec_weapon_crit(List<KeyValueEntity> dec_weapon_crit) {
        this.dec_weapon_crit = dec_weapon_crit;
    }

    public List<KeyValueEntity> getDec_crit_damage() {
        return dec_crit_damage;
    }

    public void setDec_crit_damage(List<KeyValueEntity> dec_crit_damage) {
        this.dec_crit_damage = dec_crit_damage;
    }

    public List<KeyValueEntity> getDec_weapon_damage() {
        return dec_weapon_damage;
    }

    public void setDec_weapon_damage(List<KeyValueEntity> dec_weapon_damage) {
        this.dec_weapon_damage = dec_weapon_damage;
    }

    public List<KeyValueEntity> getDec_weapon_penetrate() {
        return dec_weapon_penetrate;
    }

    public void setDec_weapon_penetrate(List<KeyValueEntity> dec_weapon_penetrate) {
        this.dec_weapon_penetrate = dec_weapon_penetrate;
    }

    public List<KeyValueEntity> getWeapon_toughness() {
        return weapon_toughness;
    }

    public void setWeapon_toughness(List<KeyValueEntity> weapon_toughness) {
        this.weapon_toughness = weapon_toughness;
    }

    public List<KeyValueEntity> getSuhit() {
        return suhit;
    }

    public void setSuhit(List<KeyValueEntity> suhit) {
        this.suhit = suhit;
    }

    public List<KeyValueEntity> getSucritrate() {
        return sucritrate;
    }

    public void setSucritrate(List<KeyValueEntity> sucritrate) {
        this.sucritrate = sucritrate;
    }

    public List<KeyValueEntity> getSucrit() {
        return sucrit;
    }

    public void setSucrit(List<KeyValueEntity> sucrit) {
        this.sucrit = sucrit;
    }

    public List<KeyValueEntity> getSudamage() {
        return sudamage;
    }

    public void setSudamage(List<KeyValueEntity> sudamage) {
        this.sudamage = sudamage;
    }

    public List<KeyValueEntity> getSupenettration() {
        return supenettration;
    }

    public void setSupenettration(List<KeyValueEntity> supenettration) {
        this.supenettration = supenettration;
    }

    public List<KeyValueEntity> getDec_sutoughness() {
        return dec_sutoughness;
    }

    public void setDec_sutoughness(List<KeyValueEntity> dec_sutoughness) {
        this.dec_sutoughness = dec_sutoughness;
    }

    public List<KeyValueEntity> getSumiss() {
        return sumiss;
    }

    public void setSumiss(List<KeyValueEntity> sumiss) {
        this.sumiss = sumiss;
    }

    public List<KeyValueEntity> getDsucritrate() {
        return dsucritrate;
    }

    public void setDsucritrate(List<KeyValueEntity> dsucritrate) {
        this.dsucritrate = dsucritrate;
    }

    public List<KeyValueEntity> getDsucrit() {
        return dsucrit;
    }

    public void setDsucrit(List<KeyValueEntity> dsucrit) {
        this.dsucrit = dsucrit;
    }

    public List<KeyValueEntity> getDsudamage() {
        return dsudamage;
    }

    public void setDsudamage(List<KeyValueEntity> dsudamage) {
        this.dsudamage = dsudamage;
    }

    public List<KeyValueEntity> getDec_supenettration() {
        return dec_supenettration;
    }

    public void setDec_supenettration(List<KeyValueEntity> dec_supenettration) {
        this.dec_supenettration = dec_supenettration;
    }

    public List<KeyValueEntity> getSutoughness() {
        return sutoughness;
    }

    public void setSutoughness(List<KeyValueEntity> sutoughness) {
        this.sutoughness = sutoughness;
    }
}
