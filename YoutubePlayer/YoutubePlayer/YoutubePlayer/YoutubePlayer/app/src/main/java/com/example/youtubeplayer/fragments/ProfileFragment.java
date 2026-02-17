package com.example.youtubeplayer.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.youtubeplayer.LoginActivity;
import com.example.youtubeplayer.R;
import com.example.youtubeplayer.utils.UserManager;

public class ProfileFragment extends Fragment {

    private EditText nameEdit, emailEdit, passwordEdit;
    private Button saveButton, logoutButton;
    private UserManager userManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        userManager = new UserManager(requireContext());

        nameEdit = view.findViewById(R.id.edit_name);
        emailEdit = view.findViewById(R.id.edit_email);
        passwordEdit = view.findViewById(R.id.edit_password);
        saveButton = view.findViewById(R.id.btn_save);
        logoutButton = view.findViewById(R.id.btn_logout);

        // Pre-fill fields
        nameEdit.setText(userManager.getName());
        emailEdit.setText(userManager.getEmail());

        saveButton.setOnClickListener(v -> {
            String name = nameEdit.getText().toString().trim();
            String email = emailEdit.getText().toString().trim();
            String password = passwordEdit.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.length() < 6) {
                Toast.makeText(getContext(), "All fields are required (password min 6 chars)", Toast.LENGTH_SHORT).show();
                return;
            }

            userManager.update(name, email, password);
            Toast.makeText(getContext(), "Profile updated", Toast.LENGTH_SHORT).show();
        });

        logoutButton.setOnClickListener(v -> {
            userManager.logout();
            startActivity(new Intent(requireActivity(), LoginActivity.class));
            requireActivity().finish();
        });

        return view;
    }
}
