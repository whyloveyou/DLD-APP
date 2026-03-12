package com.rarely.dld.bean.enhance;

import java.util.ArrayList;
import java.util.List;

public class PureEssenceSkillEntity {
    private String storage_id;
    private String storage_name;
    private String storage_level;
    private String fighting_capacity;
    private String weapon_id;
    private String weapon_name;
    private String active_info;
    private List<String> base_attrs = new ArrayList<>();

    public String getStorage_id() {
        return storage_id;
    }

    public void setStorage_id(String storage_id) {
        this.storage_id = storage_id;
    }

    public String getStorage_name() {
        return storage_name;
    }

    public void setStorage_name(String storage_name) {
        this.storage_name = storage_name;
    }

    public String getStorage_level() {
        return storage_level;
    }

    public void setStorage_level(String storage_level) {
        this.storage_level = storage_level;
    }

    public String getFighting_capacity() {
        return fighting_capacity;
    }

    public void setFighting_capacity(String fighting_capacity) {
        this.fighting_capacity = fighting_capacity;
    }

    public String getWeapon_id() {
        return weapon_id;
    }

    public void setWeapon_id(String weapon_id) {
        this.weapon_id = weapon_id;
    }

    public String getWeapon_name() {
        return weapon_name;
    }

    public void setWeapon_name(String weapon_name) {
        this.weapon_name = weapon_name;
    }

    public String getActive_info() {
        return active_info;
    }

    public void setActive_info(String active_info) {
        this.active_info = active_info;
    }

    public List<String> getBase_attrs() {
        return base_attrs;
    }

    public void setBase_attrs(List<String> base_attrs) {
        this.base_attrs = base_attrs;
    }
}
