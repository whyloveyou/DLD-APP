package com.rarely.dld.bean.enhance;

import java.util.ArrayList;
import java.util.List;

public class PureEssenceEntity {
    private String type;
    private String type_name;
    private String stage;
    private String level;
    private String fighting_capacity;
    private String name;
    private List<PureEssenceSkillEntity> storages = new ArrayList<>();

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType_name() {
        return type_name;
    }

    public void setType_name(String type_name) {
        this.type_name = type_name;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getFighting_capacity() {
        return fighting_capacity;
    }

    public void setFighting_capacity(String fighting_capacity) {
        this.fighting_capacity = fighting_capacity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<PureEssenceSkillEntity> getStorages() {
        return storages;
    }

    public void setStorages(List<PureEssenceSkillEntity> storages) {
        this.storages = storages;
    }
}
