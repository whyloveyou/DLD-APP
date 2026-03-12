package com.rarely.dld.other;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Html;
import android.text.InputType;
import android.text.method.ScrollingMovementMethod;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.rarely.dld.MainActivity;
import com.rarely.dld.R;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.bean.base.KeyValueEntity;
import com.rarely.dld.emun.MobileUrls;
import com.rarely.dld.interceptor.AuthInterceptor;
import com.rarely.dld.util.ToastUtils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CookieManagerActivity extends BaseActivity {

    private SharedPreferences.Editor editor;
    private SharedPreferences prefs;
    private CookieAdapter cookieAdapter;
    private ListView loadingListView;
    private List<KeyValueEntity> list = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cookie_manager);
        setupActionBar();
        loadingListView = findViewById(R.id.cookie_manager_list);
        // 读取字体大小
        prefs = getSharedPreferences("cookies", MODE_PRIVATE);
        // 获取编辑器
        editor = prefs.edit();

        initGameSetting();
    }
    private void initGameSetting() {
        String json = prefs.getString("list", "[]");
        Gson gson = new Gson();
        Type listType = new TypeToken<ArrayList<KeyValueEntity>>() {
        }.getType();
        list = gson.fromJson(json, listType);
        setAdapterView();
        Button add_cookie = findViewById(R.id.add_cookie);
        Button add_cookie_login = findViewById(R.id.add_cookie_login);
        add_cookie_login.setOnClickListener(v -> {
//           如何在这里调用MainActivity.java 的 showCookieInputDialog方法
            showCookieInputDialog();
        });
        add_cookie.setOnClickListener(v -> {
            if (null == AuthInterceptor.getInstance().getQq()||"".equals(AuthInterceptor.getInstance().getQq())) {
                ToastUtils.show(this, "Cookie有误，保存失败!");
                return;
            }
            KeyValueEntity keyValueEntity = new KeyValueEntity(AuthInterceptor.getInstance().getQq(), AuthInterceptor.getInstance().getCookie());
            list.stream()
                    .filter(entity -> entity.getKey().equals(keyValueEntity.getKey()))
                    .findFirst()
                    .ifPresent(entity -> entity.setValue(keyValueEntity.getValue()));
            boolean flag = list.stream()
                    .anyMatch(entity -> entity.getKey().equals(keyValueEntity.getKey()));
            if (!flag) {
                list.add(keyValueEntity);
            }
            String json1 = new Gson().toJson(list);
            editor.putString("list", json1);
            editor.apply();
            setAdapterView();
            ToastUtils.show(this, flag ? "已更新 Cookie" : "添加成功！");
        });
    }
    private void setAdapterView() {
        cookieAdapter = new CookieAdapter(this, list, prefs, this::moveItemToTop);
        runOnUiThread(() -> loadingListView.setAdapter(cookieAdapter));
    }

    /**
     * 将指定位置的项移动到顶部
     * @param position 要移动的项的位置
     */
    private void moveItemToTop(int position) {
        if (position >= 0 && position < list.size() && position != 0) {
            KeyValueEntity item = list.remove(position);
            list.add(0, item);
            
            // 更新SharedPreferences
            String json = new Gson().toJson(list);
            editor.putString("list", json);
            editor.apply();
            
            // 刷新适配器
            cookieAdapter.notifyDataSetChanged();
            
            ToastUtils.show(this, "已将 " + item.getKey() + " 置顶");
        }
    }

    private void showCookieInputDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        // 创建一个LinearLayout
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(16, 16, 16, 16);

        // 创建一个TextView用于显示提示文本
        TextView textView = new TextView(this);
        String titleMsg = "<br/><span style='color:red'>***请勿将您的Cookie复制给陌生人***</span><br/><br/>粘贴Cookie点击登录切换账号<br/>";
        textView.setText(Html.fromHtml(titleMsg, Html.FROM_HTML_MODE_LEGACY));
        textView.setTextSize(16);
        // 设置局中显示
        textView.setGravity(Gravity.CENTER);
        layout.addView(textView);

        // 创建一个EditText用于输入Cookie
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        input.setLines(5); // 设置行数以便更好地显示多行文本
        input.setMaxLines(5);
        input.setVerticalScrollBarEnabled(true);
        input.setText(AuthInterceptor.getInstance().getCookie());
