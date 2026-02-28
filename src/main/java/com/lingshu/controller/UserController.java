package com.lingshu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.lingshu.common.result.Result;
import com.lingshu.domain.dto.UserQueryDTO;
import com.lingshu.domain.dto.UserSaveDTO;
import com.lingshu.domain.vo.UserVO;
import com.lingshu.service.IUserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    /**
     * 保存用户
     */
    @PostMapping("/save")
    public Result<?> save(@RequestBody UserSaveDTO dto) {
        userService.saveUser(dto);
        return Result.success(null);
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/info")
    public Result<UserVO> getById(@RequestParam String id) {
        UserVO vo = userService.getUserById(id);
        return Result.success(vo);
    }

    /**
     * 分页查询用户
     */
    @GetMapping("/page")
    public Result<IPage<UserVO>> page(UserQueryDTO dto) {
        IPage<UserVO> page = userService.pageUser(dto);
        return Result.success(page);
    }

    /**
     * 删除用户
     */
    @PostMapping("/delete")
    public Result<?> delete(@RequestParam String id) {
        userService.deleteUser(id);
        return Result.success(null);
    }

}