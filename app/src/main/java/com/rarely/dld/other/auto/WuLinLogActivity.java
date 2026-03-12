package com.rarely.dld.other.auto;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.DayViewDecorator;
import com.prolificinteractive.materialcalendarview.DayViewFacade;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.OnMonthChangedListener;
import com.prolificinteractive.materialcalendarview.spans.DotSpan;
import com.rarely.dld.R;

import com.rarely.dld.adapter.log.WuLinLogRecyclerAdapter;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.ResultEntity;
import com.rarely.dld.bean.log.AutoLogEntity;
import com.rarely.dld.emun.JoinUrls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.interceptor.MyCallBack;
import com.rarely.dld.intf.UserInfoIt;
import com.rarely.dld.intf.impl.UserInfoImpl;
import com.rarely.dld.util.ToastUtils;
import com.rarely.dld.util.Utils;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WuLinLogActivity extends BaseActivity {

    private SharedPreferences.Editor editor;
    private SharedPreferences prefs;

    private Button loadAllButton;
    private UserInfoIt userInfoIt;
    private List<AutoLogEntity> listEntity = new ArrayList<>();
    private RecyclerView gridView;
    private MaterialCalendarView calendarView;
    private WuLinLogRecyclerAdapter logAdapter;
    private List<AutoLogEntity> allLogData = new ArrayList<>();
    private List<AutoLogEntity> allLogDataTemp = new ArrayList<>();
    private Map<String, List<AutoLogEntity>> dateLogMap = new HashMap<>();
    private TextView selectedDateText;
    private LinearLayout dateContentContainer;
    private Map<String, String> dateWeatherMap = new HashMap<>();
    private ExecutorService executorService;
    private Handler mainHandler;
    private Map<String, Boolean> loadedMonths = new HashMap<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wulin_log);

        initViews();
        initBackgroundTasks();
        loadData();
        setupCalendar();
        setupActionBar();
    }

    private void initBackgroundTasks() {
        executorService = Executors.newFixedThreadPool(2);
        mainHandler = new Handler(Looper.getMainLooper());
    }

    private void initViews() {
        prefs = getSharedPreferences("wulin"+ AuthInterceptor.getInstance().getQq(), MODE_PRIVATE);
        editor = prefs.edit();

        loadAllButton = findViewById(R.id.loadAllInfo);
        loadAllButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadAllButton.setVisibility(View.GONE);
                loadRealData("all");
            }
        });
        String logData = prefs.getString("wulin"+ AuthInterceptor.getInstance().getQq(), "[]");
        allLogDataTemp = new Gson().fromJson(logData, new com.google.gson.reflect.TypeToken<List<AutoLogEntity>>(){}.getType());
        userInfoIt = new UserInfoImpl();
        calendarView = findViewById(R.id.calendarView);
        dateContentContainer = findViewById(R.id.date_content_container);
    }

    private void setupCalendar() {
        // 禁用日期选择
        calendarView.setSelectionMode(MaterialCalendarView.SELECTION_MODE_NONE);
        calendarView.setAllowClickDaysOutsideCurrentMonth(false);

        // 添加节流处理
        final long[] lastUpdate = {0};
        final int THROTTLE_DELAY = 500; // 500ms节流延迟
        calendarView.setOnMonthChangedListener(new OnMonthChangedListener() {
            @Override
            public void onMonthChanged(MaterialCalendarView widget, CalendarDay date) {
                long currentTime = System.currentTimeMillis();
                if (currentTime - lastUpdate[0] > THROTTLE_DELAY) {
                    lastUpdate[0] = currentTime;
                    loadMonthData(date.getYear(), date.getMonth() + 1);
                }
            }
        });


//        calendarView.setOnMonthChangedListener(new OnMonthChangedListener() {
//            @Override
//            public void onMonthChanged(MaterialCalendarView widget, CalendarDay date) {
//                loadMonthData(date.getYear(), date.getMonth() + 1);
//            }
//        });
    }

    private void loadMonthData(int year, int month) {
        String yearMonth = String.format("%04d-%02d", year, month);
        loadLogDataFromNetworkForMonth(yearMonth);
    }

    private void loadLogDataFromNetworkForMonth(String yearMonth) {
        simulateMonthData(yearMonth);
    }

    private void simulateMonthData(String yearMonth) {
        groupDataByDate();
        updateCalendarDecoratorsAsync();
    }

    private void loadRealData(String day) {
        // 以后再改
        Map<String, Object> params = new HashMap<>();
        params.put("id", day); // 查询最近3天的数据
        String paramsJson = new Gson().toJson(params);
    userInfoIt.postRequestClient(JoinUrls.AUTO_FIGHT_LOG.getUrl(), paramsJson, new MyCallBack() {
        @Override
        public void onSuccess(ResultEntity obj) {
            List<Map> list = (List<Map>) obj.getData();
            List<AutoLogEntity> newLogData = new ArrayList<>();

            for (Map map1 : list) {
                AutoLogEntity autoLogEntity = new Gson().fromJson(new Gson().toJson(map1), AutoLogEntity.class);
                newLogData.add(autoLogEntity);
            }

            if("all".equals(day)){
                allLogData = newLogData;
            }else {
                // 合并新数据与现有数据
                mergeLogData(newLogData);
            }
            // 保存到SharedPreferences
            String logDataJson = new Gson().toJson(allLogData);
            editor.putString("wulin" + AuthInterceptor.getInstance().getQq(), logDataJson);
            editor.apply();

            buildDateWeatherMap();
            groupDataByDate();
            updateCalendarDecoratorsAsync();
//            showAllDateContents();
//            List<Map> list = (List<Map>) obj.getData();
//            allLogData.clear();
//
//            for (Map map1 : list) {
//                AutoLogEntity autoLogEntity = new Gson().fromJson(new Gson().toJson(map1), AutoLogEntity.class);
//                allLogData.add(autoLogEntity);
//            }
//
//            // 保存到SharedPreferences
//            String logDataJson = new Gson().toJson(allLogData);
//            editor.putString("wulin" + AuthInterceptor.getInstance().getQq(), logDataJson);
//            editor.apply();
//
//            buildDateWeatherMap();
//            groupDataByDate();
//            updateCalendarDecoratorsAsync();
//            showAllDateContents();
        }

        @Override
        public void onFailure(ResultEntity obj) {
            runOnUiThread(() -> {
                ToastUtils.show(WuLinLogActivity.this, "数据加载失败");
            });
        }
    });
}
    private void mergeLogData(List<AutoLogEntity> newLogData) {
        // 创建一个map来存储现有数据，以创建时间为key
        Map<String, AutoLogEntity> existingDataMap = new HashMap<>();
        for (AutoLogEntity log : allLogData) {
            existingDataMap.put(log.getCreateTime(), log);
        }

        // 添加或更新新数据
        for (AutoLogEntity newLog : newLogData) {
            existingDataMap.put(newLog.getCreateTime(), newLog);
        }

        // 清空并重新填充allLogData，按时间倒序排列
        allLogData.clear();
        List<String> sortedKeys = new ArrayList<>(existingDataMap.keySet());
        Collections.sort(sortedKeys, Collections.reverseOrder());

        for (String key : sortedKeys) {
            allLogData.add(existingDataMap.get(key));
        }
    }

    private void loadData() {
//        if (allLogDataTemp.size()==0) {
//            loadRealData();
//        }else {
//            if (!Utils.isToday(allLogData.get(0).getCreateTime().substring(0,10))){
//                if (!Utils.isBeforeHour(13)){
//                    loadRealData();
//                }
//            }
//        }
        String type = "7";
        allLogData.clear();
        if (allLogDataTemp != null && !allLogDataTemp.isEmpty()) {
            allLogData.addAll(allLogDataTemp);
            buildDateWeatherMap();
            groupDataByDate();
            updateCalendarDecoratorsAsync();
//            showAllDateContents();
        }
        // 判断是否需要从网络加载最新数据
        boolean needLoadFromNetwork = false;

        if (allLogDataTemp == null || allLogDataTemp.isEmpty()) {
            // 缓存为空，必须从网络加载
            needLoadFromNetwork = true;
            type = "all";
        } else {
            // 检查缓存数据是否为今天的数据
            String firstLogDate = allLogDataTemp.get(0).getCreateTime().substring(0, 10);
            if (!Utils.isToday(firstLogDate)) {
                // 缓存不是今天的数据，且当前时间已过13点，需要更新数据
                if (!Utils.isBeforeHour(13)) {
                    needLoadFromNetwork = true;
                }
            }
        }
//        allLogDataTemp.remove(0);
        if (needLoadFromNetwork) {
            loadRealData(type);
        }
//        // 判断是否需要从网络加载最新数据
//        if (allLogDataTemp == null || allLogDataTemp.isEmpty()) {
//            // 缓存为空，必须从网络加载
//            loadRealData();
//        } else {
//            // 检查缓存数据是否为今天的数据
//                String firstLogDate = allLogDataTemp.get(0).getCreateTime().substring(0, 10);
//                if (!Utils.isToday(firstLogDate)) {
//                    // 缓存不是今天的数据，且当前时间已过13点，需要更新数据
//                    if (!Utils.isBeforeHour(13)) {
//                        loadRealData();
//                    }
//                }
//
//        }
    }

    private void buildDateWeatherMap() {
        dateWeatherMap.clear();
        for (AutoLogEntity log : allLogData) {
            dateWeatherMap.put(log.getCreateTime(), log.getDescription());
        }
    }

    private void groupDataByDate() {
        dateLogMap.clear();

        for (AutoLogEntity log : allLogData) {
            String date = log.getCreateTime();
            if (!dateLogMap.containsKey(date)) {
                dateLogMap.put(date, new ArrayList<AutoLogEntity>());
            }
            dateLogMap.get(date).add(log);
        }
    }

    private void updateCalendarDecoratorsAsync() {
//        // 在下一帧执行，避免阻塞当前帧
//        mainHandler.post(new Runnable() {
//            @Override
//            public void run() {
//                updateCalendarDecorators();
//            }
//        });
        // 添加节流机制，避免频繁更新
        mainHandler.removeCallbacksAndMessages(null); // 移除之前的更新任务
        mainHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                updateCalendarDecorators();
            }
        }, 300); // 延迟300ms执行，减少频繁刷新
    }

