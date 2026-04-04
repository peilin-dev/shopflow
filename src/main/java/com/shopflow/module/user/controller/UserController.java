package com.shopflow.module.user.controller;

import com.shopflow.common.Result;
import com.shopflow.common.UserContext;
import com.shopflow.module.user.dto.UserLoginDTO;
import com.shopflow.module.user.service.UserService;
import com.shopflow.module.user.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public Result<String> register(@RequestBody UserLoginDTO dto) {
        userService.register(dto.getUsername(), dto.getPassword());
        return Result.success("Registration successful");
    }

    @PostMapping("/login")
    public Result<String> login(@RequestBody UserLoginDTO dto) {
        String token = userService.login(dto.getUsername(), dto.getPassword());
        return Result.success(token);
    }

    @GetMapping("/info")
    public Result<UserVO> getUserInfo() {
        Long userId = UserContext.getUserId();
        UserVO vo = userService.getUserInfo(userId);
        return Result.success(vo);
    }
}