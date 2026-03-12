package com.rarely.dld.emun;

public enum ClaimRewardUrls {
    // 退出
    USER_EXIT("https://dld.3g.qq.com/quit.php"),
    ;

    private String url;

    ClaimRewardUrls(String s) {
        this.url = s;
    }

    public String getUrl() {
        return url;
    }
}
