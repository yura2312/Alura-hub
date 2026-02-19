package com.forumhub.api.security;

public class UserMapper {

    public static UserModel toUser(RegisterRequest request){
        return UserModel.builder()
                .username(request.username())
                .password(request.password())
                .role(request.role())
                .build();
    }
}
