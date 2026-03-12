package com.rarely.dld.bean.base;

public class BadgesEntity {
    // 是否拥有，0：未拥有，1：已拥有
    private Integer status;
    // 类型
    private Integer type;
    private String typeName;
    // 等级
    private Integer level;
    //
    private Integer achievement_id;
    // 名称
    private String name;

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
        switch(type) {
            case 1:
                this.typeName = "青铜";
                break;
            case 2:
                this.typeName = "白银";
                break;
            case 3:
                this.typeName = "黄金";
                break;
            case 4:
                this.typeName = "白金";
                break;
            case 5:
                this.typeName = "钻石";
                break;
        }
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getAchievement_id() {
        return achievement_id;
    }

    public void setAchievement_id(Integer achievement_id) {
        this.achievement_id = achievement_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
