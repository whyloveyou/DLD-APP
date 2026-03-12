package com.rarely.dld.other.enhance;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.rarely.dld.R;
import com.rarely.dld.base.BaseActivity;
import com.rarely.dld.other.enhance.adapter.ViewPagerAdapter;

public class EnhanceActivity  extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enhance);
        setupActionBar();
        ViewPager2 viewPager2 = findViewById(R.id.view_pager_enhance);
        TabLayout tabLayout = findViewById(R.id.tab_layout_enhance);

        viewPager2.setAdapter(new ViewPagerAdapter(this));

        new TabLayoutMediator(tabLayout, viewPager2, (tab, position) -> {
            // Set the tab titles
            switch (position) {
                case 0:
                    tab.setText("神装");
                    break;
                case 1:
                    tab.setText("专精");
                    break;
                case 2:
                    tab.setText("神魔");
                    break;
                default:
                    tab.setText("Tab " + (position + 1));
                    break;
            }
        }).attach();
    }

}