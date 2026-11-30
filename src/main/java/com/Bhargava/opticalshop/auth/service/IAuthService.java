
package com.bhargava.opticalshop.auth.service;

import com.bhargava.opticalshop.auth.dto.ChangePasswordRequest;
import com.bhargava.opticalshop.auth.dto.LoginRequest;
import com.bhargava.opticalshop.auth.dto.LoginResponse;

public interface IAuthService {

    LoginResponse login(LoginRequest request);

    LoginResponse getCurrentUser(String username);

    void changePassword(String username, ChangePasswordRequest request);
}
