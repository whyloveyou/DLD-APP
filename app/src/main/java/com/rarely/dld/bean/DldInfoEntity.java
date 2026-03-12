package com.rarely.dld.bean;

public class DldInfoEntity extends BaseInfoEntity {
    private String time;
    private String jb_name;
    private boolean isMan = false;
    private boolean isOk = false;

    public boolean isMan() {
        return isMan;
    }

    public void setMan(boolean man) {
        isMan = man;
    }

    public boolean isOk() {
        return isOk;
    }

    public void setOk(boolean ok) {
        isOk = ok;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getJb_name() {
        return jb_name;
    }

    public void setJb_name(String jb_name) {
        this.jb_name = jb_name;
    }

}
