package com.rarely.dld.emun;

import java.util.Arrays;
import java.util.List;

public class DisableUrl {
    private DisableUrl() {
    }

    protected static final String[] urlsExp = {
            // 领取经验
            "zapp_uin=&B_UID=0&sid=&channel=0&g_ut=1&cmd=exp",
            // 乐斗好友
            "zapp_uin=&sid=&channel=0&g_ut=1&cmd=fight&B_UID=",
            // 一键完成任务
            "zapp_uin=&B_UID=0&sid=&channel=0&g_ut=1&cmd=task&sub=7",
    };

    protected static List<UrlAndText> urlsMoney = Arrays.asList(
            //帮派商会刷新
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=fac_corp&op=11", ""),
            // 帮派商会兑换刷新
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=fac_corp&op=12", ""),
            // 踢馆
            new UrlAndText("zapp_uin=&B_UID=0&sid=&channel=0&g_ut=1&cmd=facchallenge&subtype=5", ""),
            new UrlAndText("zapp_uin=&B_UID=0&sid=&channel=0&g_ut=1&cmd=facchallenge&subtype=6", ""),
            // 派遣刷新
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=missionassign&subtype=3", "本次消耗：50斗豆"),
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=missionassign&subtype=4&mission_id=", "加速完成"),
            // 刷新寻访
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=immortals&op=viewconfirm", "刷新寻访（200斗豆/次）"),
            // 深渊秘宝
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=newAct&subtype=175&op=1&type=1&times=1", "<a href=\"//dld.qzapp.z.qq.com/qpet/cgi-bin/phonepk?zapp_uin=&amp;sid=&amp;channel=0&amp;g_ut=1&amp;cmd=newAct&amp;subtype=175&amp;op=1&amp;type=1&amp;times=1\">抽奖一次</a>"),
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=newAct&subtype=175&op=1&type=1&times=10", "<a href=\"//dld.qzapp.z.qq.com/qpet/cgi-bin/phonepk?zapp_uin=&amp;sid=&amp;channel=0&amp;g_ut=1&amp;cmd=newAct&amp;subtype=175&amp;op=1&amp;type=1&amp;times=10\">抽奖十次</a>"),
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=newAct&subtype=175&op=1&type=2&times=1", "<a href=\"//dld.qzapp.z.qq.com/qpet/cgi-bin/phonepk?zapp_uin=&amp;sid=&amp;channel=0&amp;g_ut=1&amp;cmd=newAct&amp;subtype=175&amp;op=1&amp;type=2&amp;times=1\">抽奖一次</a>"),
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=newAct&subtype=175&op=1&type=2&times=10", "<a href=\"//dld.qzapp.z.qq.com/qpet/cgi-bin/phonepk?zapp_uin=&amp;sid=&amp;channel=0&amp;g_ut=1&amp;cmd=newAct&amp;subtype=175&amp;op=1&amp;type=2&amp;times=10\">抽奖十次</a>"),
            // 侠客行
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=knight_island&op=refreshmission&pos=", "今日免费刷新剩余：0次（60斗豆）"),
//            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=knight_island&op=refreshmission&pos=1", "今日免费刷新剩余：0次（60斗豆）"),
//            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=knight_island&op=refreshmission&pos=2", "今日免费刷新剩余：0次（60斗豆）"),

            // 乐斗驿站
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=newAct&subtype=167&op=1", "<a href=\"//dld.qzapp.z.qq.com/qpet/cgi-bin/phonepk?zapp_uin=&amp;sid=&amp;channel=0&amp;g_ut=1&amp;cmd=newAct&amp;subtype=167&amp;op=1\">重抽折扣</a>"),
            // 刷新镖
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=cargo&op=8", "刷新押镖（消耗100斗豆）"),
            // 召唤盛秋月，待商榷是否弹框
            new UrlAndText("zapp_uin=&sid=&channel=0&g_ut=1&cmd=cargo&op=9", "召唤盛秋月（消耗1000斗豆）")

//          new UrlAndText("",""),
//          new UrlAndText("",""),
//          new UrlAndText("",""),
//          new UrlAndText("",""),
//          new UrlAndText("",""),
//          new UrlAndText("",""),
//          new UrlAndText("",""),
//          new UrlAndText("","")

    );


    public static boolean isDisableExp(String url) {
        for (String s : urlsExp) {
            if (url.contains(s)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isDisableMoney(String context, String url) {
        if (null != context && !"".equals(context)) {
            for (UrlAndText urlAndText : urlsMoney) {
                if (context.contains(urlAndText.getText()) && url.contains(urlAndText.getUrl())) {
                    return true;
                }
            }
        }
        return false;
    }

    static class UrlAndText {
        private String url;
        private String text;

        public UrlAndText(String url, String text) {
            this.url = url;
            this.text = text;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}
