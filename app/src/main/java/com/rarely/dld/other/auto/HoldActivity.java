package com.rarely.dld.other.auto;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.rarely.dld.R;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.join.UserCookieEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.UserInfoIt;
import com.rarely.dld.intf.impl.UserInfoImpl;

import com.rarely.dld.util.ToastUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class HoldActivity extends BaseActivity implements View.OnClickListener {
    private UserInfoIt userInfoIt;

    private RadioGroup radioGroup, wuLinGroup, soarGroup, swordsmanGroup, fiendGroup, leaderGroup,
            pilgrimageGroup, chivalryGroup, innGroup, xunxianGroup, shangGroup, jinGroup, wdzwGroup,
            qunxiongGroup, xialvGroup, rewardsGroup, paiqianGroup, kuangGroup,dwGroup,dwLjGroup,
            dwMxzlGroup,dwSyDhGropu,dwSyFhGroup,dwCdsGroup,dwHjmzGroup,dwYabiaoGroup,dwJbNameGroup;
    private Integer type, wuLin, soar, swordsman, fiend, free, leader, libationAll, pilgrimage,
            chivalry, inn, xunxian, shang, jin, wdzw, qunxiong, xialv, rewards, paiqian, kuang,
            dw, dwLj,dwMxzl,dwSyDh,dwSyFh,dwCds,dwHjmz,dwYabiao,dwJbName;
    private TextView vipTime;
    private String vipTimeStr, libation, shangsail, shangbuy, exchange_shop, paiqian_xia,factionId,
            dw_sy_open,dw_lilian,dw_huanjing,dw_gf,dw_sy_ceng,dw_jb_power;
    private EditText libationText, shangsailText, shangbuyText, exchange_shopText, paiqian_xiaText,
            dw_sy_openText,dw_sy_cengText,dw_lilianText,dw_huanjingText,dw_jb_powerText,dw_gfText;
    private CheckBox libationAllTemp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hold);
        setupActionBar();
        userInfoIt = new UserInfoImpl();
        libationText = findViewById(R.id.libation);
        vipTime = findViewById(R.id.vip_time);
        radioGroup = findViewById(R.id.radio_wd_group);
        findViewById(R.id.wd_dong).setOnClickListener(view -> type = 1);
        findViewById(R.id.wd_nan).setOnClickListener(view -> type = 2);
        findViewById(R.id.wd_xi).setOnClickListener(view -> type = 3);
        findViewById(R.id.wd_bei).setOnClickListener(view -> type = 4);
        findViewById(R.id.wd_none).setOnClickListener(view -> type = 0);
        wuLinGroup = findViewById(R.id.radio_wl_group);
        findViewById(R.id.wu_lin_computer).setOnClickListener(view -> wuLin = 1);
        findViewById(R.id.wu_lin_phone).setOnClickListener(view -> wuLin = 2);
        findViewById(R.id.wu_lin_none).setOnClickListener(view -> wuLin = 0);
        soarGroup = findViewById(R.id.radio_fs_group);
        findViewById(R.id.soar_ranked).setOnClickListener(view -> soar = 1);
        findViewById(R.id.soar_normal).setOnClickListener(view -> soar = 2);
        findViewById(R.id.soar_ranked_normal).setOnClickListener(view -> soar = 3);
        findViewById(R.id.soar_none).setOnClickListener(view -> soar = 0);
        swordsmanGroup = findViewById(R.id.radio_qx_group);
        findViewById(R.id.swordsman_yes).setOnClickListener(view -> swordsman = 1);
        findViewById(R.id.swordsman_no).setOnClickListener(view -> swordsman = 0);
        fiendGroup = findViewById(R.id.radio_xs_group);
        findViewById(R.id.fiend_yes).setOnClickListener(view -> fiend = 1);
        findViewById(R.id.fiend_no).setOnClickListener(view -> fiend = 0);
        leaderGroup = findViewById(R.id.radio_mz_group);
        findViewById(R.id.leader_1).setOnClickListener(view -> leader = 1);
        findViewById(R.id.leader_2).setOnClickListener(view -> leader = 2);
        findViewById(R.id.leader_3).setOnClickListener(view -> leader = 3);
        findViewById(R.id.leader_0).setOnClickListener(view -> leader = 0);

        pilgrimageGroup = findViewById(R.id.radio_pilgrimage);
        findViewById(R.id.radio_pilgrimage_yes).setOnClickListener(view -> pilgrimage = 1);
        findViewById(R.id.radio_pilgrimage_no).setOnClickListener(view -> pilgrimage = 0);
        chivalryGroup = findViewById(R.id.radio_chivalry);
        findViewById(R.id.radio_chivalry_yes).setOnClickListener(view -> chivalry = 1);
        findViewById(R.id.radio_chivalry_no).setOnClickListener(view -> chivalry = 0);
        innGroup = findViewById(R.id.radio_inn);
        findViewById(R.id.radio_inn_yes).setOnClickListener(view -> inn = 1);
        findViewById(R.id.radio_inn_no).setOnClickListener(view -> inn = 0);
        xunxianGroup = findViewById(R.id.radio_xunxian);
        findViewById(R.id.radio_xunxian_1).setOnClickListener(view -> xunxian = 1);
        findViewById(R.id.radio_xunxian_2).setOnClickListener(view -> xunxian = 2);
        findViewById(R.id.radio_xunxian_3).setOnClickListener(view -> xunxian = 3);
        findViewById(R.id.radio_xunxian_0).setOnClickListener(view -> xunxian = 0);
        shangGroup = findViewById(R.id.radio_shang);
        findViewById(R.id.radio_shang_yes).setOnClickListener(view -> shang = 1);
        findViewById(R.id.radio_shang_no).setOnClickListener(view -> shang = 0);
        jinGroup = findViewById(R.id.radio_jin);
        findViewById(R.id.radio_jin_yes).setOnClickListener(view -> jin = 1);
        findViewById(R.id.radio_jin_no).setOnClickListener(view -> jin = 0);
        wdzwGroup = findViewById(R.id.radio_wdzw);
        findViewById(R.id.radio_wdzw_1).setOnClickListener(view -> wdzw = 1);
        findViewById(R.id.radio_wdzw_2).setOnClickListener(view -> wdzw = 2);
        findViewById(R.id.radio_wdzw_0).setOnClickListener(view -> wdzw = 0);

        qunxiongGroup = findViewById(R.id.radio_qunxiong);
        findViewById(R.id.radio_qunxiong_1).setOnClickListener(view -> qunxiong = 1);
        findViewById(R.id.radio_qunxiong_0).setOnClickListener(view -> qunxiong = 0);
        xialvGroup = findViewById(R.id.radio_xialv);
        findViewById(R.id.radio_xialv_1).setOnClickListener(view -> xialv = 1);
        findViewById(R.id.radio_xialv_0).setOnClickListener(view -> xialv = 0);

        rewardsGroup = findViewById(R.id.radio_rewards);
        findViewById(R.id.radio_rewards_1).setOnClickListener(view -> rewards = 1);
        findViewById(R.id.radio_rewards_0).setOnClickListener(view -> rewards = 0);

        paiqianGroup = findViewById(R.id.radio_paiqian);
        findViewById(R.id.radio_paiqian_1).setOnClickListener(view -> paiqian = 1);
        findViewById(R.id.radio_paiqian_2).setOnClickListener(view -> paiqian = 2);
        findViewById(R.id.radio_paiqian_3).setOnClickListener(view -> paiqian = 3);
        findViewById(R.id.radio_paiqian_0).setOnClickListener(view -> paiqian = 0);

        kuangGroup = findViewById(R.id.radio_kuang);
        findViewById(R.id.radio_kuang_1).setOnClickListener(view -> kuang = 1);
        findViewById(R.id.radio_kuang_0).setOnClickListener(view -> kuang = 0);

