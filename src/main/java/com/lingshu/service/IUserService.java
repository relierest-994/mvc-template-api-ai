package com.lingshu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lingshu.domain.dto.UserQueryDTO;
import com.lingshu.domain.dto.UserSaveDTO;
import com.lingshu.domain.entity.User;
import com.lingshu.domain.vo.UserVO;
import com.baomidou.mybatisplus.core.metadata.IPage;

public interface IUserService extends IService<User> {

    /**
     * 保存用户
     */
    void saveUser(UserSaveDTO dto);

    /**
     * 根据ID获取用户
     */
    UserVO getUserById(String id);

    /**
     * 分页查询用户
     */
    IPage<UserVO> pageUser(UserQueryDTO dto);

    /**
     * 删除用户
     */
    void deleteUser(String id);

}