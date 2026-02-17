package com.example.youtubeplayer.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.youtubeplayer.fragments.LikedSongsFragment;
import com.example.youtubeplayer.fragments.PlaylistsFragment;
import com.example.youtubeplayer.fragments.RecentlyPlayedFragments;

public class LibraryPagerAdapter extends FragmentStateAdapter {

    public LibraryPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) return new LikedSongsFragment();
        else if (position == 1) return new RecentlyPlayedFragments();
        else return new PlaylistsFragment();
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
