package com.example.youtubeplayer.utils;

import com.example.youtubeplayer.fragments.FullPlayerFragment;
import com.example.youtubeplayer.fragments.MiniPlayerFragment;
import com.example.youtubeplayer.models.MusicItem;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {

    private static PlayerManager instance;

    private YouTubePlayer youTubePlayer;
    private MusicItem currentTrack;
    private List<MusicItem> queue = new ArrayList<>();
    private int currentIndex = -1;

    private MiniPlayerFragment miniPlayer;
    private FullPlayerFragment fullPlayer;

    private boolean isPlaying = false;
    
    public interface OnTrackChangeListener {
        void onTrackChange(MusicItem track);
    }

    private OnTrackChangeListener trackChangeListener;

    private PlayerManager() {}

    public static PlayerManager getInstance() {
        if (instance == null) instance = new PlayerManager();
        return instance;
    }

    public void setYouTubePlayer(YouTubePlayer player) {
        this.youTubePlayer = player;
    }

    public void setMiniPlayer(MiniPlayerFragment fragment) {
        this.miniPlayer = fragment;
    }

    public void setFullPlayer(FullPlayerFragment fragment) {
        this.fullPlayer = fragment;
    }

    public void playTrack(MusicItem item, boolean addToQueue) {
        if (youTubePlayer == null || item == null) return;

        currentTrack = item;

        if (addToQueue) {
            queue.add(item);
            currentIndex = queue.size() - 1;
        }

        isPlaying = true;
        youTubePlayer.loadVideo(item.getVideoId(), 0);

        if (trackChangeListener != null) {
            trackChangeListener.onTrackChange(item);
        }

        updateUI();
    }

    public void playNext() {
        if (currentIndex + 1 < queue.size()) {
            currentIndex++;
            currentTrack = queue.get(currentIndex);
            youTubePlayer.loadVideo(currentTrack.getVideoId(), 0);
            isPlaying = true;
            updateUI();
        }
    }

    public void playPrevious() {
        if (currentIndex > 0) {
            currentIndex--;
            currentTrack = queue.get(currentIndex);
            youTubePlayer.loadVideo(currentTrack.getVideoId(), 0);
            isPlaying = true;
            updateUI();
        }
    }

    public void togglePlayPause() {
        if (youTubePlayer == null) return;

        if (isPlaying) {
            youTubePlayer.pause();
        } else {
            youTubePlayer.play();
        }

        isPlaying = !isPlaying;
        updateUI();
    }

    public void setOnTrackChangeListener(OnTrackChangeListener listener) {
        this.trackChangeListener = listener;
        if (currentTrack != null) {
            listener.onTrackChange(currentTrack);
        }
    }

    public void updateUI() {
        if (miniPlayer != null && currentTrack != null) {
            miniPlayer.updateUI(currentTrack.getTitle(), currentTrack.getThumbnailUrl(), isPlaying);
        }

        if (fullPlayer != null && currentTrack != null) {
            fullPlayer.updateUI(currentTrack.getTitle(), currentTrack.getChannelTitle(),
                    currentTrack.getThumbnailUrl(), isPlaying);
        }
    }

    public MusicItem getCurrentTrack() {
        return currentTrack;
    }

    public boolean isPlaying() {
        return isPlaying;
    }
}
