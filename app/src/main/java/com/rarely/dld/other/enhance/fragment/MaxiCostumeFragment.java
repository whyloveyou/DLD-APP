package com.rarely.dld.other.enhance.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.rarely.dld.R;
import com.rarely.dld.bean.BackpackEntity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.enhance.GodEntity;
import com.rarely.dld.bean.enhance.GodSkillEntity;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.EnhanceService;
import com.rarely.dld.intf.impl.EnhanceServiceImpl;
import com.rarely.dld.util.ToastUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MaxiCostumeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MaxiCostumeFragment extends Fragment {

    private int godSelect = 0;
    private List<TextView> godTitleList = new ArrayList<>();
    private LinearLayout godTitleButtons;
    private int godSecondSelect = 0;
    private List<TextView> godSecondList = new ArrayList<>();
    private LinearLayout godSecondButtons;
    private int godThreadSelect = 0;
    private List<TextView> godThreadList = new ArrayList<>();
    private LinearLayout godThreadButtons;
    private EnhanceService enhanceService;

    private List<GodEntity> godList = new ArrayList<>();

    private TextView content;
    private TextView upText, upTenText, pointsText;

    private CheckBox isCai, isDou;

    // 积分
    private Integer points = 0;
    // 神密精华
    private Integer essence = 0;


    private Integer haveStrengthening = 0;
    private Integer oneTimesNeed = 0;

    public MaxiCostumeFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @return A new instance of fragment MaxiCostumeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static MaxiCostumeFragment newInstance(String param1) {
        MaxiCostumeFragment fragment = new MaxiCostumeFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_maxi_costume, container, false);
        godTitleButtons = view.findViewById(R.id.maxi_costume_god);
        godSecondButtons = view.findViewById(R.id.maxi_costume_god_second);
        godThreadButtons = view.findViewById(R.id.maxi_costume_god_thread);
        pointsText = view.findViewById(R.id.maxi_costume_god_points);

        isCai = view.findViewById(R.id.maxi_costume_auto_materials);
        isDou = view.findViewById(R.id.maxi_costume_auto_dou);

        content = view.findViewById(R.id.maxi_costume_god_text);
        upText = view.findViewById(R.id.maxi_costume_god_up_one);
        upTenText = view.findViewById(R.id.maxi_costume_god_up_ten);
        upText.setOnClickListener(v -> toUpMaxiCostume(1));
        upTenText.setOnClickListener(v -> toUpMaxiCostume(10));

        enhanceService = new EnhanceServiceImpl();
        initViews();
        initData();
        toDouDou();

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    private void initData() {
        enhanceService.getGodInfoList(new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                godList = (List<GodEntity>) obj.getData();
                godTitleList.get(godSelect).callOnClick();
            }

            @Override
            public void onFailure(ResultEntity obj) {
                show(obj.getMsg());
            }
        });
    }

    private void initViews() {
//        List<String> shenzhuang = Arrays.asList("神兵", "神铠", "神羽", "神兽", "神饰", "神履");
//        setTabs(godTitleButtons, godTitleList, godSelect, shenzhuang, 1);
//        List<String> secondTitle = Arrays.asList("神装", "技能栏");
//        setTabs(godSecondButtons, godSecondList, godSecondSelect, secondTitle, 2);
        List<String> shenzhuang = Arrays.asList(getResources().getStringArray(R.array.first_title));
        setTabs(godTitleButtons, godTitleList, godSelect, shenzhuang, 1);
        List<String> secondTitle = Arrays.asList(getResources().getStringArray(R.array.second_title));
        setTabs(godSecondButtons, godSecondList, godSecondSelect, secondTitle, 2);

    }

    // 设置标签
    private void setTabs(LinearLayout linearLayout, List<TextView> textViewList, int index, List<String> tempList, int type) {
        for (int i = 0; i < tempList.size(); i++) {
            TextView textView = new TextView(getActivity());
            textView.setText(tempList.get(i));
            textView.setWidth(200);
            textView.setPadding(0, 50, 0, 50);
            textView.setTextColor(index == i ? Color.RED : Color.GRAY);
            textView.setOnClickListener(v -> selectTab(textViewList, type, textViewList.indexOf(textView)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, // Width
                    LinearLayout.LayoutParams.MATCH_PARENT, // Height
                    1.0f                                   // Weight
            );
            layoutParams.leftMargin = 1;
            layoutParams.rightMargin = 1;
            textView.setLayoutParams(layoutParams);
            textView.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            textView.setIncludeFontPadding(true);
            textView.setBackground(getResources().getDrawable(R.drawable.border_button));
            getActivity().runOnUiThread(() -> {
                linearLayout.addView(textView);
                textViewList.add(textView);
            });
        }
    }

    // 选中执行操作
    private void selectTab(List<TextView> godTitleList, int type, int index) {
        getActivity().runOnUiThread(() -> {
            if (godList.size() > 0) {
                if (index >= 0 && index < godTitleList.size()) {
                    // 第一栏点击
                    if (type == 1) {
                        godSelect = index;
                        GodEntity godEntity = godList.get(index * 2);
                        List<String> threadTitle = new ArrayList<>();
                        List<GodSkillEntity> skills = godEntity.getSkills();
                        for (GodSkillEntity skill : skills) {
                            threadTitle.add(skill.getSkill_name());
                        }
                        if (godThreadSelect > skills.size() - 1) {
                            godThreadSelect = 0;
                        }
                        godThreadButtons.removeAllViews();
                        godThreadList = new ArrayList<>();
                        MaxiCostumeFragment.this.setTabs(godThreadButtons, godThreadList, godThreadSelect, threadTitle, 3);
                        // 第二栏点击
                    } else if (type == 2) {
                        godSecondSelect = index;
                        if (godSecondSelect == 1) {
                            godThreadButtons.setVisibility(View.VISIBLE);
                        } else {
                            godThreadButtons.setVisibility(View.GONE);
                        }
//                resetThread();
                        // 第三栏点击
                    } else if (type == 3) {
                        godThreadSelect = index;
                    }
                    for (int i = 0; i < godTitleList.size(); i++) {
                        godTitleList.get(i).setTextColor(i == index ? Color.RED : Color.GRAY);
                    }
                }
                MaxiCostumeFragment.this.searchPoints();
                MaxiCostumeFragment.this.resetTextView();
            } else {
                ToastUtils.show(MaxiCostumeFragment.this.getActivity(), "正在获取神装信息，请稍等...");
            }

        });
    }

    // 重置显示内容
    private void resetTextView() {
        getActivity().runOnUiThread(() -> {
            GodEntity godEntity = godList.get(godSelect * 2);
            pointsText.setText("剩余积分：" + String.valueOf(points));
            if (godSecondSelect == 0) {
                Integer times = (Integer.valueOf(godEntity.getBless_limit()) - Integer.valueOf(godEntity.getBless())) / 2 + 1;
                Integer need = times * Integer.valueOf(godEntity.getUpdate_consume()) - Integer.valueOf(godEntity.getUpdate_good_have());
                Log.d("TAG", "resetTextView: " + points);
                boolean isDouDou = godEntity.getAuto_buy_advance_good().equals("1");
                isDou.setChecked(isDouDou);
                haveStrengthening = Integer.valueOf(godEntity.getUpdate_good_have());
                oneTimesNeed = Integer.valueOf(godEntity.getUpdate_consume());
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(godEntity.getName())
                        .append("\n阶级：").append(godEntity.getLevel())
                        .append("\n战斗力：").append(godEntity.getFighting_capacity())
                        .append("\n祝福：").append(godEntity.getBless()).append("/").append(godEntity.getBless_limit())
                        .append("\n消耗：").append(godEntity.getUpdate_good_name()).append("*").append(godEntity.getUpdate_consume())
                        .append("\n有效期：").append(godEntity.getBless_expire())
                        .append("\n").append(isDouDou ? "已开启豆豆自动购买" : "已关闭豆豆自动购买")
                        .append("\n").append(godEntity.getUpdate_good_name()).append(" 剩余：").append(godEntity.getUpdate_good_have());
                if(Integer.valueOf(godEntity.getLevel())<10){
                    stringBuilder.append("\n\n升级分析")
                        .append("\n升级成功率：").append(Float.valueOf(godEntity.getUpdate_success_rate()) * 100).append("%")
                        .append("\n单次强化：").append(godEntity.getBless_gain_if_lose()).append("祝福")
                        .append("\n保底次数：").append(times)
                        .append("\n需要材料：").append(need)
                        .append("\n需要积分：").append(need * 40)
                        .append("\n升级积分 剩余：").append(points - need * 40)
                        .append("\n")
                        .append(points - need * 40 > 0 ? "建议强化" : "不建议强化");
                }
                content.setText(stringBuilder.toString());
            } else {
                if (godEntity.getSkills().size() > 0) {
                    GodSkillEntity godSkillEntity = godList.get(godSelect * 2).getSkills().get(godThreadSelect);
                    boolean isDouDou = godSkillEntity.getAuto_buy_skill_good().equals("1");
                    isDou.setChecked(isDouDou);
                    oneTimesNeed = Integer.valueOf(godSkillEntity.getUpdate_consume_good_num());
                    haveStrengthening = essence;
                    StringBuilder stringBuilder = new StringBuilder();
                    if(Integer.valueOf(godSkillEntity.getSkill_level())<10) {
                        stringBuilder.append(godSkillEntity.getSkill_name())
                                .append("\n等级：").append(godSkillEntity.getSkill_level())
                                .append("\n战斗力：").append(godSkillEntity.getSkill_fighting_capacity())
                                .append("\n成功率：").append(godSkillEntity.getSucess_desc())
                                .append("\n").append(isDouDou ? "已开启豆豆自动购买" : "已关闭豆豆自动购买")
                                .append("\n升级消耗：").append("神密精华*" + godSkillEntity.getUpdate_consume_good_num())
                                .append("\n当前效果：").append(godSkillEntity.getSkill_desc())
                                .append("\n升级效果：").append(godSkillEntity.getNext_skill_desc())
                                .append("\n神密精华 剩余：").append(essence);
                    }else{
                        stringBuilder.append(godSkillEntity.getSkill_name())
                                .append("\n等级：").append(godSkillEntity.getSkill_level())
                                .append("\n战斗力：").append(godSkillEntity.getSkill_fighting_capacity())
                                .append("\n成功率：").append(godSkillEntity.getSucess_desc())
                                .append("\n").append(isDouDou ? "已开启豆豆自动购买" : "已关闭豆豆自动购买")
                                .append("\n当前效果：").append(godSkillEntity.getSkill_desc())
                                .append("\n神密精华 剩余：").append(essence);
                    }
                    content.setText(stringBuilder.toString());
                } else {
                    ToastUtils.show(MaxiCostumeFragment.this.getActivity(), "该神装无技能，请选择其他神装");
                }
            }
        });
    }

    private void searchEssence() {
        enhanceService.getBackpackInfoList(new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                List<BackpackEntity> list = (List<BackpackEntity>) obj.getData();
                for (BackpackEntity backpackEntity : list) {
                    if (backpackEntity.getName().equals("神秘精华")) {
                        essence = Integer.valueOf(backpackEntity.getNum());
                        resetTextView();
                    }
                }
            }
            @Override
            public void onFailure(ResultEntity obj) {
                searchEssence();
            }
        });
    }

    // 查询积分
    private void searchPoints() {
        getActivity().runOnUiThread(() -> {
            pointsText.setText("正在加载积分...");
        });
        // 神装武器积分
        if (godSecondSelect == 0) {
            // 特殊的竞技场积分
            if (godSelect == 0 || godSelect == 1) {
                enhanceService.getShopAthleticsList(new MyCallBack() {
                    @Override
                    public void onSuccess(ResultEntity obj) {
                        points = (Integer) obj.getData();
                        resetTextView();
                    }
                    @Override
                    public void onFailure(ResultEntity obj) {
                        searchPoints();
                    }
                });
            } else {
                Integer type;
                if (godSelect == 2) {
                    type = 5;
                } else if (godSelect == 3 || godSelect == 4) {
                    type = 6;
                } else {
                    type = 7;
                }
                jzJf(type);
            }
        } else {
            // 技能加载积分
            enhanceService.getShopInfoList(7, new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    points = (Integer) obj.getData();
                    Log.d("TAG", "onSuccess: points:" + points);
                    resetTextView();
                    searchEssence();
                }

                @Override
                public void onFailure(ResultEntity obj) {
                    searchPoints();
                }
            });
        }
    }
    // 查询公共积分
    private void jzJf(Integer type) {
        enhanceService.getShopInfoList(type, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                points = (Integer) obj.getData();
                resetTextView();
            }

            @Override
            public void onFailure(ResultEntity obj) {
                searchPoints();
            }
        });
    }

    // 豆豆点击
    private void toDouDou() {
        isDou.setOnCheckedChangeListener((compoundButton, b) -> {
            int op = godSecondSelect == 1 ? 7 : 4; // 设置 op 值
            int buy = b ? 1 : 0; // 设置 buy 值
            String sql = "&op=" + op + "&auto_buy=" + buy;
            enhanceService.toAutoOpenClose(sql, new MyCallBack() {
                @Override
                public void onSuccess(ResultEntity obj) {
                    initData();
                }

                @Override
                public void onFailure(ResultEntity obj) {
                    show(obj.getMsg());
                }
            });
        });
    }

    // 强化神装一次
