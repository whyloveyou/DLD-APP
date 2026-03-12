package com.rarely.dld.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.rarely.dld.R;

import java.util.ArrayList;
import java.util.List;

public class ButtonAdapter extends  RecyclerView.Adapter<ButtonAdapter.ButtonViewHolder>{
    private static List<ButtonData> buttons; // 数据列表
    private Context context;

    public ButtonAdapter(Context context) {
        this.context = context;
        this.buttons = new ArrayList<>();
        // 初始化数据列表
        initButtons();
    }

    private void initButtons() {
        buttons.add(new ButtonData("按钮1"));
        buttons.add(new ButtonData("按钮2"));
        buttons.add(new ButtonData("按钮3"));
        buttons.add(new ButtonData("按钮4"));
    }

    @Override
    public ButtonViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.button_item_layout, parent, false);
        return new ButtonViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ButtonViewHolder holder, int position) {
        ButtonData buttonData = buttons.get(position);
        holder.bind(buttonData);
    }

    @Override
    public int getItemCount() {
        return buttons.size();
    }
    static class ButtonViewHolder extends RecyclerView.ViewHolder {
        TextView button;

        ButtonViewHolder(View itemView) {
            super(itemView);
            button = itemView.findViewById(R.id.button);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Handle click event
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        ButtonData buttonData = buttons.get(position);
                        // Do something with buttonData
                    }
                }
            });
        }

        void bind(ButtonData buttonData) {
            button.setText(buttonData.getText());
        }
    }

    // Data model class
    static class ButtonData {
        private String text;

        public ButtonData(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }
    }
}