package com.rarely.dld.bean;

import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.bean.base.WeaponStatusEntity;

import java.util.List;

public class BaseStatusEntity {
    private Integer result;
    private String msg;
    private String nickname;
    private Integer level;
    private String combat;
    private String arena_rank;
    private String hp_add;

    private List<KeyValueEntity> baseattr;
    private List<KeyValueEntity> kuozhanattr;
    private List<KeyValueEntity> menpai;
//    private String[] five_ele;
    private WeaponStatusEntity weaponStatus;

    public String getHp_add() {
        return hp_add;
    }

    public void setHp_add(String hp_add) {
        this.hp_add = hp_add;
    }

    public Integer getResult() {
        return result;
    }

    public void setResult(Integer result) {
        this.result = result;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public String getCombat() {
        return combat;
    }

    public void setCombat(String combat) {
        this.combat = combat.substring(0, combat.length()-1)+"."+combat.substring(combat.length()-1);
    }

    public String getArena_rank() {
        return arena_rank;
    }

    public void setArena_rank(String arena_rank) {
        this.arena_rank = arena_rank;
    }

    public List<KeyValueEntity> getBaseattr() {
        return baseattr;
    }

    public void setBaseattr(List<KeyValueEntity> baseattr) {
        this.baseattr = baseattr;
    }

    public List<KeyValueEntity> getMenpai() {
        return menpai;
    }

    public void setMenpai(List<KeyValueEntity> menpai) {
        this.menpai = menpai;
    }

    public WeaponStatusEntity getWeaponStatus() {
        return weaponStatus;
    }

    public void setWeaponStatus(WeaponStatusEntity weaponStatus) {
        this.weaponStatus = weaponStatus;
    }

    public List<KeyValueEntity> getKuozhanattr() {
        return kuozhanattr;
    }

    public void setKuozhanattr(List<KeyValueEntity> kuozhanattr) {
        this.kuozhanattr = kuozhanattr;
    }
}
