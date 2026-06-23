package com.sky.employee.controller.admin;

import com.sky.admin.dto.EmployeeDTO;
import com.sky.admin.dto.EmployeeLoginDTO;
import com.sky.admin.dto.EmployeePageQueryDTO;
import com.sky.admin.vo.EmployeeVO;
import com.sky.pojo.PageResult;
import com.sky.result.Result;
import com.sky.employee.service.EmployeeService;
import com.sky.admin.vo.EmployeeLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;


/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "员工相关接口")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/login")
    @Operation(summary = "员工登录")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        EmployeeLoginVO employeeLoginVO = employeeService.login(employeeLoginDTO);
        return Result.success(employeeLoginVO);
    }

    @PostMapping("/logout")
    @Operation(summary = "员工退出")
    public Result<String> logout(HttpServletRequest request) {
        employeeService.logout(request);
        return Result.success();
    }

    @PostMapping
    @Operation(summary ="新增员工")
    public Result<?> save(@RequestBody EmployeeDTO employeeDTO){
        employeeService.save(employeeDTO);
        return Result.success();
    }

    @GetMapping("/page")
    @Operation(summary ="员工分页查询")
    public Result<PageResult<EmployeeVO>> page(EmployeePageQueryDTO employeePageQueryDTO){
        PageResult<EmployeeVO> pageResult = employeeService.pageQuery(employeePageQueryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/status/{status}")
    @Operation(summary ="启用禁用员工账号")
    public Result<?> startOrStop(@PathVariable Integer status,@RequestParam("id") Long id){
        employeeService.startOrStop(status,id);
        return Result.success();
    }

    @GetMapping("/{id}")
    @Operation(summary ="根据id查询员工信息")
    public Result<EmployeeVO> getById(@PathVariable Long id){
        EmployeeVO employeeVO = employeeService.getById(id);
        return Result.success(employeeVO);
    }

    @PutMapping
    @Operation(summary ="编辑员工信息")
    public Result<?> update(@RequestBody EmployeeDTO employeeDTO){
        employeeService.update(employeeDTO);
        return Result.success();
    }

}
