package com.rarely.dld.intf;

import com.rarely.dld.interceptor.BaseInfoCallBack;
import com.rarely.dld.interceptor.MyCallBack;

public interface BaseInfoSearch {

     void addUser(String qq, MyCallBack callBack);
     void deleteUser(String qq, MyCallBack callBack);
     void getBaseStatus(String qq, MyCallBack callBack);
     void getMercenary(String qq, MyCallBack callBack);
     void getWeaponFuShi(String type, MyCallBack callBack);
     void getBaseCombat(String qq, MyCallBack callBack);
    // 获取劫镖信息
     void getBaseInfoForHijacker(String qq);
     // 获取基本信息
     void getBaseInfo(String qq, BaseInfoCallBack callBack);
     void getPureEssence(String qq, MyCallBack callBack);

     void getLandGrab(String id,MyCallBack callBack);
     void getLandGrabPrize(MyCallBack callBack);
     void getMaxiCostume(String qq, MyCallBack callBack);


    void getLandGrabList(Integer type, MyCallBack callBack);
    void getLandGrabHistory(MyCallBack callBack);

    void getNineBoxList(MyCallBack callBack);
}
