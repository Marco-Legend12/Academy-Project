package com.example.youtubeplayer.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.youtubeplayer.R;
import com.example.youtubeplayer.models.MusicItem;

import java.util.List;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.SongViewHolder> {

    public interface OnSongClickListener {
        void onSongClick(MusicItem item);
    }

    private final Context context;
    private final List<MusicItem> items;
    private final OnSongClickListener listener;

    public SongAdapter(Context context, List<MusicItem> items, OnSongClickListener listener) {
        this.context = context;
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.song_item, parent, false);
        return new SongViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SongViewHolder holder, int position) {
        MusicItem item = items.get(position);
        holder.title.setText(item.getTitle());
        holder.artist.setText(item.getChannelTitle());
        Glide.with(context)
                .load(item.getThumbnailUrl())
                .into(holder.thumbnail);

        holder.itemView.setOnClickListener(v -> listener.onSongClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class SongViewHolder extends RecyclerView.ViewHolder {
        final ImageView thumbnail;
        final TextView title, artist;

        SongViewHolder(@NonNull View itemView) {
            super(itemView);
            thumbnail = itemView.findViewById(R.id.songImage);
            title     = itemView.findViewById(R.id.songTitle);
            artist    = itemView.findViewById(R.id.songArtist);
        }
    }
}
