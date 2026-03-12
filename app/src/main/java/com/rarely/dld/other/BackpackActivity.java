package com.rarely.dld.other;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.rarely.dld.R;
import com.rarely.dld.adapter.BackpackAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.emun.Urls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.CallBack;
import com.rarely.dld.interceptor.NetworkClient;
import com.rarely.dld.util.ToastUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BackpackActivity extends BaseActivity {
    BackpackAdapter backpackAdapter;
    private GridView gridView;
    private List<BackpackEntity> backpackEntities = new ArrayList<>();
    private List<BackpackEntity> searchEntities;
    private LinearLayout tabContainer;
    private List<TextView> tabTextViews = new ArrayList<>();
    private int selectedTabIndex = 0;
    private TextView goods_name;
    private List<String> tabTitles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_backpack);
        setupActionBar();
        gridView = findViewById(R.id.backpack);
        goods_name = findViewById(R.id.goods_name);

        tabContainer = findViewById(R.id.top_search);
        initBackpack();
        addNameListen();
        initTabs();
    }

    private void initTabs() {
        tabTitles = Arrays.asList("全部", "药水", "属性", "强化", "魂珠", "锦囊", "星石", "荣誉", "仙武", "侠士");
        for (String title : tabTitles) {
            TextView textView = new TextView(this);
            textView.setText(title);
            textView.setPadding(16, 16, 16, 16);
            textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

            textView.setTextColor(selectedTabIndex == tabTextViews.size() ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            textView.setOnClickListener(v -> selectTab(tabTextViews.indexOf(textView)));
            tabContainer.addView(textView);
            tabTextViews.add(textView);
        }
//        selectTab(0); // Initially select the first tab

    }

    private void searchGoodsName(String name) {
        if ("".equals(name)) {
            name = goods_name.getText().toString();
        }
        if (name.length() > 0) {
            searchEntities = new ArrayList<>();
            for(String n : name.split(",")) {
                for (BackpackEntity backpackEntity : backpackEntities) {
                    if (backpackEntity.getName().contains(n)|| backpackEntity.getDesc().contains(n)) {
                        searchEntities.add(backpackEntity);
                    }
                }
            }
            setAdapter(searchEntities);
        } else {
            setAdapter(backpackEntities);
        }
    }

    private void addNameListen() {
        goods_name.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                resetTabs(0);
                searchGoodsName("");
            }
        });
    }

    private void searchGoodsType(Integer type) {
        goods_name.setText("");
        if (type == 0) {
            searchGoodsName("");
        } else if (type <= 7) {
            searchEntities = new ArrayList<>();
            for (BackpackEntity backpackEntity : backpackEntities) {
                if (backpackEntity.getStorage().equals(type + "")) {
                    searchEntities.add(backpackEntity);
                }
            }
            setAdapter(searchEntities);
        } else if (type == 8) {
            searchGoodsName("残片,制作书");
        } else if (type == 9) {
            searchEntities = new ArrayList<>();
            for (BackpackEntity backpackEntity : backpackEntities) {
                if (backpackEntity.getDesc().contains("激活侠士")) {
                    searchEntities.add(backpackEntity);
                }
            }
            setAdapter(searchEntities);
        }
    }

    private void initBackpack() {
        NetworkClient.getRequestClient(Urls.PACKAGE_URL.getUrl() + AuthInterceptor.getInstance().getQq(), new CallBack() {
            @Override
            public void onSuccess(JSONObject obj)  {
                try {
                    if ("0".equals(obj.getString("result"))) {
                        JSONArray jsonArray = obj.getJSONArray("bag");
                        backpackEntities = new ArrayList<>();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            BackpackEntity backpackEntity = new BackpackEntity();
                            backpackEntity.setId(jsonObject.getString("id"));
                            backpackEntity.setName(jsonObject.getString("name"));
                            backpackEntity.setNum(jsonObject.getString("num"));
                            backpackEntity.setPic(jsonObject.getString("pic"));
                            backpackEntity.setPrice(jsonObject.getString("price"));
                            backpackEntity.setStorage(jsonObject.getString("storage"));
                            backpackEntity.setType(jsonObject.getString("type"));
                            backpackEntity.setGoods_type(jsonObject.getString("goods_type"));
                            backpackEntity.setCanuse(jsonObject.getString("canuse"));
                            backpackEntity.setDesc(jsonObject.getString("desc"));
                            backpackEntities.add(backpackEntity);
                        }
                        setAdapter(backpackEntities);
                    }
                }catch(Exception e){
                    initBackpack();
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(JSONObject obj)  {
                initBackpack();
            }
        });
    }

    private void selectTab(int index) {
        if(backpackEntities.size()>0) {
            searchGoodsType(index);
            resetTabs(index);
        }else{
            ToastUtils.show(BackpackActivity.this,"数据加载中...");
        }
    }

    private void resetTabs(int index) {
        if (index >= 0 && index < tabTextViews.size()) {
            selectedTabIndex = index;
            for (int i = 0; i < tabTextViews.size(); i++) {
                tabTextViews.get(i).setTextColor(i == selectedTabIndex ? Color.RED : ContextCompat.getColor(this, R.color.text_view_default));
            }
        }
    }

    private void setAdapter(List<BackpackEntity> entityLists) {
        backpackAdapter = new BackpackAdapter(BackpackActivity.this, entityLists);
        runOnUiThread(() -> gridView.setAdapter(backpackAdapter));
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}