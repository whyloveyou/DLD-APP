package com.rarely.dld.util;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.rarely.dld.R;

public class ToastUtils {
    private static String lastToastText = "";
    private static Toast toast;

    public static void show(Context context, String message)
    {
        if(toast!= null) {
            toast.cancel();
        }
        // 使用LayoutInflater加载自定义布局
        LayoutInflater inflater = LayoutInflater.from(context);
        View toastView = inflater.inflate(R.layout.custom_toast, null);

        // 设置文本
        TextView textView = toastView.findViewById(R.id.text);
        textView.setText(message);

        // 创建Toast对象
        toast = new Toast(context);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastView);

        // 设置Toast显示的位置，这里设置在屏幕上方居中位置
        toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 300);

        // 显示Toast
        toast.show();
    }
}
