package com.rarely.dld.emun;

public enum Urls {
    DOWNLOAD_URL("e09.cn/app-release.apk"),
    // 添加好友
    ADD_USER_URL("friend_change&op=addfriend&oppuin="),
    // 删除好友
    DELETE_USER_URL("friend_change&op=delfriend&oppuin="),
    // 属性
    STATS_URL("viewattr&puin="),
    // 神装
    MAXI_COSTUME("outfit&op=0&target_uin="),
    // 专精
    PURE_ESSENCE("weapon_specialize&op=10&op_uin="),
    // 佣兵
    MERCENARY_URL("newmercenary&sub=0&uin="),
    // 战力
    COMBAT_URL("rank&kind=5&other="),
    // 背包
    PACKAGE_URL("view&kind=0&sub=2&type=4&selfuin="),

    DRAGON_MARTIAL_URL("dragon&op=martial"),
    // 使用背包的东西
    USE_URL("use&id="),
    // 背包数据提前
    PACKAGE_DATA_URL("view&kind=4&goodsid="),
    // 无限制刷新抢地盘
    NO_LIMIT_URL("recommendmanor&type="),
    // 抢地盘历史记录
    LAND_GRAB_HISTORY("showwulinmsg&type=1"),
    // 无限制抢地盘 传id
    LAND_GRAB_URL("manorfight&type=1&manorid="),
    // 抢地盘领奖
    LAND_GRAB_PRIZE("get&type=1"),
    // 签到礼包
    SIGN_URL("dailygift&op=draw&key=login"),
    // 传功礼包
    GIFT_URL("dailygift&op=draw&key=meridian"),
    // 达人礼包
    TALENT_URL("dailygift&op=draw&key=daren"),
    // 无字天书礼包
    NO_WORD_URL("dailygift&op=draw&key=wuzitianshu"),
    // 生日大礼包
    BIRTHDAY_URL("birthday&op=getfreepresent"),
    //生日祝福大礼包
    BIRTHDAY_WISH_URL("birthday&op=getwishespresent"),
    // 忘记密码
    FORGET_PASSWORD("safelock&type=2"),
    // 取消忘记密码
    FORGET_PASSWORD_CANCEL("safelock&type=3"),
    // 获取次数 0获取次数，3 刷新劫镖列表，4 记录
//    REFRESH_TIMES("cargo&op=0"),
    REFRESH_URL("cargo&op="),
    // 劫镖
    HIJACK_URL("cargo&op=14&passerby_uin="),
    // 用户信息
    USER_INFO("visit&kind=1&puin="),
    NINE_BOX_GRID("lottery"),
    // 电脑武林
    WU_LIN_SIGN("qsinginwl"),



    // 完整路径
    // 九宫格展示按钮
    LOTTERY_PAGE("cmd=lottery"),
    // 寻仙展示材料
    IMMORTALS_PAGE("cmd=immortals"),
    SPACERELIC_PAGE("cmd=spacerelic"),
    DRAGONPHOENIX_PAGE("cmd=dragonphoenix&op=lunwu"),
    // 专精展示材料
    WEAPON_SPECIALIZE_PAGE("cmd=weapon_specialize"),
    // 神装展示材料
    OUTFIT_PAGE("cmd=outfit"),
    // 侠士战斗记录
    KNIGHTFIGHT_PAGE("knightfight&op=view_my_replay&id="),
    // 普通战斗查看侠士
    VIEWFIGHT_PAGE("viewfight&id="),
    // 华山论剑
    KNIGHTARENA_PAGE("knightarena&op=replay&repid="),
    // 武林侠士战斗记录
    SHOWWULINREP_PAGE("showwulinrep&id="),
    // 查看神奇镶嵌
    WEAPONGOD_URL("weapongod&sub=1&weapon_type="),

    USER_CON_URL(""),

    // 登陆链接
    LOGIN_URL("wtloginmqq://ptlogin/qlogin?p=https%3A%2F%2Fssl.ptlogin2.qq.com%2Fjump%3Fu1%3Dhttps%253A%252F%252Fconnect.qq.com%26pt_report%3D1%26pt_aid%3D716027609%26daid%3D383%26style%3D35%26pt_ua%3D0D2AA61C2D48B97B53FFF65BB61E76F4%26pt_browser%3DChrome%26pt_3rd_aid%3D102067279%26pt_openlogin_data%3Dappid%253D716027609%2526pt_3rd_aid%253D102067279%2526daid%253D383%2526pt_skey_valid%253D0%2526style%253D35%2526s_url%253Dhttps%25253A%25252F%25252Fconnect.qq.com%2526refer_cgi%253Dauthorize%2526which%253D%2526sdkp%253Dpcweb%2526sdkv%253Dv1.0%2526time%253D1721204420%2526loginty%253D3%2526h5sig%253DaCrfVr0oXQb--poK8u3mZMH3w_-QHX8a42f0MCC9XZI%2526response_type%253Dcode%2526client_id%253D102067279%2526redirect_uri%253Dhttps%25253A%25252F%25252Fdld.qzapp.z.qq.com%25252Findex.php%2526scope%253Dall%2526pt_flex%253D1%2526loginfrom%253D%2526h5sig%253DaCrfVr0oXQb--poK8u3mZMH3w_-QHX8a42f0MCC9XZI%2526loginty%253D3%2526&schemacallback=googlechrome%3A%2F%2F"),

    ;

    private String url;

    Urls(String s) {
        this.url = s;
    }

    public String getUrl() {
        return HttpUrls.FIGHT_URL.getUrl()+HttpUrls.CMD.getUrl()+url;
    }
    public String getAllUrl() {
        return url;
    }
    // 获取图片链接
    public static String getImageUrl(String id) {
        return "https://fightimg.pet.qq.com/img/"+id+".png";
    }
    public static String getBadgesUrl(Integer type,Integer id) {
        return "https://fightimg.pet.qq.com/img/badges/icon/"+type+"/"+id+".png";
    }
    public static String getBadgesLevelUrl(Integer id) {
        return "https://fightimg.pet.qq.com/img/badges/level/"+id+".png";
    }
}
