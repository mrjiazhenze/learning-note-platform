package com.learning.common.constant;

public final class CommonConstant {
    public static final String TOKEN_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final long TOKEN_EXPIRATION = 86400000L;
    public static final String USER_ID_CLAIM = "userId";
    public static final String USERNAME_CLAIM = "username";

    private CommonConstant() {}
}
