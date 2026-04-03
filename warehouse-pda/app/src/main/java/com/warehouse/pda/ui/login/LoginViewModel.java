package com.warehouse.pda.ui.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.warehouse.pda.domain.model.LoginResult;
import com.warehouse.pda.domain.repository.LoginRepository;
import com.warehouse.pda.util.ValidationUtil;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@HiltViewModel
public class LoginViewModel extends ViewModel {

    private final LoginRepository loginRepository;

    private final MutableLiveData<LoginUiState> uiState = new MutableLiveData<>(new LoginUiState());
    public LiveData<LoginUiState> getUiState() { return uiState; }

    private final MutableLiveData<Boolean> navigateToMain = new MutableLiveData<>();
    public LiveData<Boolean> getNavigateToMain() { return navigateToMain; }

    @Inject
    public LoginViewModel(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public void login(String username, String password) {
        if (!validateInput(username, password)) {
            return;
        }

        updateUiState(uiState.getValue().loading());

        loginRepository.login(username, password, new LoginRepository.LoginCallback() {
            @Override
            public void onLoginSuccess(LoginResult result) {
                updateUiState(uiState.getValue().success(result.getMessage()));
                navigateToMain.setValue(true);
            }

            @Override
            public void onLoginFailed(String message) {
                updateUiState(uiState.getValue().error(message));
            }
        });
    }

    private boolean validateInput(String username, String password) {
        if (!ValidationUtil.isValidUsername(username)) {
            updateUiState(uiState.getValue().error("用户名至少3个字符"));
            return false;
        }
        if (!ValidationUtil.isValidPassword(password)) {
            updateUiState(uiState.getValue().error("密码至少6个字符"));
            return false;
        }
        updateUiState(uiState.getValue().idle());
        return true;
    }

    private void updateUiState(LoginUiState state) {
        uiState.setValue(state);
    }

    public void onNavigatedToMain() {
        navigateToMain.setValue(false);
    }

    public static class LoginUiState {
        private final UiStatus status;
        private final String message;
        private final boolean isLoading;

        public LoginUiState() {
            this.status = UiStatus.IDLE;
            this.message = "";
            this.isLoading = false;
        }

        private LoginUiState(UiStatus status, String message, boolean isLoading) {
            this.status = status;
            this.message = message;
            this.isLoading = isLoading;
        }

        public UiStatus getStatus() { return status; }
        public String getMessage() { return message; }
        public boolean isLoading() { return isLoading; }

        public LoginUiState idle() {
            return new LoginUiState(UiStatus.IDLE, "", false);
        }

        public LoginUiState loading() {
            return new LoginUiState(UiStatus.LOADING, "", true);
        }

        public LoginUiState success(String message) {
            return new LoginUiState(UiStatus.SUCCESS, message, false);
        }

        public LoginUiState error(String message) {
            return new LoginUiState(UiStatus.ERROR, message, false);
        }
    }

    public enum UiStatus {
        IDLE, LOADING, SUCCESS, ERROR
    }
}
