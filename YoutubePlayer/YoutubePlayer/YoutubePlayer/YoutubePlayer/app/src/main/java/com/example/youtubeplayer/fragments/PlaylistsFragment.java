package com.example.youtubeplayer.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.youtubeplayer.R;
import com.example.youtubeplayer.adapters.PlaylistAdapter;
import com.example.youtubeplayer.entities.Playlist;
import com.example.youtubeplayer.viewmodels.PlaylistViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class PlaylistsFragment extends Fragment {

    private PlaylistViewModel viewModel;
    private PlaylistAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_playlists, container, false);

        RecyclerView recycler = view.findViewById(R.id.recycler_playlists);
        FloatingActionButton fab = view.findViewById(R.id.btn_create_playlist);

        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PlaylistAdapter(new PlaylistAdapter.OnPlaylistClickListener() {
            @Override
            public void onPlaylistClick(Playlist playlist) {
                // Open PlaylistSongsFragment
                Bundle bundle = new Bundle();
                bundle.putInt("playlistId", playlist.id);
                bundle.putString("playlistName", playlist.name);

                Fragment fragment = new PlaylistSongsFragment();
                fragment.setArguments(bundle);

                requireActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, fragment)
                        .addToBackStack(null)
                        .commit();
            }

            @Override
            public void onOptionsClick(View anchor, Playlist playlist) {
                PopupMenu popup = new PopupMenu(getContext(), anchor, Gravity.END);
                popup.getMenu().add("Add Track");
                popup.getMenu().add("Show Tracks");
                popup.getMenu().add("Delete");

                popup.setOnMenuItemClickListener(item -> {
                    switch (item.getTitle().toString()) {
                        case "Add Track":
                            // Navigate to search fragment with playlist ID
                            Bundle args = new Bundle();
                            args.putInt("playlistId", playlist.id);
                            args.putString("playlistName", playlist.name);
                            
                            Fragment searchFragment = new SearchFragment();
                            searchFragment.setArguments(args);
                            
                            requireActivity().getSupportFragmentManager().beginTransaction()
                                    .replace(R.id.fragment_container, searchFragment)
                                    .addToBackStack(null)
                                    .commit();
                            break;

                        case "Show Tracks":
                            // Navigate to playlist songs fragment
                            Bundle bundle = new Bundle();
                            bundle.putInt("playlistId", playlist.id);
                            bundle.putString("playlistName", playlist.name);

                            Fragment songsFragment = new PlaylistSongsFragment();
                            songsFragment.setArguments(bundle);

                            requireActivity().getSupportFragmentManager().beginTransaction()
                                    .replace(R.id.fragment_container, songsFragment)
                                    .addToBackStack(null)
                                    .commit();
                            break;

                        case "Delete":
                            new AlertDialog.Builder(getContext())
                                    .setTitle("Delete Playlist")
                                    .setMessage("Are you sure you want to delete this playlist?")
                                    .setPositiveButton("Yes", (dialog, which) -> {
                                        viewModel.deletePlaylist(playlist);
                                        Toast.makeText(getContext(), "Playlist deleted", Toast.LENGTH_SHORT).show();
                                    })
                                    .setNegativeButton("No", null)
                                    .show();
                            break;
                    }
                    return true;
                });
                popup.show();
            }
        });

        recycler.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(PlaylistViewModel.class);

        viewModel.getAllPlaylists().observe(getViewLifecycleOwner(), playlists -> {
            adapter.setItems(playlists);
            // Show/hide empty state
            view.findViewById(R.id.text_no_playlists).setVisibility(
                    playlists.isEmpty() ? View.VISIBLE : View.GONE);
        });

        fab.setOnClickListener(v -> showCreateDialog());

        return view;
    }

    private void showCreateDialog() {
        EditText input = new EditText(getContext());
        input.setHint("Playlist name");

        new AlertDialog.Builder(getContext())
                .setTitle("New Playlist")
                .setView(input)
                .setPositiveButton("Create", (dialog, which) -> {
                    String name = input.getText().toString().trim();
                    if (!name.isEmpty()) {
                        viewModel.createPlaylist(name, id -> {
                            Toast.makeText(getContext(), "Playlist created", Toast.LENGTH_SHORT).show();
                        });
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

