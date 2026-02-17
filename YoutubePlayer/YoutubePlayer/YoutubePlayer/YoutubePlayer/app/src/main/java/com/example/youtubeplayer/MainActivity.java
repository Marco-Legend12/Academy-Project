package com.example.youtubeplayer;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.SearchView;


import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.youtubeplayer.adapters.VideoAdapter;
import com.example.youtubeplayer.fragments.HomeFragment;
import com.example.youtubeplayer.fragments.LibraryFragment;
import com.example.youtubeplayer.fragments.MiniPlayerFragment;
import com.example.youtubeplayer.fragments.ProfileFragment;
import com.example.youtubeplayer.fragments.SearchFragment;
import com.example.youtubeplayer.models.VideoItem;
import com.example.youtubeplayer.utils.PlayerManager;
import com.example.youtubeplayer.utils.UserManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.YouTubePlayerTracker;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {

    private YouTubePlayerView youTubePlayerView;
    private YouTubePlayer youTubePlayer;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check login
        if (!new UserManager(this).isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // 🛠 Correct order
        setContentView(R.layout.activity_main);

        // Initialize and add the MiniPlayer
        MiniPlayerFragment miniPlayer = new MiniPlayerFragment();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.mini_player_container, miniPlayer)
                .commit();

        // Hide mini-player initially until a song plays
        View miniPlayerContainer = findViewById(R.id.mini_player_container);
        miniPlayerContainer.setVisibility(View.GONE);

        // Show mini-player when a song starts playing
        PlayerManager.getInstance().setOnTrackChangeListener(track -> {
            if (track != null) {
                miniPlayerContainer.setVisibility(View.VISIBLE);
            }
        });

        toolbar = findViewById(R.id.main_toolbar);
        setSupportActionBar(toolbar);

        // Setup YouTube player
        YouTubePlayerView youTubePlayerView = findViewById(R.id.youtube_player_view);
        getLifecycle().addObserver(youTubePlayerView);

        youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer youTubePlayer) {
                PlayerManager.getInstance().setYouTubePlayer(youTubePlayer);
            }
        });

        // Setup bottom navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment;
            if (item.getItemId() == R.id.nav_library) {
                selectedFragment = new LibraryFragment();
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            } else if (item.getItemId() == R.id.nav_home){
                selectedFragment = new HomeFragment();
            } else {
                selectedFragment = new SearchFragment();
            }

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selectedFragment)
                    .commit();

            return true;
        });

        // Load default fragment
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }

}
