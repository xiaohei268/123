package cn.magic.controller.admin;

import cn.magic.dto.EmployeeDTO;
import cn.magic.dto.EmployeePageQueryDTO;
import cn.magic.entity.Employee;
import cn.magic.service.EmployeeService;
import cn.magic.utils.ResultVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
@Tag(name = "员工相关接口")  // swagger文档 https://doc.xiaominfo.com/docs/quick-start
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    /**
     * 新增员工
     * @param employeeDTO
     * @return
     */
    @PostMapping
    @Operation(summary="新增员工")
    public ResultVo save(@RequestBody EmployeeDTO employeeDTO){
        log.info("新增员工：{}",employeeDTO);
        employeeService.save(employeeDTO);
        return ResultVo.success();
    }

    /**
     * 启用禁用员工账号
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @Operation(summary = "启用禁用员工账号")
    public ResultVo startOrStop(@PathVariable("status") Integer status, @RequestParam("id") Long id){
        log.info("启用禁用员工账号：{}, {}",status,id);
        employeeService.startOrStop(status,id);//后绪步骤定义
        return ResultVo.success("修改成功！");
    }


    @GetMapping("/page")
    @Operation(summary="分页查询")
    public ResultVo page(EmployeePageQueryDTO employeePageQueryDTO){
        log.info("分页查询：{}",employeePageQueryDTO);
        Page page = employeeService.pageQuery(employeePageQueryDTO);
        return ResultVo.success(page);
    }
    /**
     * 根据id查询员工信息
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据id查询员工信息")
    public ResultVo getById(@PathVariable("id") Long id){
        Employee employee = employeeService.getById(id);
        return ResultVo.success(employee);
    }
    /**
     * 编辑员工信息
     * @param employeeDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "编辑员工信息")
    public ResultVo update(@RequestBody EmployeeDTO employeeDTO){
        log.info("编辑员工信息：{}", employeeDTO);
        employeeService.update(employeeDTO);
        return ResultVo.success("修改成功！");
    }

    /**
     * 删除员工
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除员工")
    public ResultVo delete(@PathVariable("id") Long id){
        log.info("删除员工：{}", id);
        employeeService.delete(id);
        return ResultVo.success("删除成功！");
    }
}
