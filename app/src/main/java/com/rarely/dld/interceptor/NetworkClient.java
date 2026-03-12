package com.rarely.dld.interceptor;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.gson.Gson;
import com.rarely.dld.bean.ResultEntity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class NetworkClient {
    private static OkHttpClient client;
    private static Gson g = new Gson();

    public static OkHttpClient getClient() {
        if (client == null) {
            client = new OkHttpClient.Builder()
                    .addInterceptor(new RetryInterceptor(3, 5000))
                    .addInterceptor(AuthInterceptor.getInstance()) // 添加拦截器
                    .hostnameVerifier((hostname, session) -> true)
                    .connectTimeout(20000, TimeUnit.MILLISECONDS)
                    .build();
        }
        return client;
    }

//    public static void getPageRequestClient(String url, CallBack callBack) {
//        JSONObject jsonObject = new JSONObject();
//        getClients(url).enqueue(new okhttp3.Callback() {
//            @Override
//            public void onResponse(@NonNull Call call, @NonNull Response response) {
//                try {
//                    jsonObject.put("code", "0");
//                    jsonObject.put("msg", "成功");
//                    callBack.onSuccess(jsonObject);
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    try {
//                        jsonObject.put("code", "-9");
//                        jsonObject.put("msg", "数据解析异常" + e.getMessage());
//                        callBack.onFailure(jsonObject);
//                    } catch (JSONException ex) {
//                        ex.printStackTrace();
//                    }
//                }
//                response.close();
//            }
//
//            @Override
//            public void onFailure(@NonNull Call call, @NonNull IOException e) {
//                try {
//                    jsonObject.put("code", "-9");
//                    jsonObject.put("url", url);
//                    jsonObject.put("msg", "网络异常" + e.getMessage());
//                    callBack.onFailure(jsonObject);
//                } catch (JSONException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        });
//    }

    public static void getRequestClient(String url, CallBack callBack) {
        JSONObject jsonObject = new JSONObject();
        getClients(url).enqueue(new okhttp3.Callback() {
            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                try {
                    String s = response.body().string().replace("},]}", "}]}");
                    JSONObject json = new JSONObject(s);
                    callBack.onSuccess(json);
                } catch (Exception e) {
                    e.printStackTrace();
                    try {
                        jsonObject.put("code", "-9");
                        jsonObject.put("msg", "数据解析异常" + e.getMessage());
                        callBack.onFailure(jsonObject);
                    } catch (JSONException ex) {
                        ex.printStackTrace();
                    }
                }
                response.close();
            }

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("网络异常：", e.getMessage());
                try {
                    jsonObject.put("code", "-9");
                    jsonObject.put("url", "url");
                    jsonObject.put("msg", "网络异常" + e.getMessage());
                    callBack.onFailure(jsonObject);
                } catch (JSONException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }


    public static void postRequestClient(String url,String json, CallBack callBack) {
        JSONObject jsonObject = new JSONObject();
        try {
            postClients(url, json).enqueue(new okhttp3.Callback() {
                @Override
                public void onResponse(@NonNull Call call, @NonNull Response response) {
                    try {
                        String s = response.body().string();
                        JSONObject json = new JSONObject(s);
                        callBack.onSuccess(json);
                    } catch (Exception e) {
                        e.printStackTrace();
                        try {
                            jsonObject.put("code", "-9");
                            jsonObject.put("msg", "数据解析异常" + e.getMessage());
                            callBack.onFailure(jsonObject);
                        } catch (JSONException ex) {
                            ex.printStackTrace();
                        }
                    }
                    response.close();
                }

                @Override
                public void onFailure(@NonNull Call call, @NonNull IOException e) {
                    Log.e("网络异常：", e.getMessage());
                    try {
                        jsonObject.put("code", "-9");
                        jsonObject.put("url", "url");
                        jsonObject.put("msg", "网络异常" + e.getMessage());
                        callBack.onFailure(jsonObject);
                    } catch (JSONException ex) {
                        ex.printStackTrace();
                    }
                }
            });
        }catch (Exception e){
            try {
                jsonObject.put("code", "-9");
                jsonObject.put("url", "url");
                jsonObject.put("msg", "网络异常" + e.getMessage());
            } catch (JSONException ex) {
                ex.printStackTrace();
            }
            callBack.onFailure(jsonObject);
        }
    }


    public static void getRequestClientInterior(String url, MyCallBack myCallBack) {
        getClients(url).enqueue(new okhttp3.Callback() {
            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                try {
                    String s = response.body().string();
                    ResultEntity resultEntity = g.fromJson(s, ResultEntity.class);
                    myCallBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    myCallBack.onFailure(new ResultEntity(-1,false,"系统异常！"));
                }
                response.close();
            }

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("网络异常：", e.getMessage());
                try {
                    myCallBack.onFailure(new ResultEntity(-1,false,"系统异常！"));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }


    public static void postRequestClientInterior(String url,String json, MyCallBack myCallBack) {
        postClients(url,json).enqueue(new okhttp3.Callback() {
            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                try {
                    String s = response.body().string();
                    ResultEntity resultEntity = g.fromJson(s, ResultEntity.class);
                    myCallBack.onSuccess(resultEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                    myCallBack.onFailure(new ResultEntity(-1,false,"系统异常！"));
                }
                response.close();
            }

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("网络异常：", e.getMessage());
                try {
                    myCallBack.onFailure(new ResultEntity(-1,false,"系统异常！"));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }


    public static Call getClients(String url) {
        OkHttpClient client = getClient();
        Request request = new Request.Builder().get().header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/80.0.3987.132 Safari/537.36")
                .url(url)
                .build();
        return client.newCall(request);
    }


    public static Call postClients(String url, String json) {
        OkHttpClient client = getClient();
        // 创建请求体
        RequestBody body = RequestBody.create(json, okhttp3.MediaType.get("application/json; charset=utf-8"));
        // 创建请求
        String auth = null != AuthInterceptor.getInstance().getAuthorization()?AuthInterceptor.getInstance().getAuthorization():"";
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .addHeader("Authorization", auth)
                .build();
       return client.newCall(request);
    }
}
