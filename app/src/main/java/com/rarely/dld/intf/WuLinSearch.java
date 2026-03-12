package com.rarely.dld.intf;

import com.rarely.dld.interceptor.BaseInfoCallBack;
import com.rarely.dld.interceptor.MyCallBack;

public interface WuLinSearch {
    // 获取劫镖信息
     void getWuLinInfo(Integer area,Integer level,MyCallBack callBack);
     void getFunctionColor(MyCallBack callBack);
     void getQQById(String id,MyCallBack callBack);
     void saveWuLinQQ(String qq,MyCallBack callBack);

}
