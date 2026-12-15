package com.example.hashir;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class DashboardAdapter extends BaseAdapter {

    private Context context;
    private String[] moduleTitles;
    private int[] moduleIcons;

    public DashboardAdapter(Context context, String[] titles, int[] icons) {
        this.context = context;
        this.moduleTitles = titles;
        this.moduleIcons = icons;
    }

    @Override
    public int getCount() {
        return moduleTitles.length;
    }

    @Override
    public Object getItem(int position) {
        return moduleTitles[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_card, parent, false);
        }

        ImageView ivIcon = convertView.findViewById(R.id.ivCardIcon);
        TextView tvTitle = convertView.findViewById(R.id.tvCardTitle);

        ivIcon.setImageResource(moduleIcons[position]);
        tvTitle.setText(moduleTitles[position]);

        return convertView;
    }
}
