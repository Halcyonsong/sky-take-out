package com.sky.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.sky.provider.UserIdProvider;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    private static final String FIELD_CREATE_TIME = "createTime";
    private static final String FIELD_UPDATE_TIME = "updateTime";

    private static final String FIELD_CREATE_USER = "createUser";
    private static final String FIELD_UPDATE_USER = "updateUser";

    @Autowired(required = false)
    private UserIdProvider userIdProvider;

    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, FIELD_CREATE_TIME, LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, FIELD_UPDATE_TIME, LocalDateTime.class, LocalDateTime.now());

        if (userIdProvider != null && userIdProvider.getCurrentUserId() != null) {
            Long userId = userIdProvider.getCurrentUserId();
            this.strictInsertFill(metaObject, FIELD_CREATE_USER, Long.class, userId);
            this.strictInsertFill(metaObject, FIELD_UPDATE_USER, Long.class, userId);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, FIELD_UPDATE_TIME, LocalDateTime.class, LocalDateTime.now());

        if (userIdProvider != null && userIdProvider.getCurrentUserId() != null) {
            Long userId = userIdProvider.getCurrentUserId();
            this.strictUpdateFill(metaObject, FIELD_UPDATE_USER, Long.class, userId);
        }
    }
}
