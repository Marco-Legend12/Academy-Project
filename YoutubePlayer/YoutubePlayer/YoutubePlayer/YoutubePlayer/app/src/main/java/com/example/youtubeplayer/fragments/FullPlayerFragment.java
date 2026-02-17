package com.example.youtubeplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.youtubeplayer.R;
import com.example.youtubeplayer.utils.PlayerManager;

import org.jetbrains.annotations.Nullable;

public class FullPlayerFragment extends Fragment {

    private ImageView imgThumb, btnPlayPause, btnNext, btnPrev, btnMenu;
    private TextView textTitle, textChannel;
    private SeekBar seekBar;

    private boolean isPlaying = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_full_player, container, false);

        imgThumb = view.findViewById(R.id.full_thumb);
        textTitle = view.findViewById(R.id.full_title);
        textChannel = view.findViewById(R.id.full_channel);
        btnPlayPause = view.findViewById(R.id.full_play_pause);
        btnNext = view.findViewById(R.id.full_next);
        btnPrev = view.findViewById(R.id.full_prev);
        btnMenu = view.findViewById(R.id.full_menu);
        seekBar = view.findViewById(R.id.full_seekbar);

        PlayerManager.getInstance().setFullPlayer(this);

        // Dummy data for now
        textTitle.setText("Song Title");
        textChannel.setText("Channel Name");
        Glide.with(this).load("https://placehold.co/300x300").into(imgThumb);

        // Playback controls
        btnPlayPause.setOnClickListener(v -> PlayerManager.getInstance().togglePlayPause());
        btnNext.setOnClickListener(v -> PlayerManager.getInstance().playNext());
        btnPrev.setOnClickListener(v -> PlayerManager.getInstance().playPrevious());

        // Options menu
        btnMenu.setOnClickListener(v -> {
            PopupMenu menu = new PopupMenu(getContext(), btnMenu);
            menu.getMenu().add("Like");
            menu.getMenu().add("Add to Playlist");
            menu.setOnMenuItemClickListener(item -> {
                Toast.makeText(getContext(), item.getTitle() + " clicked", Toast.LENGTH_SHORT).show();
                return true;
            });
            menu.show();
        });

        return view;
    }
    public void updateUI(String title, String channel, String thumbnailUrl, boolean playing) {
        textTitle.setText(title);
        textChannel.setText(channel);
        Glide.with(this).load(thumbnailUrl).into(imgThumb);

        isPlaying = playing;
        btnPlayPause.setImageResource(playing ? R.drawable.ic_pause : R.drawable.ic_play);
    }

}
