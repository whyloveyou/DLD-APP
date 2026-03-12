package com.rarely.dld.bean.base;

public class SkillEntity {
    // 名字
    private String name;
    // 星
    private Integer star;
    // 仙
    private Integer xian;
    // 过期时间
    private String expired;
    // 描述
    private String desc;
    // 下一等级描述
    private String next;
    // 升级0不可升级，1可升级
    private Integer upgrades;

    public Integer getUpgrades() {
        return upgrades;
    }

    public void setUpgrades(Integer upgrades) {
        this.upgrades = upgrades;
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
}