//        input.setEnabled(false);
        input.setMovementMethod(new ScrollingMovementMethod());

        // 创建一个蓝色边框的GradientDrawable
        GradientDrawable borderDrawable = new GradientDrawable();
        borderDrawable.setStroke(2, Color.GRAY); // 设置边框宽度和颜色
        borderDrawable.setCornerRadius(0); // 设置圆角半径

        // 将边框应用到EditText
        input.setBackground(borderDrawable);
        layout.addView(input);
        // 创建一个水平排列的LinearLayout
        LinearLayout buttonLayout = new LinearLayout(this);
        buttonLayout.setOrientation(LinearLayout.HORIZONTAL);
        buttonLayout.setWeightSum(2); // 设置权重总和为2

        // 创建一个复制按钮
        Button copyButton = new Button(this);
        copyButton.setText("复制");
        copyButton.setGravity(Gravity.CENTER);
        copyButton.setPadding(0, 5, 0, 5);
        copyButton.setTextColor(Color.parseColor("#FFFFFF"));
        copyButton.setBackgroundColor(Color.parseColor("#FF0000"));
        LinearLayout.LayoutParams copyButtonParams = new LinearLayout.LayoutParams(
                0, // 宽度设置为0，使用权重
                140, // 设置按钮高度
                1 // 权重设置为1
        );
        copyButtonParams.setMargins(0, 16, 8, 0); // 设置边距：上、右、下、左
        copyButton.setLayoutParams(copyButtonParams);
        copyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 获取剪贴板管理器
                ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                if (clipboard != null) {
                    ClipData clip = ClipData.newPlainText("Cookie", input.getText().toString());
                    clipboard.setPrimaryClip(clip);
                    ToastUtils.show(CookieManagerActivity.this,"Cookie 已复制到剪贴板");
                }
            }
        });
        buttonLayout.addView(copyButton);

        // 创建一个粘贴按钮
        Button pasteButton = new Button(this);
        pasteButton.setText("粘贴");
        copyButton.setGravity(Gravity.CENTER);
        copyButton.setPadding(0, 5, 0, 5);
        pasteButton.setTextColor(Color.parseColor("#FFFFFF"));
        pasteButton.setBackgroundColor(Color.parseColor("#1677FF"));
        LinearLayout.LayoutParams pasteButtonParams = new LinearLayout.LayoutParams(
                0, // 宽度设置为0，使用权重
//                LinearLayout.LayoutParams.WRAP_CONTENT, // 高度设置为包裹内容
                140, // 设置按钮高度
                1 // 权重设置为1
        );
        pasteButtonParams.setMargins(8, 16, 0, 0); // 设置边距：上、右、下、左
        pasteButton.setLayoutParams(pasteButtonParams);
        pasteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 获取剪贴板管理器
                ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                if (clipboard != null && clipboard.hasPrimaryClip()) {
                    ClipData clipData = clipboard.getPrimaryClip();
                    if (clipData != null && clipData.getItemCount() > 0) {
                        ClipData.Item item = clipData.getItemAt(0);
                        CharSequence text = item.getText();
                        if (text != null) {
                            input.setText(text);
                            ToastUtils.show(CookieManagerActivity.this,"粘贴成功！");
                        }
                    }
                }
            }
        });
        buttonLayout.addView(pasteButton);
        // 将按钮布局添加到主布局中
        layout.addView(buttonLayout);


        // 设置对话框视图
        builder.setView(layout);

        // 设置确定按钮
        builder.setPositiveButton("登录", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newCookie = input.getText().toString();
                newCookie = newCookie.replaceAll("[^\\x20-\\x7e]", "");
                List<String> listCookie = Arrays.asList(newCookie.split(";"));
                String saveCookie = "";
                int count = 0;
                for (String s : listCookie) {
                    if (s.indexOf("openId=")>=0||s.indexOf("accessToken=")>=0||s.indexOf("newuin=")>=0){
                        saveCookie += s+"; ";
                        count += 1;
                    }
                }
                if(saveCookie.length()>90 && count>=3) {
                    Intent intent = new Intent(CookieManagerActivity.this, MainActivity.class);
                    intent.putExtra("newCookie", saveCookie.trim()); // 传递一个字符串参数
                    startActivity(intent);
                }else{
                    ToastUtils.show(CookieManagerActivity.this,"请输入正确的Cookie");
                }
            }
        });

        // 设置取消按钮
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        builder.show();
    }
}



