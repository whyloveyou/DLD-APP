package com.rarely.dld.bean.join;

import java.util.Arrays;
import java.util.List;

public class UserCookieEntity {
    // ID
    private String id;
    // QQ
    private String qq;
    // COOKIE
    private String cookie;
    // 问鼎
    private Integer wending;
    // 等级
    private Integer level;
    // vip到期时间
    private String vipTime;
    // 战力
    private String combat;
    // 武林大会，1电脑，2手机
    private Integer wulin;
    // 飞升，1单排，2匹配，3玄铁不足报匹配
    private Integer feisheng;
    // 群侠，1报名。0不报
    private Integer qunxia;
    // 砸金蛋
    private Integer jin;
    // 邪神秘宝
    private Integer xie;
    // 1，2免费
    private Integer free;
    // 武林盟主报名1，黄金，2，白银，3青铜 0
    private Integer mengzhu;
    // 献酒
    private String libation;
    // 1是五点献酒满次数
    private Integer libationAll;
    // 帮派
    private String faction;
    // accessToken
    private String accessToken;
    // 帮派巡礼，0不，1寻
    private Integer pilgrimage;
    // 侠客行领取
    private Integer chivalry;
    // 侠士客栈领取
    private Integer inn;
    // 寻仙0，123
    private Integer xunxian;
    // 帮派商会
    private Integer shang;
    // 帮派商会交易会所
    private String shangsail;
    // 帮派商会兑换商店
    private String shangbuy;
    // 助威，1傲龙，2神阁，0不管
    private Integer wdzw;
    // 登录商店：黄金卷轴等
    private String exchangeShop;
    // 群雄逐鹿
    private Integer qunxiong;
    // 侠侣报名
    private Integer xialv;
    // 每日奖励
    private Integer rewards;
    // 佣兵派遣3大，2中，1小
    private Integer paiqian;
    // 侠士派遣
    private String paiqianXia;
    // 周一早上矿洞
    private Integer kuang;
    // 帮派id
    private String factionId;

    /**
     @ApiModelProperty(value = "开启代玩")
     @TableField("dw")
     private Integer dw;

     @ApiModelProperty(value = "代玩几点开始0-23")
     @TableField("dw_sy_open")
     private String dwSyOpen;

     @ApiModelProperty(value = "1-7层")
     @TableField("dw_sy_ceng")
     private Integer dwSyCeng;

     @ApiModelProperty(value = "是否复活：1复活，0不复活")
     @TableField("dw_sy_fh")
     private Integer dwSyFh;

     @ApiModelProperty(value = "兑换次数：2，1，0次")
     @TableField("dw_sy_dh")
     private Integer dwSyDh;

     @ApiModelProperty(value = "领奖：1是，0否")
     @TableField("dw_lj")
     private Integer dwLj;

     @ApiModelProperty(value = "猜单双：1是，0否")
     @TableField("dw_cds")
     private Integer dwCds;

     @ApiModelProperty(value = "画卷迷踪：0不打，1打免费，2付费")
     @TableField("dw_hjmz")
     private Integer dwHjmz;

     @ApiModelProperty(value = "输入名字：赵敏=韦小宝")
     @TableField("dw_lilian")
     private String dwLilian;

     @ApiModelProperty(value = "输入幻境名称：鹅王的试炼")
     @TableField("dw_huanjing")
     private String dwHuanjing;

     @ApiModelProperty(value = "押镖：0不押，1吕澄清，2温良恭，3温良恭刷不到压盛秋月，4直接盛秋月")
     @TableField("dw_yabiao")
     private Integer dwYabiao;

     @ApiModelProperty(value = "梦想之旅：0忽略1免费，2周四付费全部")
     @TableField("dw_mxzl")
     private Integer dwMxzl;

     @ApiModelProperty(value = "劫谁：1吕青橙，2温良恭，3盛秋月")
     @TableField("dw_jb_name")
     private Integer dwJbName;

     @ApiModelProperty(value = "劫镖的最高战力：5000")
     @TableField("dw_jb_power")
     private Integer dwJbPower;
     **/

