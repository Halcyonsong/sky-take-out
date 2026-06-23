package com.sky.employee.rediskey;

import com.sky.utils.rediskey.AbstractCacheKeyProvider;
import org.springframework.stereotype.Component;

@Component
public class EmployeeIdCacheKey extends AbstractCacheKeyProvider<Long> {
    private final String Employee_Pre = "employee:byId";

    @Override
    public String getPrefix() {
        return Employee_Pre;
    }
}
