package com.rarely.dld.intf;

import com.rarely.dld.bean.join.UserCookieEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.ObjectCallBack;

public interface UserInfoIt {

    void saveUserInfo(MyCallBack callBack);
    void postRequestClient(String url,String json, MyCallBack callBack);
    void getUserInfo(MyCallBack callBack);
    void saveWendingData(UserCookieEntity userCookieEntity,MyCallBack callBack);
}