    // 代玩
    private Integer dw;
    // 代玩开始时间
    private String dwSyOpen;
    // 代玩几层
    private Integer dwSyCeng;
    // 代玩是否复活
    private Integer dwSyFh;
    // 兑换
    private Integer dwSyDh;
    // 领奖
    private Integer dwLj;
    // 历练
    private String dwLilian;
    // 幻境
    private String dwHuanjing;
    // 押镖
    private Integer dwYabiao;
    // 梦想之旅
    private Integer dwMxzl;
    // 劫镖名称
    private Integer dwJbName;
    // 劫镖战力
    private Integer dwJbPower;
    // 画卷迷踪
    private Integer dwHjmz;
    // 猜单双
    private Integer dwCds;
    // 供奉
    private String dwGf;



    public List<String> getAttributeNames() {
        return Arrays.asList("wending", "xie", "wulin", "feisheng", "qunxia", "mengzhu","libation",
                "libationAll","pilgrimage","chivalry","jin","inn","xunxian","shang","shangsail","shangbuy",
                "wdzw","exchangeShop","qunxiong","xialv","rewards","paiqian","paiqianXia","kuang","factionId",
                "dw","dwSyOpen","dwSyCeng","dwSyFh","dwSyDh","dwLj","dwLilian","dwHuanjing","dwYabiao",
                "dwMxzl","dwJbName","dwJbPower","dwHjmz","dwCds","dwGf");
    }

    public Integer getDw() {
        return dw;
    }

    public void setDw(Integer dw) {
        this.dw = dw;
    }

    public String getDwSyOpen() {
        return dwSyOpen;
    }

    public void setDwSyOpen(String dwSyOpen) {
        this.dwSyOpen = dwSyOpen;
    }

    public Integer getDwSyCeng() {
        return dwSyCeng;
    }

    public void setDwSyCeng(Integer dwSyCeng) {
        this.dwSyCeng = dwSyCeng;
    }

    public Integer getDwSyFh() {
        return dwSyFh;
    }

    public void setDwSyFh(Integer dwSyFh) {
        this.dwSyFh = dwSyFh;
    }

    public Integer getDwSyDh() {
        return dwSyDh;
    }

    public void setDwSyDh(Integer dwSyDh) {
        this.dwSyDh = dwSyDh;
    }

    public Integer getDwLj() {
        return dwLj;
    }

    public void setDwLj(Integer dwLj) {
        this.dwLj = dwLj;
    }

    public String getDwLilian() {
        return dwLilian;
    }

    public void setDwLilian(String dwLilian) {
        this.dwLilian = dwLilian;
    }

    public String getDwHuanjing() {
        return dwHuanjing;
    }

    public void setDwHuanjing(String dwHuanjing) {
        this.dwHuanjing = dwHuanjing;
    }

    public Integer getDwYabiao() {
        return dwYabiao;
    }

    public void setDwYabiao(Integer dwYabiao) {
        this.dwYabiao = dwYabiao;
    }

    public Integer getDwMxzl() {
        return dwMxzl;
    }

    public void setDwMxzl(Integer dwMxzl) {
        this.dwMxzl = dwMxzl;
    }

    public Integer getDwJbName() {
        return dwJbName;
    }

    public void setDwJbName(Integer dwJbName) {
        this.dwJbName = dwJbName;
    }

    public Integer getDwJbPower() {
        return dwJbPower;
    }

    public void setDwJbPower(Integer dwJbPower) {
        this.dwJbPower = dwJbPower;
    }

    public Integer getDwHjmz() {
        return dwHjmz;
    }

    public void setDwHjmz(Integer dwHjmz) {
        this.dwHjmz = dwHjmz;
    }

    public Integer getDwCds() {
        return dwCds;
    }

    public void setDwCds(Integer dwCds) {
        this.dwCds = dwCds;
    }

    public String getDwGf() {
        return dwGf;
    }

    public void setDwGf(String dwGf) {
        this.dwGf = dwGf;
    }

    public String getFactionId() {
        return factionId;
    }

