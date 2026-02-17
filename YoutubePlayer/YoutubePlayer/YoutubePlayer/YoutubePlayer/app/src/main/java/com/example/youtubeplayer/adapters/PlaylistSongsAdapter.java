package com.example.youtubeplayer.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.youtubeplayer.R;
import com.example.youtubeplayer.entities.PlaylistSong;

import java.util.ArrayList;
import java.util.List;

public class PlaylistSongsAdapter extends RecyclerView.Adapter<PlaylistSongsAdapter.ViewHolder> {

    public interface OnSongClickListener {
        void onSongClick(PlaylistSong song);
        void onOptionsClick(View anchor, PlaylistSong song);
    }

    private final List<PlaylistSong> songs = new ArrayList<>();
    private final OnSongClickListener listener;

    public PlaylistSongsAdapter(OnSongClickListener listener) {
        this.listener = listener;
    }

    public void setSongs(List<PlaylistSong> newList) {
        songs.clear();
        songs.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlaylistSongsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_playlist_song, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistSongsAdapter.ViewHolder holder, int position) {
        PlaylistSong song = songs.get(position);
        holder.title.setText(song.getTitle());
        holder.channel.setText(song.getChannelTitle());

        Glide.with(holder.itemView.getContext())
                .load(song.getThumbnailUrl())
                .into(holder.thumb);

        holder.itemView.setOnClickListener(v -> listener.onSongClick(song));
        holder.options.setOnClickListener(v -> listener.onOptionsClick(v, song));
    }

    @Override
    public int getItemCount() {
        return songs.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView thumb, options;
        TextView title, channel;

        ViewHolder(View itemView) {
            super(itemView);
            thumb = itemView.findViewById(R.id.img_thumb);
            options = itemView.findViewById(R.id.img_options);
            title = itemView.findViewById(R.id.text_title);
            channel = itemView.findViewById(R.id.text_channel);
        }
    }
}
