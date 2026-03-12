package com.rarely.dld.bean.enhance;

import com.rarely.dld.bean.base.KeyValueEntity;

import java.util.ArrayList;
import java.util.List;

public class GodEntity {
    private String magic_outfit_id;
    private String magic_outfit_name;
    private String level;
    private String name;
    private String hp;
    private String fighting_capacity;
    private String update_good_id;
    private String update_good_name;
    private String update_consume;
    private String update_good_have;
    private String bless;
    private String old_bless;
    private String new_bless;
    private String bless_limit;
    private String bless_forever;
    private String bless_gain_if_lose;
    private String bless_expire;
    private List<KeyValueEntity> base_attrs = new ArrayList<>();
    private String bonus_good_id;
    private String bonus_good_name;
    private String bonus_good_limit;
    private String bonus_fighting_capacity;
    private String bonus_good_used;
    private String bonus_good_have;
    private List<KeyValueEntity> bonus_attrs = new ArrayList<>();
    private String update_success_rate;
    private List<GodSkillEntity> skills = new ArrayList<>();
    // 是否自动购买 0 否 1是
    private String auto_buy_advance_good;

    public String getAuto_buy_advance_good() {
        return auto_buy_advance_good;
    }

    public void setAuto_buy_advance_good(String auto_buy_advance_good) {
        this.auto_buy_advance_good = auto_buy_advance_good;
    }

    public String getMagic_outfit_id() {
        return magic_outfit_id;
    }

    public void setMagic_outfit_id(String magic_outfit_id) {
        this.magic_outfit_id = magic_outfit_id;
    }

    public String getMagic_outfit_name() {
        return magic_outfit_name;
    }

    public void setMagic_outfit_name(String magic_outfit_name) {
        this.magic_outfit_name = magic_outfit_name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHp() {
        return hp;
    }

    public void setHp(String hp) {
        this.hp = hp;
    }

    public String getFighting_capacity() {
        return fighting_capacity;
    }

    public void setFighting_capacity(String fighting_capacity) {
        this.fighting_capacity = fighting_capacity;
    }

    public String getUpdate_good_id() {
        return update_good_id;
    }

    public void setUpdate_good_id(String update_good_id) {
        this.update_good_id = update_good_id;
    }

    public String getUpdate_good_name() {
        return update_good_name;
    }

    public void setUpdate_good_name(String update_good_name) {
        this.update_good_name = update_good_name;
    }

    public String getUpdate_consume() {
        return update_consume;
    }

    public void setUpdate_consume(String update_consume) {
        this.update_consume = update_consume;
    }

    public String getUpdate_good_have() {
        return update_good_have;
    }

    public void setUpdate_good_have(String update_good_have) {
        this.update_good_have = update_good_have;
    }

    public String getBless() {
        return bless;
    }

    public void setBless(String bless) {
        this.bless = bless;
    }

    public String getOld_bless() {
        return old_bless;
    }

    public void setOld_bless(String old_bless) {
        this.old_bless = old_bless;
    }

    public String getNew_bless() {
        return new_bless;
    }

    public void setNew_bless(String new_bless) {
        this.new_bless = new_bless;
    }

    public String getBless_limit() {
        return bless_limit;
    }

    public void setBless_limit(String bless_limit) {
        this.bless_limit = bless_limit;
    }

    public String getBless_forever() {
        return bless_forever;
    }

    public void setBless_forever(String bless_forever) {
        this.bless_forever = bless_forever;
    }

    public String getBless_gain_if_lose() {
        return bless_gain_if_lose;
    }

    public void setBless_gain_if_lose(String bless_gain_if_lose) {
        this.bless_gain_if_lose = bless_gain_if_lose;
    }

    public String getBless_expire() {
        return bless_expire;
    }

    public void setBless_expire(String bless_expire) {
        this.bless_expire = bless_expire;
    }

    public List<KeyValueEntity> getBase_attrs() {
        return base_attrs;
    }

    public void setBase_attrs(List<KeyValueEntity> base_attrs) {
        this.base_attrs = base_attrs;
    }

    public String getBonus_good_id() {
        return bonus_good_id;
    }

    public void setBonus_good_id(String bonus_good_id) {
        this.bonus_good_id = bonus_good_id;
    }

    public String getBonus_good_name() {
        return bonus_good_name;
    }

    public void setBonus_good_name(String bonus_good_name) {
        this.bonus_good_name = bonus_good_name;
    }

    public String getBonus_good_limit() {
        return bonus_good_limit;
    }

    public void setBonus_good_limit(String bonus_good_limit) {
        this.bonus_good_limit = bonus_good_limit;
    }

    public String getBonus_fighting_capacity() {
        return bonus_fighting_capacity;
    }

    public void setBonus_fighting_capacity(String bonus_fighting_capacity) {
        this.bonus_fighting_capacity = bonus_fighting_capacity;
    }

    public String getBonus_good_used() {
        return bonus_good_used;
    }

    public void setBonus_good_used(String bonus_good_used) {
        this.bonus_good_used = bonus_good_used;
    }

    public String getBonus_good_have() {
        return bonus_good_have;
    }

    public void setBonus_good_have(String bonus_good_have) {
        this.bonus_good_have = bonus_good_have;
    }

    public List<KeyValueEntity> getBonus_attrs() {
        return bonus_attrs;
    }

    public void setBonus_attrs(List<KeyValueEntity> bonus_attrs) {
        this.bonus_attrs = bonus_attrs;
    }

    public String getUpdate_success_rate() {
        return update_success_rate;
    }

    public void setUpdate_success_rate(String update_success_rate) {
        this.update_success_rate = update_success_rate;
    }

    public List<GodSkillEntity> getSkills() {
        return skills;
    }

    public void setSkills(List<GodSkillEntity> skills) {
        this.skills = skills;
    }
}
