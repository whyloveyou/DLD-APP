package com.rarely.dld.other.enhance.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.rarely.dld.other.enhance.fragment.MaxiCostumeFragment;
import com.rarely.dld.other.enhance.fragment.PureEssenceFragment;
import com.rarely.dld.other.enhance.fragment.DevilDemonFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {
    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Create a new fragment instance based on position
        switch (position) {
            case 0:
                return MaxiCostumeFragment.newInstance("神装");
            case 1:
                return PureEssenceFragment.newInstance("专精");
            case 2:
                return DevilDemonFragment.newInstance("神魔");
            default:
                return MaxiCostumeFragment.newInstance("Tab " + (position + 1));
        }
    }

    @Override
    public int getItemCount() {
        return 1; // Number of tabs修改一下
    }
}
