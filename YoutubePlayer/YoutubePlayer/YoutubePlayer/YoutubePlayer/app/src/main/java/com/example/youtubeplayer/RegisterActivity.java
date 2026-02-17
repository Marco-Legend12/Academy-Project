package com.example.youtubeplayer;

import android.content.Intent;
import android.os.Bundle;
import com.example.youtubeplayer.utils.UserManager;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText nameEdit, emailEdit, passwordEdit;
    private Button registerButton;
    private UserManager userManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        nameEdit = findViewById(R.id.edit_name);
        emailEdit = findViewById(R.id.edit_email);
        passwordEdit = findViewById(R.id.edit_password);
        registerButton = findViewById(R.id.btn_register);

        userManager = new UserManager(this);

        registerButton.setOnClickListener(v -> tryRegister());
    }

    private void tryRegister() {
        String name = nameEdit.getText().toString().trim();
        String email = emailEdit.getText().toString().trim();
        String password = passwordEdit.getText().toString().trim();

        if (name.length() < 2) {
            nameEdit.setError("Name too short");
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEdit.setError("Invalid email");
            return;
        }
        if (password.length() < 6) {
            passwordEdit.setError("Minimum 6 characters");
            return;
        }

        userManager.register(name, email, password);
        Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
