package com.rarely.dld.bean;

import com.rarely.dld.bean.base.BadgesEntity;
import com.rarely.dld.bean.base.InscInfoEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.bean.base.SkillEntity;
import com.rarely.dld.bean.base.StatusEntity;
import com.rarely.dld.bean.base.WeaponEntity;

import java.util.ArrayList;
import java.util.List;

public class BaseInfoEntity {

    // qq
    private String qq;
    // 昵称
    private String name;
    // 战力
    private String power;
    // 等级
    private int level;
    // 性别 1男，2女
    private int sex=1;
    //
    private String sect;
    //
    private String sever;

    private String auto;
    // 等级
    private int lilian;
    // 开始经验
    private int beginexp;
    // 当前经验
    private int exp;
    // 最大经验升级
    private int maxexp;
    // 基础血量
    private int basehp;
    // 当前血量
    private int hp;
    // 当前能量
    private int sp;
    // 能量
    private int energy;
    // 力量
    private int basestrong;
    // 当前力量
    private int strong;
    // 敏捷
    private int baseminjie;
    // 当前敏捷
    private int minjie;
    // 速度
    private int basespeed;
    // 当前速度
    private int speed;
    // 展示称号
    private int showtitle;
    // 展示称号名称
    private String showtitlename;
    // 属性称号
    private String attrtitle;
    // 属性称号描述
    private String attrtitleDesc;
    // 战力
    private String combat;
    // 角色图片
    private String imageid;
    // 斗神塔称号
    private String title;
    private int doudou;
    private int gooseb;
    private int doubi;
    // 每天消耗豆豆
    private String dayconsumedoudou;
    //
    private String peroid;
    //
    private String ground;
    // 武林等级
    private int wulinlevel;
    // 武林报名状态
    private String joinground;
    // 胜率
    private String percent;
    //
    private int lefttime;
    //
    private String giftflag;

    private String washuser;
    // 阅历
    private int yueli;
    // "领取每日奖励"
    private String giftbuttonname;
    // 战斗状态
    private String fightflag;
    //
    private String viewedguide;
    // 达人等级
    private String darenflag;
    private String qzoneflag;
    private String petflag;
    private String qqvipflag;
    private String qgameflag;
    private String update;
    private String bady_update;
    private String robflag;
    private String marsterevent;
    private String expflag;
    private String posnum;
    // 背包商品数量
    private String vitgoods;
    // 帮派等级
    private String factionlvl;
    // 帮派名称
    private String factionname;
    // 帮派id
    private String factionid;

    private String iphone_gift_flag;

    private String havehuoli;
    private String firstback;
    private String show_sms_callback_reward;
    private String kaipingusertype;
    private String InAwardTimeOfGoAway;
    private String devil_inside_flag;
    // 帮派角色1,帮主、2，副帮主、3，护法，4，长老，5，堂主、6，精英、0，帮众
    private String isboss;
    private String birthday_present_popup;
    private String knightfight;
    private String vipinfo;
    private String toolbarinfo;
    private KeyValueEntity marry = new KeyValueEntity();
    private KeyValueEntity shifu= new KeyValueEntity();
    private List<KeyValueEntity> tudi= new ArrayList<>();
    private List<KeyValueEntity> brother= new ArrayList<>();
    private List<WeaponEntity> weaponEntity = new ArrayList<>();
    private List<SkillEntity> skillEntity = new ArrayList<>();
    private List<BadgesEntity> badges = new ArrayList<>();
    private List<StatusEntity> statuses = new ArrayList<>();
    private List<InscInfoEntity> inscInfo = new ArrayList<>();

    public List<InscInfoEntity> getInscInfo() {
        return inscInfo;
    }

    public void setInscInfo(List<InscInfoEntity> inscInfo) {
        this.inscInfo = inscInfo;
    }

    public KeyValueEntity getMarry() {
        return marry;
    }

    public void setMarry(KeyValueEntity marry) {
        this.marry = marry;
    }

    public KeyValueEntity getShifu() {
        return shifu;
    }

