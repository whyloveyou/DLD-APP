package com.rarely.dld;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;


import com.rarely.dld.adapter.HijackAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.BaseStatusEntity;
import com.rarely.dld.bean.DldInfoEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.intf.BaseInfoSearch;
import com.rarely.dld.intf.impl.BaseInfoSearchImpl;
import com.rarely.dld.util.ToastUtils;
import com.rarely.dld.util.Utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.security.Key;
import java.util.ArrayList;
import java.util.List;

public class HijackerActivity extends BaseActivity implements View.OnClickListener {

    private Button buttonLoadData;
    boolean start = false;
    private TextView textViewData;
    private ListView lvList;
    // 所有劫镖信息
    private List<DldInfoEntity> dldInfoList = new ArrayList<>();
    // 温良恭需要查询战力的信息
    private List<DldInfoEntity> wlg;
    private Button stop;
    private EditText tvData;
    private Integer count = 0;
    private LoopingThread loopingThread;
    private String description = "正在加载次数，请稍等...",history="";
    private TextView tvCount, tvHistory;
    private SharedPreferences prefs;
    private HijackAdapter hijackAdapter;
    private Integer type = 1;
    private RadioGroup radioGroup;

    private Handler handler = new Handler(Looper.getMainLooper());
    private BaseInfoSearch baseInfoSearch;
    private List<KeyValueEntity> keyValueEntities = new ArrayList<>();
    private View recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hijacker);
        setupActionBar();
        tvCount = findViewById(R.id.sy_count);
        textViewData = findViewById(R.id.textView_data);
        lvList = findViewById(R.id.s_hijacker);
        tvHistory = findViewById(R.id.jb_history);
        recyclerView = findViewById(R.id.rv_history);
        toGetCount(1);
        // 加载本地数据
        loadLocalData();
        setClickListener();
        baseInfoSearch = new BaseInfoSearchImpl();

        lvList.postDelayed(new Runnable() {
            @Override
            public void run() {
                updateCounter();
                // 循环刷新
                lvList.postDelayed(this, 1000); // 每隔1000毫秒（1秒）执行一次

            }
        }, 1000); // 初始延迟1000毫秒
    }

    //    private void handleIntent(Intent intent) {