//    private void toUpMaxiCostume(Integer time) {
////        isCai.isChecked();
//        String sql;
//
//        // 神装强化
//        if (godSecondSelect == 0) {
//            if (time == 1) {
//                // 强化一次
//                sql = "&op=1";
//            } else {
//                // 强化十次
//                sql = "&op=5";
//            }
//            if (isCai.isChecked()) {
//                if (time == 1) {
//                    if (haveStrengthening >= oneTimesNeed) {
//                        toUp(sql);
//                    } else {
//                        // 兑换神装神凯
//                        String duihuan = "";
//                        if (godSelect < 2) {
//                            if (godSelect == 0) {
//                                duihuan = "3573";
//                            } else {
//                                duihuan = "3574";
//                            }
//                            toDuiHuan(duihuan, oneTimesNeed - haveStrengthening);
//                            try {
//                                Thread.sleep(3000);
//                            } catch (InterruptedException e) {
//                                e.printStackTrace();
//                            }
//                            toUp(sql);
//                        } else {
//                            duihuan = "";
//                            // 兑换其他的
//                            if (godSelect == 2) {
//                                duihuan = "1100";
//                            } else if (godSelect == 3) {
//                                duihuan = "1200";
//                            } else if (godSelect == 4) {
//                                duihuan = "1201";
//                            } else if (godSelect == 5) {
//                                duihuan = "1205";
//                            }
//                            duiHuanOther(duihuan + "&times=" + (oneTimesNeed - haveStrengthening));
//                            try {
//                                Thread.sleep(3000);
//                            } catch (InterruptedException e) {
//                                e.printStackTrace();
//                            }
//                            toUp(sql);
//                        }
//                    }
//                } else if (time == 10) {
//                    if (haveStrengthening >= oneTimesNeed * 10) {
//                        toUp(sql);
//                    } else {
//                        // 兑换神装神凯
//                        String duihuan;
//                        if (godSelect < 2) {
//                            if (godSelect == 0) {
//                                duihuan = "3573";
//                            } else {
//                                duihuan = "3574";
//                            }
//                            toDuiHuan(duihuan, oneTimesNeed * 10 - haveStrengthening);
//                            try {
//                                Thread.sleep(5000);
//                            } catch (InterruptedException e) {
//                                e.printStackTrace();
//                            }
//                            toUp(sql);
//                        } else {
//                            // 兑换其他的
//                            duihuan = "";
//                            // 兑换其他的
//                            if (godSelect == 2) {
//                                duihuan = "1100";
//                            } else if (godSelect == 3) {
//                                duihuan = "1200";
//                            } else if (godSelect == 4) {
//                                duihuan = "1201";
//                            } else if (godSelect == 5) {
//                                duihuan = "1205";
//                            }
//                            duiHuanOther(duihuan + "&times=" + (oneTimesNeed * 10 - haveStrengthening));
//                            try {
//                                Thread.sleep(2000);
//                            } catch (InterruptedException e) {
//                                e.printStackTrace();
//                            }
//                            toUp(sql);
//                        }
//                    }
//                }
//
//            } else {
//                toUp(sql);
//            }
//            // 强化技能
//        } else if (godSecondSelect == 1) {
//            //强化技能
//            if (time == 1) {
//                sql = "&op=3";
//            } else {
//                sql = "&op=8";
//            }
//            if (isCai.isChecked()) {
//                if (time == 1) {
//                    if (haveStrengthening >= oneTimesNeed) {
//                        toUpSkill(sql);
//                    } else {
//                        duiHuanOther("1206&times=" + (oneTimesNeed - haveStrengthening));
//                        try {
//                            Thread.sleep(2000);
//                        } catch (InterruptedException e) {
//                            e.printStackTrace();
//                        }
//                        toUpSkill(sql);
//                    }
//                } else if (time == 10) {
//                    if (haveStrengthening >= oneTimesNeed * 10) {
//                        toUpSkill(sql);
//                    } else {
//                        duiHuanOther("1206&times=" + (oneTimesNeed * 10 - haveStrengthening));
//                        try {
//                            Thread.sleep(2000);
//                        } catch (InterruptedException e) {
//                            e.printStackTrace();
//                        }
//                        toUpSkill(sql);
//                    }
//                }
//            } else {
//                toUpSkill(sql);
//            }
//        }
//    }
    private void toUpMaxiCostume(Integer time) {
        String sql;
        boolean needExchange = false;
        String exchangeCode = "";
        int exchangeTimes = 0;

        // Determine the operation
        if (godSecondSelect == 0) { // 神装强化
            sql = time == 1 ? "&op=1" : "&op=5";
        } else { // 强化技能
            sql = time == 1 ? "&op=3" : "&op=8";
        }

        // Check if materials need to be exchanged
        if (isCai.isChecked()) {
            int requiredMaterials = time == 1 ? oneTimesNeed : oneTimesNeed * 10;
            if (haveStrengthening < requiredMaterials) {
                needExchange = true;
                exchangeTimes = requiredMaterials - haveStrengthening;
                exchangeCode = determineExchangeCode();
            }
        }

        // Perform the exchange if needed
        if (needExchange) {
            performExchange(exchangeCode, exchangeTimes);
            try {
                Thread.sleep(time == 1 ? 3000 : 5000); // Adjust sleep time based on the number of times
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        // Perform the upgrade
        performUpgrade(sql);
    }

    private String determineExchangeCode() {
        if (godSecondSelect == 0) {
            switch (godSelect) {
                case 0:
                    return "3573";
                case 1:
                    return "3574";
                case 2:
                    return "1100";
                case 3:
                    return "1200";
                case 4:
                    return "1201";
                case 5:
                    return "1205";
                default:
                    return "1206";
            }
        } else {
            return "1206";
        }
    }

    private void performExchange(String code, int times) {
        if (godSecondSelect == 0 && (godSelect == 0 || godSelect == 1)) {
            toDuiHuan(code, times);
        } else {
            duiHuanOther(code + "&times=" + times);
        }
    }

    private void performUpgrade(String sql) {
        if (godSecondSelect == 0) {
            toUp(sql);
        } else {
            toUpSkill(sql);
        }
    }

    //    private void toDuiHuan(String sql, Integer times) {
//        if (times >= 10) {
//            String s = sql + "&times=10";
//            duiHuan(s);
//            try {
//                Thread.sleep(300);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            toDuiHuan(sql, times - 10);
//        } else {
//            for (int i = 0; i < times; i++) {
//                duiHuan(sql + "&times=1");
//                try {
//                    Thread.sleep(300);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//    }
    private void toDuiHuan(String baseSql, Integer times) {
        final int MAX_TIMES = 10;
        while (times > 0) {
            int currentBatch = Math.min(times, MAX_TIMES);
            String sql = baseSql + "&times=" + currentBatch;
            duiHuan(sql);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            times -= currentBatch;
        }
    }


    private void duiHuanOther(String sql) {
        Log.d("TAG", "其他的兑换onSuccess: " + sql);
        enhanceService.toExchangeArenaOther(sql, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                Log.d("TAG", "onSuccess: " + obj.getMsg());
            }

            @Override
            public void onFailure(ResultEntity obj) {
                Log.d("TAG", "error: " + obj.getMsg());
            }
        });
    }

    private void duiHuan(String sql) {
        Log.d("TAG", "神兵，神凯onSuccess: " + sql);
        enhanceService.toExchangeArena(sql, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                Log.d("TAG", "onSuccess: " + obj.getMsg());
            }

            @Override
            public void onFailure(ResultEntity obj) {
                Log.d("TAG", "error: " + obj.getMsg());
            }
        });
    }

    private void toUp(String sql) {
        Log.d("TAG", "toUp: " + godSelect + sql);
        enhanceService.toUpMaxiCostume(godSelect + sql, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                show(obj.getMsg());
                initData();
            }

            @Override
            public void onFailure(ResultEntity obj) {
                show(obj.getMsg());
                initData();
            }
        });
    }

    private void toUpSkill(String sql) {
        String id = godList.get(godSelect * 2).getSkills().get(godThreadSelect).getSkill_id();
//        Log.d("TAG", "toUpSkill: " + id + sql);
        enhanceService.toUpMaxiCostumeSkill(id + sql, new MyCallBack() {
            @Override
            public void onSuccess(ResultEntity obj) {
                show(obj.getMsg());
                initData();
            }

            @Override
            public void onFailure(ResultEntity obj) {
                show(obj.getMsg());
                initData();
            }
        });
    }

    private void show(String msg) {
        getActivity().runOnUiThread(() -> {
            ToastUtils.show(MaxiCostumeFragment.this.getActivity(), msg);
        });
    }

}