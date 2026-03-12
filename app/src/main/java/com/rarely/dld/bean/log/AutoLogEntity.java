package com.rarely.dld.bean.log;

public class AutoLogEntity {
    private String id;
    private String qq;
    private String description;
    private String createTime;
    public AutoLogEntity(String createTime, String description, String qq, String id) {
        this.createTime = createTime;
        this.description = description;
        this.qq = qq;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