    public void setFactionId(String factionId) {
        this.factionId = factionId;
    }

    public String getPaiqianXia() {
        return paiqianXia;
    }

    public void setPaiqianXia(String paiqianXia) {
        this.paiqianXia = paiqianXia;
    }

    public Integer getWdzw() {
        return wdzw;
    }

    public void setWdzw(Integer wdzw) {
        this.wdzw = wdzw;
    }

    public String getExchangeShop() {
        return exchangeShop;
    }

    public void setExchangeShop(String exchangeShop) {
        this.exchangeShop = exchangeShop;
    }

    public Integer getQunxiong() {
        return qunxiong;
    }

    public void setQunxiong(Integer qunxiong) {
        this.qunxiong = qunxiong;
    }

    public Integer getXialv() {
        return xialv;
    }

    public void setXialv(Integer xialv) {
        this.xialv = xialv;
    }

    public Integer getRewards() {
        return rewards;
    }

    public void setRewards(Integer rewards) {
        this.rewards = rewards;
    }

    public Integer getPaiqian() {
        return paiqian;
    }

    public void setPaiqian(Integer paiqian) {
        this.paiqian = paiqian;
    }

    public Integer getKuang() {
        return kuang;
    }

    public void setKuang(Integer kuang) {
        this.kuang = kuang;
    }

    public Integer getPilgrimage() {
        return pilgrimage;
    }

    public void setPilgrimage(Integer pilgrimage) {
        this.pilgrimage = pilgrimage;
    }

    public Integer getChivalry() {
        return chivalry;
    }

    public void setChivalry(Integer chivalry) {
        this.chivalry = chivalry;
    }

    public Integer getInn() {
        return inn;
    }

    public void setInn(Integer inn) {
        this.inn = inn;
    }

    public Integer getXunxian() {
        return xunxian;
    }

    public void setXunxian(Integer xunxian) {
        this.xunxian = xunxian;
    }

    public Integer getShang() {
        return shang;
    }

    public void setShang(Integer shang) {
        this.shang = shang;
    }

    public String getShangsail() {
        return shangsail;
    }

    public void setShangsail(String shangsail) {
        this.shangsail = shangsail;
    }

    public String getShangbuy() {
        return shangbuy;
    }

    public void setShangbuy(String shangbuy) {
        this.shangbuy = shangbuy;
    }

    public Integer getLibationAll() {
        return libationAll;
    }

    public void setLibationAll(Integer libationAll) {
        this.libationAll = libationAll;
    }

    public UserCookieEntity() {
    }


    public String getLibation() {
        return libation;
    }

    public void setLibation(String libation) {
        this.libation = libation;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public Integer getMengzhu() {
        return mengzhu;
    }

    public void setMengzhu(Integer mengzhu) {
        this.mengzhu = mengzhu;
    }

    public Integer getFree() {
        return free;
    }

    public void setFree(Integer free) {
        this.free = free;
    }

    public String getCombat() {
        return combat;
    }

    public void setCombat(String combat) {
        this.combat = combat;
    }

    public Integer getWulin() {
        return wulin;
    }

    public void setWulin(Integer wulin) {
        this.wulin = wulin;
    }

    public Integer getFeisheng() {
        return feisheng;
    }

    public void setFeisheng(Integer feisheng) {
        this.feisheng = feisheng;
    }

    public Integer getQunxia() {
        return qunxia;
    }

    public void setQunxia(Integer qunxia) {
        this.qunxia = qunxia;
    }

    public Integer getJin() {
        return jin;
    }

    public void setJin(Integer jin) {
        this.jin = jin;
    }

    public Integer getXie() {
        return xie;
    }

    public void setXie(Integer xie) {
        this.xie = xie;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public Integer getWending() {
        return wending;
    }

    public void setWending(Integer wending) {
        this.wending = wending;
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

    public String getCookie() {
        return cookie;
    }

    public void setCookie(String cookie) {
        this.cookie = cookie;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }
    public String getVipTime() {
        return vipTime;
    }

    public void setVipTime(String vipTime) {
        this.vipTime = vipTime;
    }
}
