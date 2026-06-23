package com.sky.employee.employeeconfig;

import com.sky.provider.UserIdProvider;
import com.sky.utils.ThreadLocalUtil;
import com.sky.utils.context.UserContext;
import org.springframework.stereotype.Component;

@Component
public class ContextUserIdProvider implements UserIdProvider {
    @Override
    public Long getCurrentUserId() {
        UserContext ctx = ThreadLocalUtil.get(UserContext.class);
        return ctx != null ? ctx.getUserId() : null;
    }
}