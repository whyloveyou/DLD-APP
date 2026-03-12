package com.rarely.dld.bean.base;

import java.util.List;

public class InscInfoEntity {
    private String weapon_id;
    private String skill_level;
    private String skill_name;
    private List<InscAttrEntity> attr_list;

    public String getWeapon_id() {
        return weapon_id;
    }

    public void setWeapon_id(String weapon_id) {
        this.weapon_id = weapon_id;
    }

    public String getSkill_level() {
        return skill_level;
    }

    public void setSkill_level(String skill_level) {
        this.skill_level = skill_level;
    }

    public String getSkill_name() {
        return skill_name;
    }

    public void setSkill_name(String skill_name) {
        this.skill_name = skill_name;
    }

    public List<InscAttrEntity> getAttr_list() {
        return attr_list;
    }

    public void setAttr_list(List<InscAttrEntity> attr_list) {
        this.attr_list = attr_list;
    }
}
