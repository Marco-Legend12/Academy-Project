package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.widget.SearchView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.youtubeplayer.fragments.FullPlayerFragment;
import com.example.youtubeplayer.fragments.MiniPlayerFragment;

import com.example.youtubeplayer.R;
import com.example.youtubeplayer.adapters.MusicAdapter;
import com.example.youtubeplayer.entities.LikedSong;
import com.example.youtubeplayer.models.MusicItem;
import com.example.youtubeplayer.repositories.LikedSongsRepository;
import com.example.youtubeplayer.utils.PlayerManager;
import com.example.youtubeplayer.viewmodels.RecentSongsViewModel;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class SearchFragment extends Fragment {

    private MusicAdapter adapter;
    private YouTubePlayer youTubePlayer;
    private YouTubePlayerView youTubePlayerView;
    private static final String API_KEY = "AIzaSyCsniXFDfMKZEmznTt59AlZaRUx0WDC2-I";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        View v = inflater.inflate(R.layout.fragment_full_player, container,false);

        SearchView searchView = view.findViewById(R.id.search_view);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_search);

        adapter = new MusicAdapter(new MusicAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(MusicItem item) {
                PlayerManager.getInstance().playTrack(item, true); // `true` = add to queue
                // ✅ Add to Recently Played
                RecentSongsViewModel recentVM = new ViewModelProvider(requireActivity())
                        .get(RecentSongsViewModel.class);
                recentVM.addToRecent(item);

                PlayerManager.getInstance().playTrack(item, true);


// Show FullPlayerFragment
//                FullPlayerFragment fullPlayerFragment = new FullPlayerFragment();
//                requireActivity()
//                        .getSupportFragmentManager()
//                        .beginTransaction()
//                        .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out) // optional
//                        .replace(R.id.fragment_container, fullPlayerFragment) // Make sure this ID matches your container
//                        .addToBackStack(null)
//                        .commit();


                FullPlayerFragment fullPlayerFragment = new FullPlayerFragment();
                requireActivity()
                        .getSupportFragmentManager()
                        .beginTransaction()
                        .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out) // optional
                        .replace(R.id.fragment_container, fullPlayerFragment) // Make sure this ID matches your container
                        .addToBackStack(null)
                        .commit();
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
                        showPlaylistDialog(item);
                        return true;
                    }
                    else {
                        return false;
                    }

                });
                popup.show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String query) {
                searchYouTube(query);
                return true;
            }

            @Override public boolean onQueryTextChange(String newText) {
                return false;
            }
        });

        youTubePlayerView = requireActivity().findViewById(R.id.youtube_player_view);
        youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer player) {
                youTubePlayer = player;
            }
        });

        return view;
    }

    private void searchYouTube(String query) {
        new Thread(() -> {
            try {
                String url = "https://www.googleapis.com/youtube/v3/search?part=snippet&type=video&q=" +
                        URLEncoder.encode(query, "UTF-8") +
                        "&key=" + API_KEY +
                        "&maxResults=15&videoCategoryId=10";

                OkHttpClient client = new OkHttpClient();
                Request request = new Request.Builder().url(url).build();
                Response response = client.newCall(request).execute();
                String json = response.body().string();

                JSONObject root = new JSONObject(json);
                JSONArray items = root.getJSONArray("items");
                List<MusicItem> results = new ArrayList<>();

                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.getJSONObject(i);
                    String videoId = item.getJSONObject("id").getString("videoId");
                    JSONObject snippet = item.getJSONObject("snippet");
                    String title = snippet.getString("title");
                    String channel = snippet.getString("channelTitle");
                    String thumbnail = snippet.getJSONObject("thumbnails")
                            .getJSONObject("high")
                            .getString("url");

                    results.add(new MusicItem(videoId, title, channel, thumbnail));
                }

                requireActivity().runOnUiThread(() -> adapter.setItems(results));

            } catch (Exception e) {
                e.printStackTrace();
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "Search failed", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void showPlaylistDialog(MusicItem song) {
        // Temporary example: Just show a basic dialog (replace with real logic)
        new AlertDialog.Builder(requireContext())
                .setTitle("Add to Playlist")
                .setMessage("Pretend to add \"" + song.getTitle() + "\" to a playlist.")
                .setPositiveButton("OK", (dialog, which) -> {
                    // TODO: Add to selected playlist and persist
                    Toast.makeText(getContext(), "Added to playlist!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }


}
