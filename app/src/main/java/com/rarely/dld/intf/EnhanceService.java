package com.rarely.dld.intf;

import com.rarely.dld.interceptor.MyCallBack;

public interface EnhanceService {
    // 获取背包力的东西
    void getBackpackInfoList(MyCallBack callBack);
    // 神装
     void getGodInfoList(MyCallBack callBack);
     void getShopInfoList(Integer type,MyCallBack callBack);
     void getShopAthleticsList(MyCallBack callBack);
     void toUpMaxiCostume(String lastUrl,MyCallBack callBack);
     void toUpMaxiCostumeSkill(String lastUrl,MyCallBack callBack);
     // 竞技场
     void toExchangeArena(String lastUrl,MyCallBack callBack);
     // 其他的
     void toExchangeArenaOther(String lastUrl,MyCallBack callBack);
     void toAutoOpenClose(String lastUrl,MyCallBack callBack);
     void toSel(String lastUrl,MyCallBack callBack);


    void getZhuanJingInfoList(MyCallBack callBack);
}
