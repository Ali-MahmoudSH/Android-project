package com.example.deliciousrecipes.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.activities.LoginActivity;
import com.example.deliciousrecipes.firebase.AuthManager;

public class AboutFragment extends Fragment {

    TextView accountEmailText;
    EditText displayNameEditText;
    Button updateNameBtn, logoutBtn;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_about, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        accountEmailText = view.findViewById(R.id.accountEmailText);
        displayNameEditText = view.findViewById(R.id.displayNameEditText);
        updateNameBtn = view.findViewById(R.id.updateNameBtn);
        logoutBtn = view.findViewById(R.id.logoutBtn);

        accountEmailText.setText(getString(R.string.logged_in_as, AuthManager.getCurrentUserEmail()));
        displayNameEditText.setText(AuthManager.getCurrentUserName());

        updateNameBtn.setOnClickListener(v -> {
            String name = displayNameEditText.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                displayNameEditText.setError("Enter a name");
                return;
            }

            updateNameBtn.setEnabled(false);

            AuthManager.updateDisplayName(name, new AuthManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    updateNameBtn.setEnabled(true);
                    Toast.makeText(requireContext(), R.string.name_updated, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onError(String message) {
                    updateNameBtn.setEnabled(true);
                    Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show();
                }
            });
        });

        logoutBtn.setOnClickListener(v -> {
            AuthManager.logout();


            Intent intent = new Intent(requireContext(), LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}