package com.rarely.dld.emun;

public enum HttpUrls {
    HTTPS_URL("https://"),
    FIGHT_URL("https://fight.pet.qq.com/cgi-bin/petpk"),
    DLD_URL("https://dld.qzapp.z.qq.com/qpet/cgi-bin/phonepk"),
    CMD("?cmd="),
    ;

    private String url;

    HttpUrls(String s) {
        this.url = s;
    }

    public String getUrl() {
        return url;
    }
}
