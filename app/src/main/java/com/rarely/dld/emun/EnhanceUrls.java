package com.rarely.dld.emun;

public enum EnhanceUrls {
    // 神装
    GOD_INFO("outfit&op=0"),
    // 5:神羽, 6:神兽, 7:神履, 8:专精
    SHOP_INFO("exchange&subtype="),
    // 竞技场商店
    SHOP_ATHLETICS("arena"),
    // 0神兵，1神凯，2神羽，3神兽，4神饰，5神履  op=1 升级1次，op=5升级十次
    ENHANCE_UP("outfit&magic_outfit_id="),
    // op=3升级一次，op=5升级十次
    ENHANCE_SKILL_UP("outfit&magic_skill_id="),
    // 竞技场商店 3573神兵，3574神凯 times=几次
    SHOP_ATHLETICS_INFO("arena&op=exchange&id="),
    // 商店 神羽1100，神兽1200，神饰1201，神履1205，神秘精华1206     &times=1，几次
    SHOP_KICK_INFO("exchange&subtype=2&type="),
    // 自动豆豆开启关闭
    AUTO_OPEN_CLOSE("outfit"),
    // 自定义链接
    USER_CON_URL(""),

    // 专精 type_id 0投掷 1小型 2中型 3大型  op=0查看 op=1升级一次 op=2升级十次
    ENHANCE_PURE_ESSENCE("weapon_specialize&op=0&type_id=0"),

    //
    ;

    private String url;

    EnhanceUrls(String s) {
        this.url = s;
    }

    public String getUrl() {
        return HttpUrls.FIGHT_URL.getUrl()+HttpUrls.CMD.getUrl()+url;
    }
}
