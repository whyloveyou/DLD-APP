package com.rarely.dld.other.auto;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.rarely.dld.R;
import com.rarely.dld.adapter.log.AutoLogRecyclerAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.log.AutoLogEntity;
import com.rarely.dld.emun.JoinUrls;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.UserInfoIt;
import com.rarely.dld.intf.impl.UserInfoImpl;
import com.rarely.dld.util.ToastUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AutoLogActivity extends BaseActivity {

    private UserInfoIt userInfoIt;
    private List<AutoLogEntity> listEntity = new ArrayList<>();
    private List<AutoLogEntity> searchList;
    private RecyclerView gridView;
    private TextView desc_name;
    private Button desc_search;
    private String type = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auto_log);
        desc_name = findViewById(R.id.desc_name);
        desc_search = findViewById(R.id.desc_search);
        desc_search.setOnClickListener(view -> loadList());
        setupActionBar();
        userInfoIt = new UserInfoImpl();
        gridView = findViewById(R.id.auto_log_list);

//        Spinner filterSpinner = findViewById(R.id.filter_spinner);
//        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                String selectedOption = parent.getItemAtPosition(position).toString();
//                // 根据选择的选项执行相应的筛选逻辑
//                switch (selectedOption) {
//                    case "默认":
//                        break;
//                    case "2026年":
//                        type = "2026";
//                        break;
//                    case "2025年":
//                        type = "2025";
//                        break;
//                }
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });
        loadList();
    }

    private void searchGoodsName() {
        String name = desc_name.getText().toString();
        if (name.length() > 0) {
            setAdapter(searchList);
        } else {
            setAdapter(listEntity);
        }
    }

    public void loadList() {
        try {
            listEntity = new ArrayList<>();
            ToastUtils.show(this, "正在加载,请稍等...");
            String name = desc_name.getText().toString();
            String searchName = "";
            if (name.length() > 0) {
                searchName = name;
            }
            userInfoIt.postRequestClient(JoinUrls.AUTO_LOG.getUrl(), "{\"limit\":500,\"description\":\""+searchName+"\",\"id\":\""+type+"\"}", new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    Map map = (Map) obj.getData();
                    List<Map> list = (List<Map>) map.get("records");
                    for (Map map1 : list) {
                        AutoLogEntity autoLogEntity = new Gson().fromJson(new Gson().toJson(map1), AutoLogEntity.class);
                        listEntity.add(autoLogEntity);
                    }
                    setAdapter(listEntity);
                }

                @Override
                public void onFailure(ResultEntity obj) {
                }
            });
        }catch (Exception e){
            runOnUiThread(() -> {
                ToastUtils.show(this, "网络异常:" + e.getMessage());
            });
        }
    }
    private void goSetAdapter() {
        runOnUiThread(() -> {
            GridLayoutManager layoutManager = new GridLayoutManager(this, 1);
            AutoLogRecyclerAdapter adapter = new AutoLogRecyclerAdapter(this, searchList);
            gridView.setLayoutManager(layoutManager);
            gridView.setAdapter(adapter);
        });
    }
    private void setAdapter(List<AutoLogEntity> list) {
        runOnUiThread(() -> {
            GridLayoutManager layoutManager = new GridLayoutManager(this, 1);
            AutoLogRecyclerAdapter adapter = new AutoLogRecyclerAdapter(this, list);
            gridView.setLayoutManager(layoutManager);
            gridView.setAdapter(adapter);
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}