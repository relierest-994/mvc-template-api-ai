package com.lingshu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lingshu.common.mapper.UserMapperStruct;
import com.lingshu.domain.dto.UserQueryDTO;
import com.lingshu.domain.dto.UserSaveDTO;
import com.lingshu.domain.entity.User;
import com.lingshu.domain.vo.UserVO;
import com.lingshu.mapper.UserMapper;
import com.lingshu.service.IUserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Override
    public void saveUser(UserSaveDTO dto) {
        User user;
        if (dto.getId() != null) {
            user = getById(dto.getId());
            // 手动更新属性
            user.setUsername(dto.getUsername());
            user.setPassword(dto.getPassword());
            user.setEmail(dto.getEmail());
            user.setPhone(dto.getPhone());
            user.setStatus(dto.getStatus());
        } else {
            user = UserMapperStruct.INSTANCE.toUser(dto);
        }
        saveOrUpdate(user);
    }

    @Override
    public UserVO getUserById(String id) {
        User user = getById(id);
        return UserMapperStruct.INSTANCE.toUserVO(user);
    }

    @Override
    public IPage<UserVO> pageUser(UserQueryDTO dto) {
        IPage<User> page = new Page<>(dto.getPage(), dto.getSize());
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (dto.getUsername() != null) {
            wrapper.like(User::getUsername, dto.getUsername());
        }
        if (dto.getEmail() != null) {
            wrapper.like(User::getEmail, dto.getEmail());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(User::getStatus, dto.getStatus());
        }
        page = page(page, wrapper);
        return page.convert(UserMapperStruct.INSTANCE::toUserVO);
    }

    @Override
    public void deleteUser(String id) {
        removeById(id);
    }

}