//        // 处理传入的 Intent
//        if (intent != null && Intent.ACTION_VIEW.equals(intent.getAction())) {
//            Uri uri = intent.getData();
//            if (uri != null) {
//                // 处理 URI 数据，例如打开链接
//                openUrl(uri.toString());
//            }
//        }
//    }
    // 设置按钮监听事件
    private void setClickListener() {
        buttonLoadData = findViewById(R.id.button_load_data);
        buttonLoadData.setOnClickListener(this);
        findViewById(R.id.rb_sqy).setOnClickListener(view -> type = 2);
        findViewById(R.id.rb_wlg).setOnClickListener(view -> type = 1);
        findViewById(R.id.rb_lqc).setOnClickListener(view -> type = 0);
        stop = findViewById(R.id.button_refresh);
        stop.setOnClickListener(v -> {
            stopAll();
        });
    }

    private void loadLocalData() {
        prefs = getSharedPreferences(AuthInterceptor.getInstance().getQq(), MODE_PRIVATE);
        // 劫镖的获取战力

        tvData = findViewById(R.id.et_power);
        tvData.setText(prefs.getString("power_darts", ""));
        radioGroup = findViewById(R.id.radio_group);
        type = prefs.getInt("type_darts", 1);
        // 默认选中第二个RadioButton
        if (type == 2) {
            radioGroup.check(R.id.rb_sqy);
        } else if (type == 1) {
            radioGroup.check(R.id.rb_wlg);
        } else {
            radioGroup.check(R.id.rb_lqc);
        }
    }

    private void canToRequest() {
        if (isNext()) {
            int count = 0;
            boolean shua = false;
            if (dldInfoList != null) {
                for (DldInfoEntity dldInfo : dldInfoList) {
                    if (dldInfo.isOk()) {
                        // 是你刷新
                        shua = true;
                        if (!dldInfo.getTime().equals("0") && !dldInfo.isMan()) {
                            count++;
                        }
                    }
                }
            }
            if (shua && count == 0) {
                Log.d("getRequest:canToRequest()", "当前列表无可以劫镖的信息");
                getRequest();
            }
        }
    }

    // 更新页面
    private void updateCounter() {
        runOnUiThread(() -> {
            if (dldInfoList != null) {
                for (int i = 0; i < dldInfoList.size(); i++) {
                    DldInfoEntity dldInfo = dldInfoList.get(i);
                    if (!"0".equals(dldInfo.getTime())) {
                        int time = Integer.parseInt(dldInfo.getTime()) - 1;
                        dldInfo.setTime(String.valueOf(time));
                    }
                }
                canToRequest();
                if (hijackAdapter != null) {
                    hijackAdapter.notifyDataSetChanged();
                }
                runOnUiThread(() -> resetTextView());
                if (count <= 0) {
                    stopAll();
                }
            }
        });
    }

    // 循环劫镖
    public void toHijacker(List<DldInfoEntity> list) {
        if (isNext()) {
            description = "战力查询完成，正在劫镖...";
            loopingThread = new LoopingThread(list, count, description);
            loopingThread.setCountConsumer(count -> this.count = count); // 设置更新count的方法
            loopingThread.setDescriptionConsumer(description -> this.description = description);
            runOnUiThread(() -> resetTextView());
            loopingThread.start(); // 启动线程
        }
    }

    // 查询用户信息获取战力
    public void queryForce(DldInfoEntity dldInfo, List<DldInfoEntity> toJie) {
        if (isNext()) {
            if(Utils.isEmpty(dldInfo.getCombat())) {
                baseInfoSearch.getBaseStatus(dldInfo.getQq(), new MyCallBack(){
                    @Override
                    public void onSuccess(ResultEntity obj) {
                        if (obj.isSuccess()) {
                            BaseStatusEntity baseStatusEntity = (BaseStatusEntity) obj.getData();
                            dldInfo.setCombat(baseStatusEntity.getCombat());
                            keyValueEntities.add(new KeyValueEntity(dldInfo.getQq(), baseStatusEntity.getCombat()));
                            if (Double.parseDouble(dldInfo.getCombat()) <= Double.parseDouble(tvData.getText().toString())) {
                                dldInfo.setOk(true);
                                toJie.add(dldInfo);
                            }
                        } else {
                            // 重新查询
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            queryForce(dldInfo, toJie);
                        }
                    }
                    @Override
                    public void onFailure(ResultEntity obj) {
                        queryForce(dldInfo, toJie);
                    }
                });
            }else{
                if (Double.parseDouble(dldInfo.getCombat()) <= Double.parseDouble(tvData.getText().toString())) {
                    dldInfo.setOk(true);
                    toJie.add(dldInfo);
                }
            }
        }
    }

    // 战力查询
    public void getRequestInfo(List<DldInfoEntity> list) {
        if (isNext()) {
//            description = "正在查询战力，请稍后...";
            List<DldInfoEntity> toJie = new ArrayList<>();
            list.forEach(dldInfo -> {
                boolean sleep = Utils.isEmpty(dldInfo.getCombat());
                queryForce(dldInfo, toJie);
                if(sleep) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            });
            if (toJie.size() > 0) {
                toHijacker(toJie);
            } else {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                getRequest();
            }
        }
    }

    // 查询列表
    public void getRequest() {
        runOnUiThread(() -> resetTextView());
        if (isNext()) {
            getRequestSure();
        }
    }

    @Override
    public void onClick(View view) {
        toStart();
    }

    public void toStart() {
        start = true;
        if (count > 0) {
            String power = tvData.getText().toString();
            if (!"".equals(power)) {
                recyclerView.setVisibility(View.GONE);
                radioGroup.setEnabled(false);
                for (int i = 0; i < radioGroup.getChildCount(); i++) {
                    View child = radioGroup.getChildAt(i);
                    if (child instanceof RadioButton) {
                        ((RadioButton) child).setEnabled(false);
                    }
                }
//                保存power数据到本地
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("power_darts", power);
                editor.putInt("type_darts", type);
                editor.apply(); // 或者使用commit()方法
                // 屏幕常亮
                getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                // 禁用战力
                tvData.setEnabled(false);
                // 展示禁止劫镖按钮
                stop.setVisibility(View.VISIBLE);
                // 隐藏开始劫镖按钮
                buttonLoadData.setVisibility(View.GONE);
                // 开始查询数据！
                description = "开始执行...";
                // 开始查询
                getRequest();
            } else {
                stopAll();
                show("请先输入战力！");
            }
        } else {
            stopAll();
            show("您已拦截上限了！");
        }
    }
    private void show(String msg){
        ToastUtils.show(this, msg);
    }
    // 获取劫镖列表
    public void getRequestSure() {
        description = "正在查询列表...";
        Log.d("劫镖列表查询", description);
        // 停止正在运行劫镖的数据
        stopLoopingThread();
        NetworkClient.getRequestClient(Urls.REFRESH_URL.getUrl()+"3", new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {

                Log.d("劫镖列表查询",String.valueOf(obj));
                try {
                    description = obj.optString("msg");
//                    {"result":"-5","msg":"登陆校验失败，建议使用微端或其他浏览器登录游戏"}
                    if (obj.getString("result").equals("0")) {

                        JSONArray jsonArray = obj.getJSONArray("passerbys");
                        dldInfoList = new ArrayList<>();
                        wlg = new ArrayList<>();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            DldInfoEntity dldInfo = new DldInfoEntity();
                            dldInfo.setName(jsonObject.getString("passerby_name"));
                            dldInfo.setQq(jsonObject.getString("passerby_uin"));
                            dldInfo.setLilian(jsonObject.getInt("passerby_lvl"));
                            dldInfo.setTime(jsonObject.getString("convey_left_time"));
                            dldInfo.setJb_name(jsonObject.getString("escort_npc_name"));
                            if (!"蔡八斗".equals(dldInfo.getJb_name())) {
                                dldInfoList.add(dldInfo);
                            }
                            if (type == 2) {
                                if ("盛秋月".equals(dldInfo.getJb_name())) {
                                    wlg.add(dldInfo);
                                }
                            } else if (type == 1) {
                                if ("温良恭".equals(dldInfo.getJb_name()) || "盛秋月".equals(dldInfo.getJb_name())) {
                                    wlg.add(dldInfo);
                                }
                            } else {
                                if (!"蔡八斗".equals(dldInfo.getJb_name())) {
                                    wlg.add(dldInfo);
                                }
                            }
                        }
                        if(dldInfoList.size()<=0) {
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                DldInfoEntity dldInfo = new DldInfoEntity();
                                dldInfo.setName(jsonObject.getString("passerby_name"));
                                dldInfo.setQq(jsonObject.getString("passerby_uin"));
                                dldInfo.setLilian(jsonObject.getInt("passerby_lvl"));
                                dldInfo.setTime(jsonObject.getString("convey_left_time"));
                                dldInfo.setJb_name(jsonObject.getString("escort_npc_name"));
                                dldInfoList.add(dldInfo);
                            }
                        }
                        for (DldInfoEntity dldInfo : wlg){
                            keyValueEntities.forEach(keyValueEntity -> {
                                if(dldInfo.getQq().equals(keyValueEntity.getKey())){
                                    dldInfo.setCombat(keyValueEntity.getValue());
                                }
                            });
                        }
                        hijackAdapter = new HijackAdapter(HijackerActivity.this, dldInfoList);
                        runOnUiThread(() ->{
                            textViewData.setText(description);
                            lvList.setAdapter(hijackAdapter);
                        });
                    } else if (obj.getString("result").equals("-5")) {
                        description = obj.getString("msg");
                        show(obj.getString("msg"));
                        stopAll();
                    }
                    Thread.sleep(3000);
                    if (obj != null && obj.getString("result").equals("0")) {
                        if (wlg.size() > 0) {
                            getRequestInfo(wlg);
                        } else {
                            getRequest();
                        }
                    } else {
                        getRequest();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                onFailureMsg(obj);
                Log.d("getRequest,onFailure请求失败重新请求", obj.toString());
                getRequest();
            }
        });
    }

    // 获取剩余劫镖次数
    private void toGetCount(int i) {
        HijackerActivity hijackerActivity = this;
        NetworkClient.getRequestClient(Urls.REFRESH_URL.getUrl()+"0", new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    if (obj.getString("result").equals("0")) {
                        String c = obj.getString("looted_count");
                        count = 3 - Integer.parseInt(c);
                        if (count > 0) {
                            description = "次数加载完毕，可以开始了";
                            String power = tvData.getText().toString();
                            if (!"".equals(power)) {
                                handler.postDelayed(hijackerActivity::toStart, 1000);
                            }else{
                                toGetHistory();
                            }
                        } else {
                            description = "次数用尽！";
                            toGetHistory();
                        }
                    } else if (obj.getString("result").equals("-5")) {
                        description = "请重新登录后重试！";
                    } else {
                        if (i < 3) {
                            toGetCount(i + 1);
                        } else {
                            description = "剩余次数加载失败！";
                        }
                    }
                    runOnUiThread(() -> resetTextView());
                }catch(Exception e){
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                onFailureMsg(obj);
            }
        });
    }

    private void toGetHistory() {
        NetworkClient.getRequestClient(Urls.REFRESH_URL.getUrl()+"4", new CallBack() {
            @Override
            public void onSuccess(JSONObject obj) {
                try {
                    if (obj.getString("result").equals("0")) {
                        runOnUiThread(() -> recyclerView.setVisibility(View.VISIBLE));
                        JSONArray jsonArray = obj.getJSONArray("feeds");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            history+=jsonObject.optString("desc")+"\n";
                        }
                    }
                    runOnUiThread(() -> resetTextView());
                }catch(Exception e){
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(JSONObject obj) {
                onFailureMsg(obj);
            }
        });
    }

    private void onFailureMsg(JSONObject obj) {
        try {
            Log.e("接口调用异常：", obj.getString("msg"));
            description = "接口调用异常:" + obj.getString("msg") + "正在重试...";
            runOnUiThread(() -> resetTextView());
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    // 停止所有活动

    public void stopLoopingThread() {
        if (loopingThread != null) {
            loopingThread.stopRunning();
        }
    }

    private void stopAll() {
        radioGroup.setEnabled(true);
        for (int i = 0; i < radioGroup.getChildCount(); i++) {
            View child = radioGroup.getChildAt(i);
            if (child instanceof RadioButton) {
                ((RadioButton) child).setEnabled(true);
            }
        }
        stop.setVisibility(View.GONE);
        tvData.setEnabled(true);
        stopLoopingThread();
        start = false;
        buttonLoadData.setVisibility(View.VISIBLE);
        // 关闭屏幕常亮
        runOnUiThread(() -> {
            // 在这里安全地更新UI组件
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        });
    }

    private boolean isNext() {
        if (start && count > 0) {
            return true;
        } else {
            stopAll();
            return false;
        }

    }

    private void resetTextView() {
        tvCount.setText("剩余次数：" + count);
        textViewData.setText(description);
        if(history.length()>0){
            tvHistory.setText(history);
        }
    }


    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    // 销毁所有数据
    @Override
    protected void onDestroy() {
        stopAll();
        super.onDestroy();
    }
}