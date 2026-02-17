package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.youtubeplayer.R;
import com.example.youtubeplayer.adapters.SongAdapter;
import com.example.youtubeplayer.models.MusicItem;
import com.example.youtubeplayer.utils.PlayerManager;
import com.example.youtubeplayer.viewmodels.RecentSongsViewModel;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private SongAdapter adapter;
    private List<MusicItem> musicItems;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.songRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 1) Prepare dummy MusicItem data
        musicItems = new ArrayList<>();
        musicItems.add(new MusicItem(
                "Shape of You",
                "Ed Sheeran",
                "Shape of you",
                "https://img.youtube.com/vi/JGwWNGJdvx8/hqdefault.jpg"
        ));
        musicItems.add(new MusicItem(
                "Blinding Lights",
                "The Weeknd",
                "Blinding Lights",
                "https://img.youtube.com/vi/fHI8X4OXluQ/hqdefault.jpg"
        ));
        musicItems.add(new MusicItem(
                "Stay",
                "The Kid LAROI & Justin Bieber",
                "Stay",
                "https://img.youtube.com/vi/kTJczUoc26U/hqdefault.jpg"
        ));
        musicItems.add(new MusicItem(
                "Sunflower",
                "Post Malone",
                "Sunflower",
                "https://img.youtube.com/vi/ApXoWvfEYVU/hqdefault.jpg"
        ));
        musicItems.add(new MusicItem(
                "Believer",
                "Imagine Dragons",
                "Believer",
                "https://img.youtube.com/vi/7wtfhZwyrcc/hqdefault.jpg"
        ));

        // 2) Obtain RecentSongsViewModel to record recently played
        RecentSongsViewModel recentVM = new ViewModelProvider(requireActivity())
                .get(RecentSongsViewModel.class);

        // 3) Hook up the adapter
        adapter = new SongAdapter(
                requireContext(),
                musicItems,
                item -> {
                    // Play via your PlayerManager
                    PlayerManager.getInstance().playTrack(item, true);
                    // Add to Recently Played
                    recentVM.addToRecent(item);
                }
        );

        recyclerView.setAdapter(adapter);
        return view;
    }
}