    public void setShifu(KeyValueEntity shifu) {
        this.shifu = shifu;
    }

    public List<KeyValueEntity> getTudi() {
        return tudi;
    }

    public void setTudi(List<KeyValueEntity> tudi) {
        this.tudi = tudi;
    }

    public List<KeyValueEntity> getBrother() {
        return brother;
    }

    public void setBrother(List<KeyValueEntity> brother) {
        this.brother = brother;
    }

    public List<WeaponEntity> getWeaponEntity() {
        return weaponEntity;
    }

    public void setWeaponEntity(List<WeaponEntity> weaponEntity) {
        this.weaponEntity = weaponEntity;
    }

    public List<SkillEntity> getSkillEntity() {
        return skillEntity;
    }

    public void setSkillEntity(List<SkillEntity> skillEntity) {
        this.skillEntity = skillEntity;
    }

    public List<StatusEntity> getStatuses() {
        return statuses;
    }

    public void setStatuses(List<StatusEntity> statuses) {
        this.statuses = statuses;
    }

    public List<BadgesEntity> getBadges() {
        return badges;
    }

    public void setBadges(List<BadgesEntity> badges) {
        this.badges = badges;
    }

    public List<WeaponEntity> getWeapon() {
        return weaponEntity;
    }

    public void setWeapon(List<WeaponEntity> weaponEntity) {
        this.weaponEntity = weaponEntity;
    }

    public List<SkillEntity> getSkill() {
        return skillEntity;
    }

    public void setSkill(List<SkillEntity> skillEntity) {
        this.skillEntity = skillEntity;
    }

    // 成功与否
    private boolean result = false;
    private String msg;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPower() {
        return power;
    }

