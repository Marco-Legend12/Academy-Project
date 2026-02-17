package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.youtubeplayer.R;
import com.example.youtubeplayer.utils.PlayerManager;

import org.jetbrains.annotations.Nullable;

public class MiniPlayerFragment extends Fragment {

    private ImageView thumb, btnPrev, btnPlayPause, btnNext;
    private TextView title;

    private boolean isPlaying = false;

    public MiniPlayerFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mini_player, container, false);

        PlayerManager.getInstance().setMiniPlayer(this);

        thumb = view.findViewById(R.id.img_mini_thumb);
        title = view.findViewById(R.id.text_mini_title);
        btnPrev = view.findViewById(R.id.btn_prev);
        btnPlayPause = view.findViewById(R.id.btn_play_pause);
        btnNext = view.findViewById(R.id.btn_next);

        // TEMP: click listeners (replace with real logic later)
        btnPlayPause.setOnClickListener(v -> PlayerManager.getInstance().togglePlayPause());
        btnNext.setOnClickListener(v -> PlayerManager.getInstance().playNext());
        btnPrev.setOnClickListener(v -> PlayerManager.getInstance().playPrevious());

        // Tap to expand full player
        view.setOnClickListener(v -> {
            FullPlayerFragment fullPlayer = new FullPlayerFragment();
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fullPlayer)
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }

    private void togglePlayback() {
        isPlaying = !isPlaying;
        btnPlayPause.setImageResource(isPlaying ? R.drawable.ic_pause : R.drawable.ic_play);
        Toast.makeText(getContext(), isPlaying ? "Paused" : "Playing", Toast.LENGTH_SHORT).show();
    }

    public void updateUI(String songTitle, String thumbnailUrl, boolean playing) {
        title.setText(songTitle);
        Glide.with(this).load(thumbnailUrl).into(thumb);
        isPlaying = playing;
        btnPlayPause.setImageResource(playing ? R.drawable.ic_pause : R.drawable.ic_play);
    }
}
