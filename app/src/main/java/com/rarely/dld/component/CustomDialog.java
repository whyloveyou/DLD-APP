package com.rarely.dld.component;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.rarely.dld.R;

public class CustomDialog {

    private Context context;
    private Dialog dialog;
    private TextView messageTextView;
    private Button cancelButton, confirmButton;

    public CustomDialog(Context context,Integer type) {
        this.context = context;
        dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_layout);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        messageTextView = dialog.findViewById(R.id.dialog_message);
        cancelButton = dialog.findViewById(R.id.button_cancel);
        confirmButton = dialog.findViewById(R.id.button_confirm);

        cancelButton.setOnClickListener(v -> dismiss());
    }
    public void setMaxHeightToScreen80Percent(TextView messageTextView, Context context) {
        // 获取屏幕的高度
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int screenHeight = displayMetrics.heightPixels;

        // 计算屏幕高度的80%
        int maxHeight = (int) (screenHeight * 0.8);

        // 设置最大高度
        messageTextView.setMaxHeight(maxHeight);
    }

    public void setMessage(String message) {
        setMaxHeightToScreen80Percent(messageTextView, context);
        messageTextView.setText(Html.fromHtml(message,Html.FROM_HTML_MODE_COMPACT));
        messageTextView.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    public void setConfirmClickListener(final View.OnClickListener listener) {
        confirmButton.setOnClickListener(v -> {
            dismiss();
            listener.onClick(v);
        });
    }

    public void show() {
        dialog.show();
    }

    public void dismiss() {
        dialog.dismiss();
    }
}