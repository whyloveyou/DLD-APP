package com.rarely.dld.bean.base;

public class SoulBeadEntity {
    private String name;
    private Integer level;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        switch (name){
            case "1":
                name = "剑";
                break;
            case "2":
                name = "菜";
                break;
            case "3":
                name = "璇";
                break;
            case "4":
                name = "帅";
                break;
            case "5":
                name = "血";
                break;
            case "6":
                name = "影";
                break;
            case "7":
                name = "教";
        }
        this.name = name;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }
}
