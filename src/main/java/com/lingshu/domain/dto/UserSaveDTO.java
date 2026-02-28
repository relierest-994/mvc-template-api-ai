package com.lingshu.domain.dto;

import lombok.Data;

@Data
public class UserSaveDTO {

    /**
     * 用户ID
     */
    private String id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 状态（1-正常，0-禁用）
     */
    private Integer status;

}