package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.youtubeplayer.R;
import com.example.youtubeplayer.adapters.MusicAdapter;
import com.example.youtubeplayer.entities.LikedSong;
import com.example.youtubeplayer.entities.RecentSong;
import com.example.youtubeplayer.models.MusicItem;
import com.example.youtubeplayer.repositories.LikedSongsRepository;
import com.example.youtubeplayer.utils.PlayerManager;
import com.example.youtubeplayer.viewmodels.RecentSongsViewModel;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class RecentlyPlayedFragments extends Fragment {

    private RecyclerView recyclerView;
    private MusicAdapter adapter;
    private YouTubePlayer youTubePlayer;
    private RecentSongsViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recently_played, container, false);

        recyclerView = view.findViewById(R.id.recycler_recent);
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
            public void onOptionsClick(View anchorView, MusicItem item) {
                PopupMenu popup = new PopupMenu(getContext(), anchorView);
                popup.getMenuInflater().inflate(R.menu.menu_song_options, popup.getMenu());
                popup.setOnMenuItemClickListener(menuItem -> {
                    int id = menuItem.getItemId();

                    if (id == R.id.menu_like) {
                        LikedSong likedSong = new LikedSong(item.getVideoId(), item.getTitle(), item.getChannelTitle(), item.getThumbnailUrl());
                        new LikedSongsRepository(requireContext()).likeSong(likedSong);
                        Toast.makeText(getContext(), "Liked!", Toast.LENGTH_SHORT).show();
                        return true;
                    } else if (id == R.id.menu_add_queue) {
                        Toast.makeText(getContext(), "Added to queue!", Toast.LENGTH_SHORT).show();
                        return true;
                    } else if (id == R.id.menu_add_playlist) {
                        Toast.makeText(getContext(), "Add to playlist coming soon!", Toast.LENGTH_SHORT).show();
                        return true;
                    } else {
                        return false;
                    }

                });
                popup.show();
            }
        });

        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(RecentSongsViewModel.class);

        viewModel.getRecentSongs().observe(getViewLifecycleOwner(), recentList -> {
            List<MusicItem> display = new ArrayList<>();
            for (RecentSong s : recentList) {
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
