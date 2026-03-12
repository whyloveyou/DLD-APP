package com.rarely.dld.other;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import androidx.annotation.Nullable;

import com.rarely.dld.R;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.other.auto.AutoUploadActivity;
import com.rarely.dld.util.ToastUtils;

public class SettingActivity  extends BaseActivity implements SeekBar.OnSeekBarChangeListener {

    private static final int REQUEST_CODE_DEFAULT_BROWSER = 1001;
    private SharedPreferences.Editor editor;
    private SharedPreferences prefs;
    private TextView tv_color;
    private TextView red_text;
    private TextView green_text;
    private TextView blue_text;
    private SeekBar red;
    private SeekBar blue;
    private SeekBar green;
    private Button btnDefault;
    private ActivityResultLauncher<Intent> activityResultLauncher;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);
        setupActionBar();
        // 读取字体大小
        prefs = getSharedPreferences("setting", MODE_PRIVATE);
        activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {

                    }
                }
        );
        Button update = findViewById(R.id.checkUpdate);
        update.setOnClickListener(v -> {
            Intent intent = new Intent(SettingActivity.this, AutoUploadActivity.class);
            startActivity(intent);
        });
        // 获取编辑器
        editor = prefs.edit();
        setFontSize();
        initBackground();
        initGameSetting();
        btnDefault = findViewById(R.id.btn_default);
        btnDefault.setOnClickListener(v -> {
            openDefaultBrowserSettings();
        });
        // 添加qq群
        findViewById(R.id.consume_qq_id_text).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("mqqapi://card/show_pslcard?src_type=internal&version=1&card_type=group&uin=16407659"));
            startActivity(intent);
        });
        setDefaultEditor();
    }
    private void initGameSetting(){
        // 是否开启不领取经验
        CheckBox without_experience = findViewById(R.id.without_experience);
        CheckBox without_underline = findViewById(R.id.without_underline);
        CheckBox consume_money = findViewById(R.id.consume_money);
        CheckBox open_hero_fight = findViewById(R.id.open_hero_fight);
        CheckBox open_hero_fight_splicing = findViewById(R.id.open_hero_fight_splicing);
        CheckBox save_screenshots = findViewById(R.id.save_screenshots);
        CheckBox consume_no_money = findViewById(R.id.consume_no_money);
        // 是否开启不消耗豆豆/斗币
        without_experience.setChecked(prefs.getBoolean("withoutExperience", false));
        without_underline.setChecked(prefs.getBoolean("withoutUnderline", false));
        consume_money.setChecked(prefs.getBoolean("consumeMoney", false));
        open_hero_fight.setChecked(prefs.getBoolean("open_hero_fight", true));
        open_hero_fight_splicing.setChecked(prefs.getBoolean("open_hero_fight_splicing", false));
        save_screenshots.setChecked(prefs.getBoolean("save_screenshots", true));
        consume_no_money.setChecked(prefs.getBoolean("consume_no_money", false));
        without_experience.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("withoutExperience", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启不领取经验":"已关闭不领取经验");
        });
        without_underline.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("withoutUnderline", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启禁用下划线":"已关闭禁用下划线");
        });
        consume_money.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("consumeMoney", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启防误触扣豆豆/斗币":"已关闭防误触扣豆豆/斗币");
        });
        consume_no_money.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("consume_no_money", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启不用鹅币购买":"已关闭不用鹅币购买");
        });
        open_hero_fight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("open_hero_fight", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启侠士战斗记录":"已关闭侠士战斗记录");
        });

        open_hero_fight_splicing.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("open_hero_fight_splicing", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启侠士战斗拼接":"已关闭侠士战斗拼接");
        });
        save_screenshots.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("save_screenshots", isChecked);
            editor.apply();
            ToastUtils.show(SettingActivity.this, isChecked?"已开启保存截图":"已关闭保存截图");
        });



    }
    private void initBackground(){
        tv_color = findViewById(R.id.tv_backcolor);
        green = findViewById(R.id.color_green);
        red = findViewById(R.id.color_red);
        blue = findViewById(R.id.color_blue);
        red_text = findViewById(R.id.color_red_text);
        green_text = findViewById(R.id.color_green_text);
        blue_text = findViewById(R.id.color_blue_text);
        tv_color.setTextColor(prefs.getInt("backgroundColor", -1));
        red.setProgress(prefs.getInt("red", 255));
        green.setProgress(prefs.getInt("green", 255));
        blue.setProgress(prefs.getInt("blue", 255));
        red_text.setText("红:"+red.getProgress());
        green_text.setText("绿:"+green.getProgress());
        blue_text.setText("蓝:"+blue.getProgress());
        red.setOnSeekBarChangeListener(this);
        green.setOnSeekBarChangeListener(this);
        blue.setOnSeekBarChangeListener(this);

    }
    private void previewBackground(SeekBar seekBar, int progress){
        switch (seekBar.getId()){
            case R.id.color_red:
                tv_color.setTextColor(Color.rgb(progress, green.getProgress(), blue.getProgress()));
                red_text.setText("红:"+progress);
                break;
            case R.id.color_green:
                tv_color.setTextColor(Color.rgb(red.getProgress(), progress, blue.getProgress()));
                green_text.setText("绿:"+progress);
                break;
            case R.id.color_blue:
                tv_color.setTextColor(Color.rgb(red.getProgress(), green.getProgress(), progress));
                blue_text.setText("蓝:"+progress);
                break;
        }
    }
    private void setBackgroundColor(){
        int color = Color.rgb(red.getProgress(), green.getProgress(), blue.getProgress());
        editor.putInt("red", red.getProgress());
        editor.putInt("green", green.getProgress());
        editor.putInt("blue", blue.getProgress());
        editor.putInt("backgroundColor", color);
        String hexColor = String.format("#%06X", (0xFFFFFF & color));
        editor.putString("hexColor", hexColor);
        editor.apply(); // 或者使用commit()方法
    }
    private void setFontSize(){
        SeekBar sb = findViewById(R.id.sb_size);
        Integer fs = prefs.getInt("fontSize",75);
        TextView tv = findViewById(R.id.tv_size);
        tv.setText(fs.toString());
        sb.setProgress(fs);
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // 在这里处理进度变化的逻辑
                tv.setText(progress+"");
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // 开始拖动时的处理
            }
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                editor.putInt("fontSize", seekBar.getProgress());
                editor.apply(); // 或者使用commit()方法
            }
        });
    }
    private void setDefaultEditor() {
////         设置默认浏览器
//        if (isDefaultBrowserSet()) {
            btnDefault.setText("当前默认浏览器："+getDefaultBrowser());
//        } else {
//            btnDefault.setText("当前默认浏览器：未设置");
//        }

// 获取当前默认浏览器
//        String defaultBrowserPackageName = getDefaultBrowser();
//        if (defaultBrowserPackageName != null) {
//            // 获取应用程序信息
//            ApplicationInfo appInfo = null;
//            try {
//                appInfo = getPackageManager().getApplicationInfo(defaultBrowserPackageName, PackageManager.GET_META_DATA);
//            } catch (PackageManager.NameNotFoundException e) {
//                e.printStackTrace();
//            }
//            if (appInfo != null) {
//                // 应用程序名称
//                String appName = (String) getPackageManager().getApplicationLabel(appInfo);
//                btnDefault.setText("当前默认浏览器："+appName);
//                // 应用程序图标
////                Drawable appIcon = getPackageManager().getApplicationIcon(appInfo);
////                appIconImageView.setVisibility(View.VISIBLE);
////                appIconImageView.setImageDrawable(appIcon);
//
//                // 可以获取更多信息，例如版本号等
//                // String appVersion = getPackageManager().getPackageInfo(defaultBrowserPackageName, 0).versionName;
//            }
//        }else{
//            btnDefault.setText("当前默认浏览器：浏览器");
////            appIconImageView.setVisibility(View.GONE);
//        }
    }
    private void openDefaultBrowserSettings() {
            Intent intent;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                intent = new Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS);
            } else {
                intent = new Intent(Settings.ACTION_SETTINGS);
            }
            activityResultLauncher.launch(intent);
    }
    private boolean isDefaultBrowserSet() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.example.com"));
        return intent.resolveActivity(getPackageManager()).getPackageName().equals(getPackageName());
