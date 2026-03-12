
package com.rarely.dld.other;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.rarely.dld.R;
import com.rarely.dld.adapter.LandGrabAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.BaseInfoEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.BaseInfoSearch;
import com.rarely.dld.intf.impl.BaseInfoSearchImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LandGrabActivity extends BaseActivity implements View.OnClickListener {
    BaseInfoSearch baseInfoSearch;
    private ListView loadingListView;
    private List<BaseInfoEntity> list;
    private LandGrabAdapter adapter;
    private boolean isStart = false;
    private TextView textView;
    private Button end;
    private Button start;
    private Integer count = 1;
    private String resultMsg = "";
    private Integer type = 10;
    private Handler handler = new Handler(Looper.getMainLooper());


    private LinearLayout tabTitle;
    private List<TextView> tabTextViews = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_land_grab);
        setupActionBar();

        loadingListView = findViewById(R.id.other_land_grab_list);
        // 展示当前状态
        textView = findViewById(R.id.textView_data);
        baseInfoSearch = new BaseInfoSearchImpl();
        start = findViewById(R.id.button_start);
        start.setOnClickListener(this);
        end = findViewById(R.id.button_stop);
        end.setOnClickListener(this);
        tabTitle = findViewById(R.id.title_select);
        initTabBar();
        initLandHistory();
    }
    private void initTabBar(){
        List<String> levels = Arrays.asList(getResources().getStringArray(R.array.level));
        for (int i=0;i<levels.size(); i++) {
            TextView textView = new TextView(this);
            textView.setText(levels.get(i));
            textView.setPadding(16, 16, 16, 16);
            textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            textView.setTextColor(type == i ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            textView.setOnClickListener(v -> selectTab(tabTextViews.indexOf(textView)));
            tabTitle.addView(textView);
            tabTextViews.add(textView);
        }
    }
    private void selectTab(int index) {
        resetTabs(index);
    }
    private void resetTabs(int index) {
        if (index >= 0 && index < tabTextViews.size()) {
            type = index;
            for (int i = 0; i < tabTextViews.size(); i++) {
                tabTextViews.get(i).setTextColor(i == type ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            }
        }
    }
    private void initLandHistory() {
        baseInfoSearch.getLandGrabHistory(new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                StringBuilder sb = new StringBuilder();
                sb.append("可以点击开始抢地盘或者选择您要抢的等级～\n\n历史记录：\n");
                if (obj.isSuccess()) {
                   List<KeyValueEntity> list = (List<KeyValueEntity>) obj.getData();
                   if (list.size() > 0) {
                       for (KeyValueEntity keyValueEntity : list) {
                           sb.append(keyValueEntity.getKey()).append("\t").append(keyValueEntity.getValue()).append("\n");
                       }
                   }
                }
                setNowStatus(sb.toString());
            }

            @Override
            public void onFailure(ResultEntity obj) {
                setNowStatus(obj.getMsg());
            }
        });
    }

    private void toStart() {
        runOnUiThread(() -> getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON));
        startLandGrabProcess();
    }

    private void startLandGrabProcess() {
        if (isStart) {
            delayedGetLandGrabListView();
        }
    }

    private void delayedGetLandGrabListView() {
        handler.postDelayed(this::getLandGrabListView, 500);
    }

    private void setNowStatus(final String text) {
        runOnUiThread(() -> textView.setText(text));
    }

    private void getLandGrabListView() {
        baseInfoSearch.getLandGrabList(type+1,new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj)  {
                if (obj.getResult() == 0) {
                    // 获取成功
                    list = new ArrayList<>();
                    list = (List<BaseInfoEntity>) obj.getData();
                    adapter = new LandGrabAdapter(LandGrabActivity.this, list);
                    runOnUiThread(() -> loadingListView.setAdapter(adapter));
                    for (BaseInfoEntity baseInfoEntity : list) {
                        if (baseInfoEntity.getName().contains("大侠") && baseInfoEntity.getName().contains("守将")) {
                            toGetLandGrab(baseInfoEntity.getAttrtitleDesc());
                            isStart = false;
                            break;
                        }
                    }
                    if (isStart) {
                        setNowStatus("第" + count++ + "次刷新地盘，未刷新到合适地盘～");
                        startLandGrabProcess();
                    }
                } else {
                    setNowStatus(obj.getMsg());
                    startLandGrabProcess();
                }
            }

            @Override
            public void onFailure(ResultEntity obj) {
                setNowStatus(obj.getMsg());
                startLandGrabProcess();
            }
        });
    }

    private void toGetLandGrab(String id){
        baseInfoSearch.getLandGrab(id,new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj)  {
                resultMsg = obj.getMsg();
                setNowStatus(resultMsg);
                toPrize();
            }
            @Override
            public void onFailure(ResultEntity obj){
                setNowStatus(obj.getMsg());
            }
        });
    }

    private void toPrize(){
        baseInfoSearch.getLandGrabPrize(new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                resultMsg += "\n" + obj.getMsg();
                setNowStatus(resultMsg);
                stopAll();
            }

            @Override
            public void onFailure(ResultEntity obj) {
                setNowStatus(obj.getMsg());
            }
        });
    }

    private void stopAll() {
        runOnUiThread(() -> {
            isStart = false;
            end.setVisibility(View.GONE);
            start.setVisibility(View.VISIBLE);
            // 在这里安全地更新UI组件
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            handler.removeCallbacksAndMessages(null); // 清除所有待处理的任务
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button_start:
                setNowStatus("准备开始！");
                isStart = true;
                start.setVisibility(View.GONE);
                end.setVisibility(View.VISIBLE);
                toStart();
                break;
            case R.id.button_stop:
                isStart = false; // 阻止进一步处理
                stopAll();
                break;
            default:
                break;
        }
    }

    @Override
    protected void onDestroy() {
        stopAll();
        super.onDestroy();
    }
}