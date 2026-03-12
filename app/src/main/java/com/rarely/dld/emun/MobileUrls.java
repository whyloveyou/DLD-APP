package com.rarely.dld.emun;

public enum MobileUrls {
    INDEX_URL("zapp_uin=&sid=&channel=0&g_ut=1&cmd=index"),
    // 劫镖页面
    HIJACK_PAGE("zapp_uin=&B_UID=0&sid=&channel=0&g_ut=1&cmd=cargo"),
    NAN_NAN_BANG_URL("facid=28888"),
    NAN_QIANG_BANG_URL("facid=60552"),
    USER_EXIT("https://dld.3g.qq.com/quit.php"),
    CHARGEINDEX("https://fight.pet.qq.com/chargeindex.html"),
    ;

    private String url;

    MobileUrls(String s) {
        this.url = s;
    }

    public String getUrl() {
        return HttpUrls.DLD_URL.getUrl()+"?"+url;
    }
    // 获取图片链接

    public String getAllUrl() {
        return url;
    }
}
