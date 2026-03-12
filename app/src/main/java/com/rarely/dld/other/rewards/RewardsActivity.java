
package com.rarely.dld.other.rewards;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.rarely.dld.R;
import com.rarely.dld.adapter.RecordAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.LogEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.RewardsSearch;
import com.rarely.dld.intf.impl.RewardsSearchImpl;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class RewardsActivity extends BaseActivity {
    private RecyclerView recyclerView;
    private RecordAdapter recordAdapter;
    private List<LogEntity> recordList = new ArrayList<>();
    private SharedPreferences sharedPreferences;
    private Gson gson;
    private RewardsSearch rewardsSearch;
    private ExecutorService executorService = Executors.newFixedThreadPool(1); // 单线程池

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rewards);
        setupActionBar();
        rewardsSearch = new RewardsSearchImpl();

        recyclerView = findViewById(R.id.recyclerView);
        // 初始化SharedPreferences和Gson
        sharedPreferences = getSharedPreferences("records", Context.MODE_PRIVATE);
        gson = new Gson();
        // 加载之前保存的记录
        loadRecords();

        // 设置RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recordAdapter = new RecordAdapter(recordList);
        recyclerView.setAdapter(recordAdapter);
        initListener();
    }

    private void initListener() {
        findViewById(R.id.rewards_led).setOnClickListener(v -> {
            List<String> rewardsMethods = Arrays.asList(
                    "dailyAward",
                    "dailyOperator",
                    "dailyTalent",
                    "dailyNoBooks",
                    "birthday",
                    "birthdayWish"
            );
            claimRewards(rewardsMethods);
        });
        findViewById(R.id.congress_up).setOnClickListener(v -> {
            claimRewards(Arrays.asList("qsinginwl"));
        });
    }

    private void claimRewards(List<String> rewardsMethods) {
        for (String methodName : rewardsMethods) {
            executorService.submit(() -> {
                try {
                    MethodInvoker.invoke(rewardsSearch, methodName, new MyCallBack() {
                        @Override
                        public void onSuccess(ResultEntity obj) {
                            addRecord("", obj.getMsg());
                        }

                        @Override
                        public void onFailure(ResultEntity obj) {
                            addRecord("", obj.getMsg());
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    addRecord("", "Error: " + e.getMessage());
                }
            });
        }
    }

    private void loadRecords() {
        String json = sharedPreferences.getString("records", null);
        if (json != null) {
            LogEntity[] savedRecords = gson.fromJson(json, LogEntity[].class);
            recordList = new ArrayList<>(Arrays.asList(savedRecords));
        } else {
            recordList = new ArrayList<>();
        }
    }

    private void addRecord(final String title, final String content) {
        runOnUiThread(() -> {
            if(!content.contains("系统繁忙")) {
                long timestamp = System.currentTimeMillis();
                LogEntity newRecord = new LogEntity(timestamp, content, title);
                if(recordList.size()>1000) {
                    recordList.remove(recordList.size()-1);
//                    recordList = new ArrayList<>();
                }
                recordList.add(0, newRecord);

                recordAdapter.notifyItemInserted(0);
                recyclerView.scrollToPosition(0);
                // 更新SharedPreferences
                saveRecords();
                // 刷新RecyclerView
                recordAdapter.notifyDataSetChanged();
            }
        });
    }

    private void saveRecords() {
        String json = gson.toJson(recordList.toArray(new LogEntity[0]));
        sharedPreferences.edit().putString("records", json).apply();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    // Helper class to invoke methods dynamically
    private static class MethodInvoker {
        public static void invoke(@NonNull Object target, @NonNull String methodName, @NonNull MyCallBack callback) throws Exception {
            Class<?> clazz = target.getClass();
            Method method = clazz.getMethod(methodName, MyCallBack.class);
            method.invoke(target, callback);
        }
    }
}
