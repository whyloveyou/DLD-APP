package com.rarely.dld;

import android.util.Log;

import com.rarely.dld.bean.DldInfoEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.NetworkClient;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;
import java.util.function.Consumer;

public class LoopingThread extends Thread {
    private volatile boolean running = true;
    private List<DldInfoEntity> dldInfoList;
    private Integer count;
    private String description;
    private Consumer<Integer> countConsumer;
    private Consumer<String> desConsumer;

    public LoopingThread(List<DldInfoEntity> dldInfoList, Integer count, String description) {
        this.dldInfoList = dldInfoList;
        this.count = count;
        this.description = description;
    }

    public void setCountConsumer(Consumer<Integer> countConsumer) {
        this.countConsumer = countConsumer;
    }
    public void setDescriptionConsumer(Consumer<String> desConsumer) {
        this.desConsumer = desConsumer;
    }

    @Override
    public void run() {
        while (running) {
            // 执行任务
            try {
                dldInfoList.forEach(dldInfo -> {
                    if(!dldInfo.isMan() && Integer.valueOf(dldInfo.getTime())>2) {
//                        替换新的请求
                        NetworkClient.getRequestClient(Urls.HIJACK_URL.getUrl() + dldInfo.getQq(), new CallBack() {
                            @Override
                            public void onSuccess(JSONObject obj)  {
//                                Log.d("劫镖信息：", String.valueOf(obj));
                                try {
                                    String msg = obj.getString("msg");
                                    // 0 劫镖成功，-1 保护期内，-2 系统繁忙，-3 劫镖次数已满
                                    String result = obj.getString("result");
                                    if ("0".equals(result)) {
                                        String drop = obj.getString("drop");
                                        msg = "".equals(drop)?"劫镖失败了～":drop;
                                        count = count - 1;
                                    } else if ("这个镖车押运中被拦截次数已满了~".equals(msg) || msg.contains("终点")) {
                                        dldInfo.setMan(true);
                                    } else if ("您今天已达拦截次数上限了~".equals(msg)) {
                                        count = 0;
                                        running = false;
                                    }
                                    description = msg;
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }
                            @Override
                            public void onFailure(JSONObject obj){
                                try {
                                    Log.e("劫镖报错了：", obj.getString("msg"));
                                    description = "劫镖报错了：" + obj.getString("msg");
                                }catch(Exception e){
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                });
                if (countConsumer != null) {
                    countConsumer.accept(count); // 使用提供的Consumer更新外部的count
                    desConsumer.accept(description); // 使用提供的Consumer更新外部的count
                }
                // 让线程休眠一段时间，避免CPU过度消耗
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                Log.e("线程信息报错：","Looping thread was interrupted.");
                description = "系统错误，请重试"+e.getMessage();
                if (countConsumer != null) {
                    desConsumer.accept(description); // 使用提供的Consumer更新外部的count
                }
            }
        }
        if (countConsumer != null) {
            countConsumer.accept(count); // 使用提供的Consumer更新外部的count
            desConsumer.accept(description); // 使用提供的Consumer更新外部的count
        }
        Log.d("线程结束","Looping thread was interrupted.");
    }
    public void stopRunning() {
        running = false;
    }
}