//        // Example of launching an activity
//        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://example.com"));
//        activityResultLauncher.launch(intent);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        ToastUtils.show(this,"设置成>>>>???"+resultCode);

//        if (requestCode == REQUEST_CODE_DEFAULT_BROWSER) {
//             处理设置返回的结果
            if (isDefaultBrowserSet()) {
                // 用户已设置默认浏览器，继续您的应用逻辑
                ToastUtils.show(this,"设置成功！");
            } else {
                // 用户未设置默认浏览器，可能需要提示用户设置
                ToastUtils.show(this,"设置失败！");
            }
            setDefaultEditor();
//        }
    }
    private String getDefaultBrowser() {
//        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.example.com"));
//        ResolveInfo resolveInfo = getPackageManager().resolveActivity(browserIntent, PackageManager.MATCH_DEFAULT_ONLY);
//        if (resolveInfo != null && resolveInfo.activityInfo != null) {
//            return resolveInfo.activityInfo.packageName;
//        }
//        return null;
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfo = getPackageManager().resolveActivity(browserIntent, PackageManager.MATCH_DEFAULT_ONLY);
        if (resolveInfo != null && resolveInfo.activityInfo != null) {
            String packageName = resolveInfo.activityInfo.packageName;
            PackageManager packageManager = getPackageManager();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
                CharSequence appName = packageManager.getApplicationLabel(applicationInfo);
                return appName.toString();
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
        previewBackground(seekBar,i);
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
        setBackgroundColor();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}