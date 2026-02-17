package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.fragment.app.Fragment;


import com.example.youtubeplayer.R;
import com.example.youtubeplayer.adapters.PlaylistSongsAdapter;
import com.example.youtubeplayer.entities.PlaylistSong;
import com.example.youtubeplayer.viewmodels.PlaylistViewModel;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import org.jetbrains.annotations.Nullable;

public class PlaylistSongsFragment extends Fragment {

    private PlaylistSongsAdapter adapter;
    private PlaylistViewModel viewModel;
    private YouTubePlayer youTubePlayer;
    private int playlistId;
    private String playlistName;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_playlist_songs, container, false);

        playlistId = getArguments().getInt("playlistId");
        playlistName = getArguments().getString("playlistName");

        TextView title = view.findViewById(R.id.text_playlist_title);
        title.setText("Playlist: " + playlistName);

        RecyclerView recycler = view.findViewById(R.id.recycler_playlist_songs);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlaylistSongsAdapter(new PlaylistSongsAdapter.OnSongClickListener() {
            @Override
            public void onSongClick(PlaylistSong song) {
                // Create MusicItem from PlaylistSong
                com.example.youtubeplayer.models.MusicItem musicItem = new com.example.youtubeplayer.models.MusicItem(
                    song.getVideoId(),
                    song.getTitle(),
                    song.getChannelTitle(),
                    song.getThumbnailUrl()
                );
                
                // Play using PlayerManager
                com.example.youtubeplayer.utils.PlayerManager.getInstance().playTrack(musicItem, true);
            }

            @Override
            public void onOptionsClick(View anchor, PlaylistSong song) {
                PopupMenu menu = new PopupMenu(getContext(), anchor);
                menu.getMenu().add("Remove from playlist");
                menu.setOnMenuItemClickListener(item -> {
                    viewModel.removeSongFromPlaylist(playlistId, song.videoId);
                    Toast.makeText(getContext(), "Removed", Toast.LENGTH_SHORT).show();
                    return true;
                });
                menu.show();
            }
        });

        recycler.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(PlaylistViewModel.class);
        viewModel.getSongsInPlaylist(playlistId).observe(getViewLifecycleOwner(), songs -> {
            adapter.setSongs(songs);
            // Show/hide empty state
            view.findViewById(R.id.text_no_songs).setVisibility(
                    songs.isEmpty() ? View.VISIBLE : View.GONE);
        });

        return view;
    }
}
