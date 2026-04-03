package com.warehouse.pda.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import com.warehouse.pda.R;
import com.warehouse.pda.databinding.ActivityLoginBinding;
import com.warehouse.pda.ui.main.MainActivity;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private LoginViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            v.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(),
                    insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            return insets;
        });

        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        setupViews();
        observeViewModel();
    }

    private void setupViews() {
        binding.btnLogin.setOnClickListener(v -> {
            String username = binding.etUsername.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();
            viewModel.login(username, password);
        });

        binding.etPassword.setOnEditorActionListener((v, actionId, event) -> {
            binding.btnLogin.performClick();
            return true;
        });
    }

    private void observeViewModel() {
        viewModel.getUiState().observe(this, state -> {
            binding.btnLogin.setEnabled(!state.isLoading());
            binding.progressBar.setVisibility(state.isLoading() ? View.VISIBLE : View.GONE);

            if (state.getStatus() == LoginViewModel.UiStatus.ERROR) {
                binding.tilUsername.setError(state.getMessage());
            } else {
                binding.tilUsername.setError(null);
            }

            if (state.getStatus() == LoginViewModel.UiStatus.SUCCESS) {
                Toast.makeText(this, state.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.getNavigateToMain().observe(this, navigate -> {
            if (navigate) {
                navigateToMain();
                viewModel.onNavigatedToMain();
            }
        });
    }

    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