class CookieAdapter extends BaseAdapter {
    List<KeyValueEntity> dldInfoList;
    Context context;
    private int redColor;
    private int grayColor;
    private OnTopClickListener topClickListener;

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public interface OnTopClickListener {
        void onTopClick(int position);
    }

    public CookieAdapter(Context context, List<KeyValueEntity> dldInfoList, SharedPreferences prefs, OnTopClickListener topClickListener)
    {
        this.context = context;
        this.dldInfoList = dldInfoList;
        this.prefs = prefs;
        this.topClickListener = topClickListener;
        this.editor = prefs.edit(); // 获取 editor
        redColor = ContextCompat.getColor(context, R.color.red);
        grayColor = ContextCompat.getColor(context, R.color.text_view_default);
    }
    @Override
    public int getCount() {
        return dldInfoList != null ? dldInfoList.size() : 0;
    }

    @Override
    public Object getItem(int i) {
        return dldInfoList != null ? dldInfoList.get(i) : null;
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if(view == null){
            viewHolder = new ViewHolder();
            view = LayoutInflater.from(context).inflate(R.layout.activity_cookie_manager_list, null);
            viewHolder.num = view.findViewById(R.id.cookie_manager_num);
            viewHolder.key = view.findViewById(R.id.cookie_manager_qq);
            viewHolder.btnTop = view.findViewById(R.id.btn_top);
            viewHolder.parentView = view;
            view.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) view.getTag();
        }
        KeyValueEntity dld = dldInfoList.get(i);
        viewHolder.num.setText(String.valueOf(i+1));
        viewHolder.key.setText(dld.getKey());
        
        // 所有行都显示按钮，但第一行的按钮不可点击且显示为灰色
        viewHolder.btnTop.setVisibility(View.VISIBLE);
        if (i == 0) {
            // 第一行显示灰色占位符
            viewHolder.btnTop.setEnabled(false);
            viewHolder.btnTop.setAlpha(0.3f);
            viewHolder.btnTop.setOnClickListener(null);
        } else {
            // 其他行显示可点击的按钮
            viewHolder.btnTop.setEnabled(true);
            viewHolder.btnTop.setAlpha(1.0f);
            viewHolder.btnTop.setOnClickListener(v -> {
                if (topClickListener != null) {
                    topClickListener.onTopClick(i);
                }
            });
        }
        
        if (dld.getKey().equals(AuthInterceptor.getInstance().getQq())) {
            viewHolder.num.setTextColor(Color.RED);
            viewHolder.key.setTextColor(Color.RED);
        } else {
            viewHolder.num.setTextColor(Color.BLACK); // 使用适配器中定义的默认颜色
            viewHolder.key.setTextColor(Color.BLACK); // 使用适配器中定义的默认颜色
        }
        viewHolder.parentView.setOnLongClickListener(v -> {
            KeyValueEntity dld1 = dldInfoList.get(i);
            // 弹出确认对话框
            new AlertDialog.Builder(context)
                    .setTitle("确认删除")
                    .setMessage("确定要删除 \"" + dld1.getKey() + "\" 吗？")
                    .setPositiveButton("删除", (dialog, which) -> {
                        // 从列表中移除
                        dldInfoList.remove(i);

                        // 更新 SharedPreferences
                        SharedPreferences.Editor editor = prefs.edit();
                        editor.putString("list", new Gson().toJson(dldInfoList));
                        editor.apply();

                        // 刷新适配器
                        notifyDataSetChanged();

                        // 提示用户
                        ToastUtils.show(context, "已删除: " + dld1.getKey());
                    })
                    .setNegativeButton("取消", null)
                    .show();
            return true;
        });
        viewHolder.parentView.setOnClickListener(v -> {
            KeyValueEntity dld1 = dldInfoList.get(i);
            Intent intent = new Intent(context, MainActivity.class);
            intent.putExtra("newCookie", dld1.getValue()); // 传递一个字符串参数
            context.startActivity(intent);
        });
        return view;
    }

    private class ViewHolder {
        public TextView num;
        public TextView key;
        public TextView value;
        public ImageButton btnTop;
        private View parentView;
    }
}
