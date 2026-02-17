package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.youtubeplayer.R;
import com.example.youtubeplayer.adapters.MusicAdapter;
import com.example.youtubeplayer.entities.LikedSong;
import com.example.youtubeplayer.models.MusicItem;
import com.example.youtubeplayer.utils.PlayerManager;
import com.example.youtubeplayer.viewmodels.LikedSongsViewModel;
import com.example.youtubeplayer.viewmodels.RecentSongsViewModel;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import java.util.ArrayList;
import java.util.List;

public class LikedSongsFragment extends Fragment {

    private RecyclerView recyclerView;
    private MusicAdapter adapter;
    private LikedSongsViewModel viewModel;
    private YouTubePlayer youTubePlayer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_liked_songs, container, false);

        recyclerView = view.findViewById(R.id.recycler_liked);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new MusicAdapter(new MusicAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(MusicItem item) {
                PlayerManager.getInstance().playTrack(item, true); // `true` = add to queue
                // ✅ Add to Recently Played
                RecentSongsViewModel recentVM = new ViewModelProvider(requireActivity())
                        .get(RecentSongsViewModel.class);
                recentVM.addToRecent(item);
            }

            @Override
            public void onOptionsClick(View anchor, MusicItem item) {
                PopupMenu popup = new PopupMenu(getContext(), anchor);
                popup.getMenuInflater().inflate(R.menu.menu_song_options, popup.getMenu());

                popup.setOnMenuItemClickListener(menuItem -> {
                    if (menuItem.getItemId() == R.id.menu_like) {
                        LikedSong song = new LikedSong(item.getVideoId(), item.getTitle(), item.getChannelTitle(), item.getThumbnailUrl());
                        viewModel.unlikeSong(song);
                        Toast.makeText(getContext(), "Removed from liked", Toast.LENGTH_SHORT).show();
                        return true;
                    }
                    return false;
                });

                popup.show();
            }
        });

        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(LikedSongsViewModel.class);

        viewModel.getLikedSongs().observe(getViewLifecycleOwner(), likedList -> {
            List<MusicItem> display = new ArrayList<>();
            for (LikedSong s : likedList) {
                display.add(new MusicItem(s.videoId, s.title, s.channel, s.thumbnail));
            }
            adapter.setItems(display);
        });

        YouTubePlayerView youTubePlayerView = requireActivity().findViewById(R.id.youtube_player_view);
        youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer player) {
                youTubePlayer = player;
            }
        });


        return view;
    }
}

