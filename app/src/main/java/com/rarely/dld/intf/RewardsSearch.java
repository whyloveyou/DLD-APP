package com.rarely.dld.intf;

import com.rarely.dld.interceptor.MyCallBack;

public interface RewardsSearch {
 // 每日奖励
     void dailyAward(MyCallBack callBack);
     // 传功符奖励
     void dailyOperator(MyCallBack callBack);
     // 达人奖励
     void dailyTalent(MyCallBack callBack);
     // 无字天书礼包
     void dailyNoBooks(MyCallBack callBack);
     // 生日礼包
     void birthday(MyCallBack callBack);
     // 生日祝福大礼包
     void birthdayWish(MyCallBack callBack);
     // 报名电脑武林
     void qsinginwl(MyCallBack callBack);

}