private void updateCalendarDecorators() {
    calendarView.removeDecorators();

    // 为有数据的日期添加装饰器（普通标记）
    for (String date : dateLogMap.keySet()) {
        try {
            String[] parts = date.substring(0, 10).split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]); // CalendarDay使用0-based月份
            int day = Integer.parseInt(parts[2]);

//            Log.d("CalendarDebug", "Processing date: " + date + " -> CalendarDay: " + year + "-" + month + "-" + day);

            CalendarDay calendarDay = CalendarDay.from(year, month , day);
            calendarView.addDecorator(new EventDecorator(Color.TRANSPARENT, Collections.singletonList(calendarDay)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 为有天气信息的日期添加自定义装饰器（显示日期和天气）
    for (Map.Entry<String, String> entry : dateWeatherMap.entrySet()) {
        try {
            String date = entry.getKey();
            String weather = entry.getValue();
            String[] parts = date.substring(0, 10).split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]); // CalendarDay使用0-based月份
            int day = Integer.parseInt(parts[2]);

//            Log.d("CalendarDebug", "Processing weather for date: " + date + " -> CalendarDay: " + year + "-" + month + "-" + day + ", Weather: " + weather);

            CalendarDay calendarDay = CalendarDay.from(year, month, day);
            calendarView.addDecorator(new WeatherDecorator(Collections.singletonList(calendarDay), weather, day));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


    // 普通事件装饰器（点状标记）
    public class EventDecorator implements DayViewDecorator {
        private final int color;
        private final HashSet<CalendarDay> dates;

        public EventDecorator(int color, Collection<CalendarDay> dates) {
            this.color = color;
            this.dates = new HashSet<>(dates);
        }

        @Override
        public boolean shouldDecorate(CalendarDay day) {
            return dates.contains(day);
        }

        @Override
        public void decorate(DayViewFacade view) {
            view.addSpan(new DotSpan(0, color));
        }
    }

    // 天气信息装饰器（在日期上显示日期和天气信息）
    public class WeatherDecorator implements DayViewDecorator {
        private final HashSet<CalendarDay> dates;
        private final String weatherText;
        private final int dayNumber;

        public WeatherDecorator(Collection<CalendarDay> dates, String weatherText, int dayNumber) {
            this.dates = new HashSet<>(dates);
            this.weatherText = weatherText;
            this.dayNumber = dayNumber;
        }

        @Override
        public boolean shouldDecorate(CalendarDay day) {
            return dates.contains(day);
        }

        @Override
        public void decorate(DayViewFacade view) {
            view.addSpan(new DateWeatherSpan(dayNumber, weatherText));
        }
    }

    // 自定义Span用于在日期单元格中显示日期和天气信息（支持多行显示天气）
    public class DateWeatherSpan extends android.text.style.ReplacementSpan {
        private final int dayNumber;
        private final String[] weatherLines; // 使用数组存储分割后的天气信息
        private final Paint paint;
        private final float dayTextWidth;
        private final float maxWeatherTextWidth; // 保存最长一行天气文本的宽度
        private final int lineCount; // 天气信息的行数

        public DateWeatherSpan(int dayNumber, String weatherText) {
            this.dayNumber = dayNumber;
            // 将天气信息按 "|" 分割成多行
            this.weatherLines = weatherText.split("\\|");
            this.lineCount = this.weatherLines.length;
            this.paint = new Paint();
            this.paint.setAntiAlias(true);

            // 预计算文本宽度以提高性能
            this.paint.setTextSize(40f); // 日期字体大小
            this.dayTextWidth = this.paint.measureText(String.valueOf(dayNumber));

            this.paint.setTextSize(30f); // 天气字体大小 (可以比日期小一些)
            float maxWidth = 0;
            for (String line : weatherLines) {
                float width = this.paint.measureText(line);
                if (width > maxWidth) {
                    maxWidth = width;
                }
            }
            this.maxWeatherTextWidth = maxWidth;
        }

        @Override
        public int getSize(@NonNull Paint paint, CharSequence text, int start, int end, @Nullable android.graphics.Paint.FontMetricsInt fm) {
            // Span 的宽度应该是日期和天气文本中较宽的一个，加上一些边距
            return Math.max((int) dayTextWidth, (int) maxWeatherTextWidth) + 20;
        }

        @Override
        public void draw(@NonNull Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, @NonNull Paint paint) {
            this.paint.set(paint);
//            // 计算背景矩形的坐标
//            int size = getSize(paint, text, start, end, null);
//            float backgroundLeft = x;
//            float backgroundTop = top;
//            float backgroundRight = x + size;
//            float backgroundBottom = bottom;
//
//            // 绘制背景颜色（可以根据需要设置不同的背景色）
//            this.paint.setColor(Color.YELLOW); // 设置背景颜色
//            this.paint.setStyle(Paint.Style.FILL);
//            canvas.drawRect(backgroundLeft, backgroundTop, backgroundRight, backgroundBottom, this.paint);
            int size = getSize(paint, text, start, end, null);
            // 绘制日期数字 (居中)
            this.paint.setTextSize(35f);
            this.paint.setTypeface(Typeface.DEFAULT_BOLD);
            this.paint.setColor(Color.BLACK);
            String dayText = String.valueOf(dayNumber);
            float dayX = x + (getSize(paint, text, start, end, null) - dayTextWidth) / 2;
            // 调整 y 坐标，使日期在单元格上半部分居中
            canvas.drawText(dayText, dayX, y - 20, this.paint);

            // 绘制天气信息 (多行，居中)
            this.paint.setTextSize(35f); // 设置较小的字体大小
            this.paint.setTypeface(Typeface.DEFAULT);

            // 计算第一行天气文本的 y 坐标，使其在单元格下半部分开始
            // Paint.getTextSize() 大致等于文字高度
            // 可以根据需要微调 y 坐标
            float weatherStartY = y + 15; // 从日期下方 10px 开始绘制
            float lineHeight = this.paint.getTextSize() + 5; // 行高 = 字体大小 + 间距

            for (int i = 0; i < this.lineCount; i++) {
                String keyWord = " "+this.weatherLines[i].replace("强","")+" ";
                // 先绘制背景
                float weatherTextWidth = this.paint.measureText(keyWord);
                float weatherX = x + (size - weatherTextWidth) / 2;

                // 计算每行文字的背景区域
                float bgLeft = weatherX - 5;
                float bgTop = weatherStartY + i * lineHeight - this.paint.getTextSize();
                float bgRight = weatherX + weatherTextWidth + 5;
                float bgBottom = weatherStartY + i * lineHeight + 5;
                if (this.weatherLines[i].contains("武")){
                    // 背景颜色黄色
                    this.paint.setColor(ContextCompat.getColor(WuLinLogActivity.this, R.color.purple11));
                }else{
                    this.paint.setColor(ContextCompat.getColor(WuLinLogActivity.this, R.color.green11));
                    // 文字颜色设为白色
                }
                this.paint.setStyle(Paint.Style.FILL);
                canvas.drawRect(bgLeft, bgTop, bgRight, bgBottom, this.paint);
                if (this.weatherLines[i].contains("冠") || this.weatherLines[i].contains("亚")){
                    this.paint.setColor(ContextCompat.getColor(WuLinLogActivity.this, R.color.splendid));
                }else if (this.weatherLines[i].contains(":4强") || this.weatherLines[i].contains(":8强")){
                    this.paint.setColor(ContextCompat.getColor(WuLinLogActivity.this, R.color.red));
                }else{
                    this.paint.setColor(ContextCompat.getColor(WuLinLogActivity.this, R.color.weapon_normal));
                }
//                float weatherTextWidth = this.paint.measureText(this.weatherLines[i]);
//                float weatherX = x + (getSize(paint, text, start, end, null) - weatherTextWidth) / 2;
//                canvas.drawText(this.weatherLines[i], weatherX, weatherStartY + i * lineHeight, this.paint);
                canvas.drawText(keyWord, weatherX, weatherStartY + i * lineHeight, this.paint);
            }
        }
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }
}