//        ,dwGroup,dwLjGroup,
//            dwMxzlGroup,dwSyDhGropu,dwSyFhGroup,dwCdsGroup,dwHjmzGroup,dwYabiaoGroup,dwJbNameGroup;
        dwGroup = findViewById(R.id.radio_dw);
        findViewById(R.id.radio_dw_yes).setOnClickListener(view-> dw = 1);
        findViewById(R.id.radio_dw_no).setOnClickListener(view-> dw = 0);

        dwLjGroup = findViewById(R.id.radio_dw_lj);
        findViewById(R.id.radio_dw_lj_yes).setOnClickListener(view-> dwLj = 1);
        findViewById(R.id.radio_dw_lj_no).setOnClickListener(view-> dwLj = 0);

        dwMxzlGroup = findViewById(R.id.radio_dw_mxzl);
        findViewById(R.id.radio_dw_mxzl_1).setOnClickListener(view-> dwMxzl = 1);
        findViewById(R.id.radio_dw_mxzl_2).setOnClickListener(view-> dwMxzl = 2);
        findViewById(R.id.radio_dw_mxzl_0).setOnClickListener(view-> dwMxzl = 0);

        dwSyDhGropu = findViewById(R.id.radio_dw_sy_dh);
        findViewById(R.id.radio_dw_sy_dh_1).setOnClickListener(view-> dwSyDh = 1);
        findViewById(R.id.radio_dw_sy_dh_2).setOnClickListener(view-> dwSyDh = 2);
        findViewById(R.id.radio_dw_sy_dh_0).setOnClickListener(view-> dwSyDh = 0);

        dwSyFhGroup = findViewById(R.id.radio_dw_sy_fh);
        findViewById(R.id.radio_dw_sy_fh_yes).setOnClickListener(view-> dwSyFh = 1);
        findViewById(R.id.radio_dw_sy_fh_no).setOnClickListener(view-> dwSyFh = 0);

        dwCdsGroup = findViewById(R.id.radio_dw_cds);
        findViewById(R.id.radio_dw_cds_yes).setOnClickListener(view-> dwCds = 1);
        findViewById(R.id.radio_dw_cds_no).setOnClickListener(view-> dwCds = 0);

        dwHjmzGroup = findViewById(R.id.radio_dw_hjmz);
        findViewById(R.id.radio_dw_hjmz_1).setOnClickListener(view-> dwHjmz = 1);
        findViewById(R.id.radio_dw_hjmz_2).setOnClickListener(view-> dwHjmz = 2);
        findViewById(R.id.radio_dw_hjmz_0).setOnClickListener(view-> dwHjmz = 0);

        dwYabiaoGroup = findViewById(R.id.radio_dw_yabiao);
        findViewById(R.id.radio_dw_yabiao_1).setOnClickListener(view-> dwYabiao = 1);
        findViewById(R.id.radio_dw_yabiao_2).setOnClickListener(view-> dwYabiao = 2);
        findViewById(R.id.radio_dw_yabiao_3).setOnClickListener(view-> dwYabiao = 3);
        findViewById(R.id.radio_dw_yabiao_4).setOnClickListener(view-> dwYabiao = 4);
        findViewById(R.id.radio_dw_yabiao_0).setOnClickListener(view-> dwYabiao = 0);

        dwJbNameGroup = findViewById(R.id.radio_dw_jb_name);
        findViewById(R.id.radio_dw_jb_name_0).setOnClickListener(view-> dwJbName = 0);
        findViewById(R.id.radio_dw_jb_name_1).setOnClickListener(view-> dwJbName = 1);
        findViewById(R.id.radio_dw_jb_name_2).setOnClickListener(view-> dwJbName = 2);
        findViewById(R.id.radio_dw_jb_name_3).setOnClickListener(view-> dwJbName = 3);


        shangsailText = findViewById(R.id.shangsail);
        shangbuyText = findViewById(R.id.shangbuy);
        exchange_shopText = findViewById(R.id.exchange_shop);
        paiqian_xiaText = findViewById(R.id.paiqian_xia);

        dw_sy_openText = findViewById(R.id.dw_sy_open);
        dw_sy_cengText = findViewById(R.id.dw_sy_ceng);
        dw_lilianText = findViewById(R.id.dw_lilian);
        dw_huanjingText = findViewById(R.id.dw_huanjing);
        dw_jb_powerText = findViewById(R.id.dw_jb_power);
        dw_gfText = findViewById(R.id.dw_gf);

        findViewById(R.id.btn_auto_log).setOnClickListener((View view)->{
            startActivity(new Intent(HoldActivity.this, AutoLogActivity.class));
        });

        libationAllTemp = findViewById(R.id.libation_all);
        libationAllTemp.setOnCheckedChangeListener((buttonView, isChecked) -> {
            libationAll = isChecked ? 1 : 0;
        });

        findViewById(R.id.save).setOnClickListener(this);
        initMyHoldLogin();
        setInstructions();
    }

    private void setInstructions() {
        TextView in = findViewById(R.id.instructions);
        StringBuilder ins = new StringBuilder();
        ins.append("<br/>云端执行说明：<br/>" +
                "1，三级问鼎--->云端监听，无问鼎就抢三级<br/>" +
                "2，飞升报名--->无玄铁匹配是玄铁令不足报匹配<br/>" +
                "3，每日奖励--->每日斗币天书传功符<br/>" +
                "4，侠客行任务--->优先执行设置的，如无刷新次数，则全部执行，不挑任务可输入all，为空则不执行派遣任务<br/>" +
                "5，商会交易--->帮派商会交易会所，输入想要卖出换银币的物品,如 悟性丹10=黄金卷轴 ，数量可不填<br/>" +
                "6，商会兑换--->帮派商会兑换商店，输入想买入的物品，如 泯灭黑炎=还童卷轴<br/>" +
                "7，周一五困--->帮派矿洞周一打五层困难模式，六点开始打，如果打过一次，就会等领完奖励再打下一次，不需要早起了<br/>" +
                "8，登录商店--->限时任务登录商店可兑换 黄金卷轴、神兵原石 等物品，只可选其一填写<br/>" +
                "9，代玩--->开启才会执行代玩以下的任务<br/>" +
                "10，代玩时间--->分钟数必须是 0/10/20/30/40/50，例如输入17:35则不执行<br/>" +
                "11，劫镖--->配置完劫镖名称和战力之后可以在劫镖页面执行云劫镖");
        in.setText(Html.fromHtml(ins.toString(), Html.FROM_HTML_MODE_COMPACT));
    }

    private void initMyHoldLogin() {
        try {
            userInfoIt.saveUserInfo(new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    if (obj.isSuccess()) {
                        UserCookieEntity userCookieEntity = (UserCookieEntity) obj.getData();
                        if (userCookieEntity != null && userCookieEntity.getWending() != null) {
                            type = userCookieEntity.getWending();
                            wuLin = userCookieEntity.getWulin();
                            soar = userCookieEntity.getFeisheng();
                            swordsman = userCookieEntity.getQunxia();
                            fiend = userCookieEntity.getXie();
                            vipTimeStr = userCookieEntity.getVipTime();
                            free = userCookieEntity.getFree();
                            factionId = userCookieEntity.getFactionId();
                            leader = userCookieEntity.getMengzhu();
                            libation = userCookieEntity.getLibation();
                            libationAll = userCookieEntity.getLibationAll();

                            pilgrimage = userCookieEntity.getPilgrimage();
                            chivalry = userCookieEntity.getChivalry();
                            inn = userCookieEntity.getInn();
                            xunxian = userCookieEntity.getXunxian();
                            shang = userCookieEntity.getShang();
                            shangsail = userCookieEntity.getShangsail();
                            shangbuy = userCookieEntity.getShangbuy();
                            jin = userCookieEntity.getJin();

                            wdzw = userCookieEntity.getWdzw();
                            qunxiong = userCookieEntity.getQunxiong();
                            xialv = userCookieEntity.getXialv();
                            rewards = userCookieEntity.getRewards();
                            paiqian = userCookieEntity.getPaiqian();
                            paiqian_xia = userCookieEntity.getPaiqianXia();
                            kuang = userCookieEntity.getKuang();
                            exchange_shop = userCookieEntity.getExchangeShop();

//                            dw, dwLj,dwMxzl,dwSyDh,dwSyFh,dwCds,dwHjmz,dwYabiao,dwJbName;
                            dw = userCookieEntity.getDw();
                            dwLj = userCookieEntity.getDwLj();
                            dwMxzl = userCookieEntity.getDwMxzl();
                            dwSyDh = userCookieEntity.getDwSyDh();
                            dwSyFh = userCookieEntity.getDwSyFh();
                            dwCds = userCookieEntity.getDwCds();
                            dwHjmz = userCookieEntity.getDwHjmz();
                            dwYabiao = userCookieEntity.getDwYabiao();
                            dwJbName = userCookieEntity.getDwJbName();
//                            dw_sy_open,dw_sy_ceng,dw_lilian,dw_huanjing,dw_jb_power,dw_gf
                            dw_sy_open = userCookieEntity.getDwSyOpen();
                            dw_sy_ceng = null == userCookieEntity.getDwSyCeng()?"":userCookieEntity.getDwSyCeng().toString();
                            dw_lilian = userCookieEntity.getDwLilian();
                            dw_huanjing = userCookieEntity.getDwHuanjing();
                            dw_jb_power = null == userCookieEntity.getDwJbPower()?"":userCookieEntity.getDwJbPower().toString();
                            dw_gf = userCookieEntity.getDwGf();


                            runOnUiThread(() -> {
                                updateVipTime(free, factionId, vipTimeStr);
                                // 献酒
                                libationText.setText(libation);
                                // 商会交易
                                shangsailText.setText(shangsail);
                                // 兑换商店
                                shangbuyText.setText(shangbuy);
                                // 群侠派遣
                                paiqian_xiaText.setText(paiqian_xia);
                                // 登录商店兑换
                                exchange_shopText.setText(exchange_shop);

                                dw_sy_openText.setText(dw_sy_open);
                                if (!"0".equals(dw_sy_ceng)) {
                                    dw_sy_cengText.setText(dw_sy_ceng);
                                }
                                if (!"0".equals(dw_jb_power)) {
                                    dw_jb_powerText.setText(dw_jb_power);
                                }
                                dw_lilianText.setText(dw_lilian);
                                dw_huanjingText.setText(dw_huanjing);
                                dw_gfText.setText(dw_gf);


                                // 献酒全部
                                libationAllTemp.setChecked(libationAll == 1);
                                // 问鼎 1:东，2：南，3：西，4：北
                                switch (type) {
                                    case 1:
                                        radioGroup.check(R.id.wd_dong);
                                        break;
                                    case 2:
                                        radioGroup.check(R.id.wd_nan);
                                        break;
                                    case 3:
                                        radioGroup.check(R.id.wd_xi);
                                        break;
                                    case 4:
                                        radioGroup.check(R.id.wd_bei);
                                        break;
                                    default:
                                        radioGroup.check(R.id.wd_none);
                                        break;
                                }
                                // 武林报名
                                switch (wuLin) {
                                    case 1:
                                        wuLinGroup.check(R.id.wu_lin_computer);
                                        break;
                                    case 2:
                                        wuLinGroup.check(R.id.wu_lin_phone);
                                        break;
                                    default:
                                        wuLinGroup.check(R.id.wu_lin_none);
                                        break;
                                }
                                // 飞升报名
                                switch (soar) {
                                    case 1:
                                        soarGroup.check(R.id.soar_ranked);
                                        break;
                                    case 2:
                                        soarGroup.check(R.id.soar_normal);
                                        break;
                                    case 3:
                                        soarGroup.check(R.id.soar_ranked_normal);
                                        break;
                                    default:
                                        soarGroup.check(R.id.soar_none);
                                        break;
                                }
                                // 群侠报名
                                switch (swordsman) {
                                    case 1:
                                        swordsmanGroup.check(R.id.swordsman_yes);
                                        break;
                                    default:
                                        swordsmanGroup.check(R.id.swordsman_no);
                                        break;
                                }
                                // 邪神秘宝监听
                                switch (fiend) {
                                    case 1:
                                        fiendGroup.check(R.id.fiend_yes);
                                        break;
                                    default:
                                        fiendGroup.check(R.id.fiend_no);
                                        break;
                                }
                                // 武林盟主报名
                                switch (leader) {
                                    case 1:
                                        leaderGroup.check(R.id.leader_1);
                                        break;
                                    case 2:
                                        leaderGroup.check(R.id.leader_2);
                                        break;
                                    case 3:
                                        leaderGroup.check(R.id.leader_3);
                                        break;
                                    default:
                                        leaderGroup.check(R.id.leader_0);
                                        break;
                                }
                                // 帮派巡礼
                                switch (pilgrimage) {
                                    case 1:
                                        pilgrimageGroup.check(R.id.radio_pilgrimage_yes);
                                        break;
                                    default:
                                        pilgrimageGroup.check(R.id.radio_pilgrimage_no);
                                }
                                // 侠客行领奖
                                switch (chivalry) {
                                    case 1:
                                        chivalryGroup.check(R.id.radio_chivalry_yes);
                                        break;
                                    default:
                                        chivalryGroup.check(R.id.radio_chivalry_no);
                                        break;
                                }
                                // 侠士客栈领奖
                                switch (inn) {
                                    case 1:
                                        innGroup.check(R.id.radio_inn_yes);
                                        break;
                                    default:
                                        innGroup.check(R.id.radio_inn_no);
                                        break;
                                }
                                // 寻仙
                                switch (xunxian) {
                                    case 1:
                                        xunxianGroup.check(R.id.radio_xunxian_1);
                                        break;
                                    case 2:
                                        xunxianGroup.check(R.id.radio_xunxian_2);
                                        break;
                                    case 3:
                                        xunxianGroup.check(R.id.radio_xunxian_3);
                                        break;
                                    default:
                                        xunxianGroup.check(R.id.radio_xunxian_0);
                                        break;
                                }
                                // 帮派商会领奖
                                switch (shang) {
                                    case 1:
                                        shangGroup.check(R.id.radio_shang_yes);
                                        break;
                                    default:
                                        shangGroup.check(R.id.radio_shang_no);
                                        break;
                                }
                                // 砸金蛋
                                switch (jin) {
                                    case 1:
                                        jinGroup.check(R.id.radio_jin_yes);
                                        break;
                                    default:
                                        jinGroup.check(R.id.radio_jin_no);
                                        break;
                                }
                                // 问鼎助威
                                switch (wdzw) {
                                    case 1:
                                        wdzwGroup.check(R.id.radio_wdzw_1);
                                        break;
                                    case 2:
                                        wdzwGroup.check(R.id.radio_wdzw_2);
                                        break;
                                    default:
                                        wdzwGroup.check(R.id.radio_wdzw_0);
                                        break;
                                }
                                // 群雄逐鹿报名
                                switch (qunxiong) {
                                    case 1:
                                        qunxiongGroup.check(R.id.radio_qunxiong_1);
                                        break;
                                    default:
                                        qunxiongGroup.check(R.id.radio_qunxiong_0);
                                        break;
                                }
                                // 侠侣报名
                                switch (xialv) {
                                    case 1:
                                        xialvGroup.check(R.id.radio_xialv_1);
                                        break;
                                    default:
                                        xialvGroup.check(R.id.radio_xialv_0);
                                        break;
                                }
                                // 每日领奖
                                switch (rewards) {
                                    case 1:
                                        rewardsGroup.check(R.id.radio_rewards_1);
                                        break;
                                    default:
                                        rewardsGroup.check(R.id.radio_rewards_0);
                                        break;
                                }
                                // 佣兵派遣
                                switch (paiqian) {
                                    case 1:
                                        paiqianGroup.check(R.id.radio_paiqian_1);
                                        break;
                                    case 2:
                                        paiqianGroup.check(R.id.radio_paiqian_2);
                                        break;
                                    case 3:
                                        paiqianGroup.check(R.id.radio_paiqian_3);
                                        break;
                                    default:
                                        paiqianGroup.check(R.id.radio_paiqian_0);
                                        break;
                                }
                                // 周一矿洞
                                switch (kuang) {
                                    case 1:
                                        kuangGroup.check(R.id.radio_kuang_1);
                                        break;
                                    default:
                                        kuangGroup.check(R.id.radio_kuang_0);
                                        break;
                                }
//                                dw, dwLj,dwMxzl,dwSyDh,dwSyFh,dwCds,dwHjmz,dwYabiao,dwJbName
                                switch (dw){
                                    case 1:
                                        dwGroup.check(R.id.radio_dw_yes);
                                        break;
                                    default:
                                        dwGroup.check(R.id.radio_dw_no);
                                        break;
                                }
                                switch (dwLj){
                                    case 1:
                                        dwLjGroup.check(R.id.radio_dw_lj_yes);
                                        break;
                                    default:
                                        dwLjGroup.check(R.id.radio_dw_lj_no);
                                        break;
                                }
                                switch (dwMxzl){
                                    case 1:
                                        dwMxzlGroup.check(R.id.radio_dw_mxzl_1);
                                        break;
                                    case 2:
                                        dwMxzlGroup.check(R.id.radio_dw_mxzl_2);
                                        break;
                                    default:
                                        dwMxzlGroup.check(R.id.radio_dw_mxzl_0);
                                        break;
                                }
                                switch (dwSyDh){
                                    case 1:
                                        dwSyDhGropu.check(R.id.radio_dw_sy_dh_1);
                                        break;
                                    case 2:
                                        dwSyDhGropu.check(R.id.radio_dw_sy_dh_2);
                                        break;
                                    default:
                                        dwSyDhGropu.check(R.id.radio_dw_sy_dh_0);
                                        break;
                                }
                                switch (dwSyFh){
                                    case 1:
                                        dwSyFhGroup.check(R.id.radio_dw_sy_fh_yes);
                                        break;
                                    default:
                                        dwSyFhGroup.check(R.id.radio_dw_sy_fh_no);
                                        break;
                                }
                                switch (dwCds){
                                    case 1:
                                        dwCdsGroup.check(R.id.radio_dw_cds_yes);
                                        break;
                                    default:
                                        dwCdsGroup.check(R.id.radio_dw_cds_no);
                                        break;
                                }
                                switch (dwHjmz){
                                    case 1:
                                        dwHjmzGroup.check(R.id.radio_dw_hjmz_1);
                                        break;
                                    case 2:
                                        dwHjmzGroup.check(R.id.radio_dw_hjmz_2);
                                        break;
                                    default:
                                        dwHjmzGroup.check(R.id.radio_dw_hjmz_0);
                                        break;
                                }
                                switch (dwYabiao){
                                    case 1:
                                        dwYabiaoGroup.check(R.id.radio_dw_yabiao_1);
                                        break;
                                    case 2:
                                        dwYabiaoGroup.check(R.id.radio_dw_yabiao_2);
                                        break;
                                    case 3:
                                        dwYabiaoGroup.check(R.id.radio_dw_yabiao_3);
                                        break;
                                    case 4:
                                        dwYabiaoGroup.check(R.id.radio_dw_yabiao_4);
                                        break;
                                    default:
                                        dwYabiaoGroup.check(R.id.radio_dw_yabiao_0);
                                        break;
                                }
                                switch (dwJbName){
                                    case 1:
                                        dwJbNameGroup.check(R.id.radio_dw_jb_name_1);
                                        break;
                                    case 2:
                                        dwJbNameGroup.check(R.id.radio_dw_jb_name_2);
                                        break;
                                    case 3:
                                        dwJbNameGroup.check(R.id.radio_dw_jb_name_3);
                                        break;
                                    default:
                                        dwJbNameGroup.check(R.id.radio_dw_jb_name_0);
                                        break;
                                }
                            });
                        }
                    } else {
                        show(obj.getMsg());
                    }
                }

                @Override
                public void onFailure(ResultEntity obj) {
                    show(obj.getMsg());
                }
            });
        } catch (Exception e) {
            show("网络异常:" + e.getMessage());
        }
    }

    private void updateVipTime(Integer free,String factionId, String vipTimeStr) {
        vipTime.setTextColor(Color.RED);
        if ("28888".equals(factionId)) {
            vipTime.setText("难得学院专属");
        } else if (free == 9) {
            vipTime.setText("VIP专属");
        } else {
            String text = "本软件仅难得学院(28888)使用，您的设置将不会执行";
            if (!"".equals(vipTimeStr)) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = simpleDateFormat.parse(vipTimeStr);
                    if (date.getTime() > new Date().getTime()) {
                        text = "到期时间：" + vipTimeStr;
                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
            vipTime.setText(text);
        }
    }

    private void saveMyHoldInfo() {
        UserCookieEntity userCookieEntity = new UserCookieEntity();
        userCookieEntity.setWending(type);
        userCookieEntity.setWulin(wuLin);
        userCookieEntity.setFeisheng(soar);
        userCookieEntity.setQunxia(swordsman);
        userCookieEntity.setXie(fiend);
        userCookieEntity.setMengzhu(leader);
        userCookieEntity.setLibationAll(libationAll);
        userCookieEntity.setLibation(libationText.getText().toString());
        userCookieEntity.setJin(jin);
        userCookieEntity.setShang(shang);
        userCookieEntity.setShangsail(shangsailText.getText().toString());
        userCookieEntity.setShangbuy(shangbuyText.getText().toString());
        userCookieEntity.setPilgrimage(pilgrimage);
        userCookieEntity.setChivalry(chivalry);
        userCookieEntity.setInn(inn);
        userCookieEntity.setXunxian(xunxian);

        userCookieEntity.setWdzw(wdzw);
        userCookieEntity.setQunxiong(qunxiong);
        userCookieEntity.setXialv(xialv);
        userCookieEntity.setRewards(rewards);
        userCookieEntity.setPaiqian(paiqian);
        userCookieEntity.setKuang(kuang);
        userCookieEntity.setPaiqianXia(paiqian_xiaText.getText().toString());
        userCookieEntity.setExchangeShop(exchange_shopText.getText().toString());

        userCookieEntity.setDw(dw);
        userCookieEntity.setDwLj(dwLj);
        userCookieEntity.setDwMxzl(dwMxzl);
        userCookieEntity.setDwSyDh(dwSyDh);
        userCookieEntity.setDwSyFh(dwSyFh);
        userCookieEntity.setDwCds(dwCds);
        userCookieEntity.setDwHjmz(dwHjmz);
        userCookieEntity.setDwYabiao(dwYabiao);
        userCookieEntity.setDwJbName(dwJbName);
        try {
            userCookieEntity.setDwSyCeng(Integer.valueOf(dw_sy_cengText.getText().toString()));
        }catch (Exception e){
            userCookieEntity.setDwSyCeng(0);
        }
        try {
            userCookieEntity.setDwJbPower(Integer.valueOf(dw_jb_powerText.getText().toString()));
        }catch (Exception e){
            userCookieEntity.setDwJbPower(0);
        }

        userCookieEntity.setDwSyOpen(dw_sy_openText.getText().toString());
        userCookieEntity.setDwLilian(dw_lilianText.getText().toString());
        userCookieEntity.setDwHuanjing(dw_huanjingText.getText().toString());
        userCookieEntity.setDwGf(dw_gfText.getText().toString());

        try {
            userInfoIt.saveWendingData(userCookieEntity, new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    if (obj.isSuccess()) {
                        show(obj.getMsg());
                    }
                }

                @Override
                public void onFailure(ResultEntity obj) {
                    show(obj.getMsg());
                }
            });
        } catch (Exception e) {
            show("网络异常:" + e.getMessage());
        }
    }

    private void show(String msg) {
        runOnUiThread(() -> {
            ToastUtils.show(HoldActivity.this, msg);
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.save:
                saveMyHoldInfo();
                break;
        }
    }
}