    public int getLevel() {
        return level;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public String getSect() {
        return sect;
    }

    public void setSect(String sect) {
        this.sect = sect;
    }

    public String getSever() {
        return sever;
    }

    public void setSever(String sever) {
        this.sever = sever;
    }

    public String getAuto() {
        return auto;
    }

    public void setAuto(String auto) {
        this.auto = auto;
    }

    public int getLilian() {
        return lilian;
    }

    public int getBeginexp() {
        return beginexp;
    }

    public void setBeginexp(int beginexp) {
        this.beginexp = beginexp;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public int getMaxexp() {
        return maxexp;
    }

    public void setMaxexp(int maxexp) {
        this.maxexp = maxexp;
    }

    public int getBasehp() {
        return basehp;
    }

    public void setBasehp(int basehp) {
        this.basehp = basehp;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getSp() {
        return sp;
    }

    public void setSp(int sp) {
        this.sp = sp;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getBasestrong() {
        return basestrong;
    }

    public void setBasestrong(int basestrong) {
        this.basestrong = basestrong;
    }

    public int getStrong() {
        return strong;
    }

    public void setStrong(int strong) {
        this.strong = strong;
    }

    public int getBaseminjie() {
        return baseminjie;
    }

    public void setBaseminjie(int baseminjie) {
        this.baseminjie = baseminjie;
    }

    public int getMinjie() {
        return minjie;
    }

    public void setMinjie(int minjie) {
        this.minjie = minjie;
    }

    public int getBasespeed() {
        return basespeed;
    }

    public void setBasespeed(int basespeed) {
        this.basespeed = basespeed;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getShowtitle() {
        return showtitle;
    }

    public void setShowtitle(int showtitle) {
        this.showtitle = showtitle;
    }

    public String getShowtitlename() {
        return showtitlename;
    }

    public void setShowtitlename(String showtitlename) {
        this.showtitlename = showtitlename;
    }

    public String getAttrtitle() {
        return attrtitle;
    }

    public void setAttrtitle(String attrtitle) {
        this.attrtitle = attrtitle;
    }

    public String getAttrtitleDesc() {
        return attrtitleDesc;
    }

    public void setAttrtitleDesc(String attrtitleDesc) {
        this.attrtitleDesc = attrtitleDesc;
    }

    public String getCombat() {
        return combat;
    }

    public String getImageid() {
        return imageid;
    }

    public void setImageid(String imageid) {
        this.imageid = imageid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDoudou() {
        return doudou;
    }

    public void setDoudou(int doudou) {
        this.doudou = doudou;
    }

    public int getGooseb() {
        return gooseb;
    }

    public void setGooseb(int gooseb) {
        this.gooseb = gooseb;
    }

    public int getDoubi() {
        return doubi;
    }

    public void setDoubi(int doubi) {
        this.doubi = doubi;
    }

    public String getDayconsumedoudou() {
        return dayconsumedoudou;
    }

    public void setDayconsumedoudou(String dayconsumedoudou) {
        this.dayconsumedoudou = dayconsumedoudou;
    }

    public String getPeroid() {
        return peroid;
    }

    public void setPeroid(String peroid) {
        this.peroid = peroid;
    }

    public String getGround() {
        return ground;
    }

    public void setGround(String ground) {
        this.ground = ground;
    }

    public int getWulinlevel() {
        return wulinlevel;
    }

    public void setWulinlevel(int wulinlevel) {
        this.wulinlevel = wulinlevel;
    }

    public String getJoinground() {
        return joinground;
    }

    public void setJoinground(String joinground) {
        this.joinground = joinground;
    }

    public String getPercent() {
        return percent;
    }

    public void setPercent(String percent) {
        this.percent = percent;
    }

    public int getLefttime() {
        return lefttime;
    }

    public void setLefttime(int lefttime) {
        this.lefttime = lefttime;
    }

    public String getGiftflag() {
        return giftflag;
    }

    public void setGiftflag(String giftflag) {
        this.giftflag = giftflag;
    }

    public String getWashuser() {
        return washuser;
    }

    public void setWashuser(String washuser) {
        this.washuser = washuser;
    }

    public int getYueli() {
        return yueli;
    }

    public void setYueli(int yueli) {
        this.yueli = yueli;
    }

    public String getGiftbuttonname() {
        return giftbuttonname;
    }

    public void setGiftbuttonname(String giftbuttonname) {
        this.giftbuttonname = giftbuttonname;
    }

    public String getFightflag() {
        return fightflag;
    }

    public void setFightflag(String fightflag) {
        this.fightflag = fightflag;
    }

    public String getViewedguide() {
        return viewedguide;
    }

    public void setViewedguide(String viewedguide) {
        this.viewedguide = viewedguide;
    }

    public String getDarenflag() {
        return darenflag;
    }

    public void setDarenflag(String darenflag) {
        this.darenflag = darenflag;
    }

    public String getQzoneflag() {
        return qzoneflag;
    }

    public void setQzoneflag(String qzoneflag) {
        this.qzoneflag = qzoneflag;
    }

    public String getPetflag() {
        return petflag;
    }

    public void setPetflag(String petflag) {
        this.petflag = petflag;
    }

    public String getQqvipflag() {
        return qqvipflag;
    }

    public void setQqvipflag(String qqvipflag) {
        this.qqvipflag = qqvipflag;
    }

    public String getQgameflag() {
        return qgameflag;
    }

    public void setQgameflag(String qgameflag) {
        this.qgameflag = qgameflag;
    }

    public String getUpdate() {
        return update;
    }

    public void setUpdate(String update) {
        this.update = update;
    }

    public String getBady_update() {
        return bady_update;
    }

    public void setBady_update(String bady_update) {
        this.bady_update = bady_update;
    }

    public String getRobflag() {
        return robflag;
    }

    public void setRobflag(String robflag) {
        this.robflag = robflag;
    }

    public String getMarsterevent() {
        return marsterevent;
    }

    public void setMarsterevent(String marsterevent) {
        this.marsterevent = marsterevent;
    }

    public String getExpflag() {
        return expflag;
    }

    public void setExpflag(String expflag) {
        this.expflag = expflag;
    }

    public String getPosnum() {
        return posnum;
    }

    public void setPosnum(String posnum) {
        this.posnum = posnum;
    }

    public String getVitgoods() {
        return vitgoods;
    }

    public void setVitgoods(String vitgoods) {
        this.vitgoods = vitgoods;
    }

    public String getFactionlvl() {
        return factionlvl;
    }

    public void setFactionlvl(String factionlvl) {
        this.factionlvl = factionlvl;
    }

    public String getFactionname() {
        return factionname;
    }

    public void setFactionname(String factionname) {
        this.factionname = factionname;
    }

    public String getFactionid() {
        return factionid;
    }

    public void setFactionid(String factionid) {
        this.factionid = factionid;
    }

    public String getIphone_gift_flag() {
        return iphone_gift_flag;
    }

    public void setIphone_gift_flag(String iphone_gift_flag) {
        this.iphone_gift_flag = iphone_gift_flag;
    }

    public String getHavehuoli() {
        return havehuoli;
    }

    public void setHavehuoli(String havehuoli) {
        this.havehuoli = havehuoli;
    }

    public String getFirstback() {
        return firstback;
    }

    public void setFirstback(String firstback) {
        this.firstback = firstback;
    }

    public String getShow_sms_callback_reward() {
        return show_sms_callback_reward;
    }

    public void setShow_sms_callback_reward(String show_sms_callback_reward) {
        this.show_sms_callback_reward = show_sms_callback_reward;
    }

    public String getKaipingusertype() {
        return kaipingusertype;
    }

    public void setKaipingusertype(String kaipingusertype) {
        this.kaipingusertype = kaipingusertype;
    }

    public String getInAwardTimeOfGoAway() {
        return InAwardTimeOfGoAway;
    }

    public void setInAwardTimeOfGoAway(String inAwardTimeOfGoAway) {
        InAwardTimeOfGoAway = inAwardTimeOfGoAway;
    }

    public String getDevil_inside_flag() {
        return devil_inside_flag;
    }

    public void setDevil_inside_flag(String devil_inside_flag) {
        this.devil_inside_flag = devil_inside_flag;
    }

    public String getIsboss() {
        return isboss;
    }

    public void setIsboss(String isboss) {
        if("1".equals(isboss)){
            this.isboss = "帮主";
        }else if ("2".equals(isboss)){
            this.isboss = "副帮主";
        }else if ("3".equals(isboss)){
            this.isboss = "护法";
        }else if ("4".equals(isboss)){
            this.isboss = "长老";
        }else if ("5".equals(isboss)){
            this.isboss = "堂主";
        }else if ("6".equals(isboss)){
            this.isboss = "精英";
        }else{
            this.isboss = "帮众";
        }
    }

    public String getBirthday_present_popup() {
        return birthday_present_popup;
    }

    public void setBirthday_present_popup(String birthday_present_popup) {
        this.birthday_present_popup = birthday_present_popup;
    }

    public String getKnightfight() {
        return knightfight;
    }

    public void setKnightfight(String knightfight) {
        this.knightfight = knightfight;
    }

    public String getVipinfo() {
        return vipinfo;
    }

    public void setVipinfo(String vipinfo) {
        this.vipinfo = vipinfo;
    }

    public String getToolbarinfo() {
        return toolbarinfo;
    }

    public void setToolbarinfo(String toolbarinfo) {
        this.toolbarinfo = toolbarinfo;
    }

    public boolean isResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }



    public void setLevel(int lilian) {
        this.lilian = lilian;
        this.level = lilian;
    }

    public void setLilian(int lilian) {
        this.lilian = lilian;
        this.level = lilian;
    }


    public void setCombat(String combat) {
        if(combat.contains(".")){
            this.combat = combat;
            this.power = combat;
        }else {
            this.combat = combat.substring(0, combat.length() - 1) + "." + combat.substring(combat.length() - 1);
            this.power = this.combat;
        }
    }
    public void setPower(String combat) {
        this.combat = combat.substring(0, combat.length()-1)+"."+combat.substring(combat.length()-1);
        this.power = this.combat;
    }
}
