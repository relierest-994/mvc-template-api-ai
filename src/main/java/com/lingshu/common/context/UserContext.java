package com.lingshu.common.context;

import java.util.Objects;

public class UserContext {

    private static final ThreadLocal<String> USER_ID = new ThreadLocal<>();

    // 设置用户ID
    public static void setUserId(String userId) {
        USER_ID.set(userId);
    }

    // 获取用户ID
    public static String getUserId() {
        return USER_ID.get();
    }

    // 清除用户ID
    public static void clear() {
        USER_ID.remove();
    }

    // 检查是否有用户登录
    public static boolean isLogin() {
        return Objects.nonNull(USER_ID.get());
    }

}