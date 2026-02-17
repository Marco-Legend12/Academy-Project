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
import com.example.youtubeplayer.models.MusicItem;

import java.util.ArrayList;
import java.util.List;

public class MusicAdapter extends RecyclerView.Adapter<MusicAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(MusicItem item);
        void onOptionsClick(View anchorView, MusicItem item);
    }

    private final List<MusicItem> items = new ArrayList<>();
    private final OnItemClickListener listener;

    public MusicAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<MusicItem> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_music, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MusicItem item = items.get(position);
        holder.title.setText(item.getTitle());
        holder.channel.setText(item.getChannelTitle());

        Glide.with(holder.itemView.getContext())
                .load(item.getThumbnailUrl())
                .into(holder.thumbnail);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
        holder.options.setOnClickListener(v -> listener.onOptionsClick(v, item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView thumbnail, options;
        TextView title, channel;

        ViewHolder(View view) {
            super(view);
            thumbnail = view.findViewById(R.id.img_thumb);
            options = view.findViewById(R.id.img_options);
            title = view.findViewById(R.id.text_title);
            channel = view.findViewById(R.id.text_channel);
        }
    }
}
