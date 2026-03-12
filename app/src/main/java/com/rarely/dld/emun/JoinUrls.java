package com.rarely.dld.emun;

public enum JoinUrls {
    // 登录
    BASE_URL(""),
    LOGIN_URL("/fight/login"),
    SAVEWENDING("/fight/saveWending"),
    // 查询武林
    WU_LIN_INFO("/wulin/list"),
    AUTO_LOG("/log/list"),
    AUTO_FIGHT_LOG("/log/fight"),
    FACTION_COLOR_INFO("/wulin/color"),
    SEARCH_QQ("/wulin/getUserInfo"),
    SAVE_WULIN_QQ("/wulin/addWuLinUser"),
    NAN_KUANG("/other/nan"),
    QIANG_KUANG("/other/qiang"),

    ;

    private String url;

    JoinUrls(String s) {
        this.url = s;
    }

    public String getUrl() {
        return "https://dld.byaa.cn"+url;
//        return "http://192.168.15.233:8891"+url;
    }
}
