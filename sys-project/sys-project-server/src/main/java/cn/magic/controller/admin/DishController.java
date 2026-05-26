package cn.magic.controller.admin;

import cn.magic.entity.Dish;
import cn.magic.service.DishService;
import cn.magic.utils.ResultVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/admin/dish")
@RequiredArgsConstructor
@Tag(name = "菜品管理")
public class DishController {

    private final DishService dishService;

    @GetMapping("/page")
    @Operation(summary = "分页查询")
    public ResultVo page(@RequestParam("curPage") Integer curPage,
                         @RequestParam("pageSize") Integer pageSize,
                         @RequestParam("name") String name) {
        log.info("分页查询菜品：{}, {}, {}", curPage, pageSize, name);
        Page<Dish> page = new Page<>(curPage, pageSize);
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            queryWrapper.like(Dish::getName, name);
        }
        queryWrapper.orderByDesc(Dish::getCreateTime);
        IPage<Dish> resultPage = dishService.pageQuery(page, queryWrapper);
        return ResultVo.success(resultPage);
    }

    @GetMapping("/list")
    @Operation(summary = "查询所有菜品")
    public ResultVo list() {
        List<Dish> list = dishService.selectAll();
        return ResultVo.success(list);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据id查询菜品")
    public ResultVo getById(@PathVariable("id") Long id) {
        Dish dish = dishService.getById(id);
        return ResultVo.success(dish);
    }

    @PostMapping
    @Operation(summary = "添加菜品")
    public ResultVo save(@RequestBody Dish dish) {
        log.info("添加菜品：{}", dish);
        dish.setSales(0);
        dish.setStatus(1);
        dishService.save(dish);
        return ResultVo.success("添加成功！");
    }

    @PutMapping
    @Operation(summary = "修改菜品")
    public ResultVo update(@RequestBody Dish dish) {
        log.info("修改菜品：{}", dish);
        dishService.update(dish);
        return ResultVo.success("修改成功！");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除菜品")
    public ResultVo delete(@PathVariable("id") Long id) {
        log.info("删除菜品：{}", id);
        dishService.delete(id);
        return ResultVo.success("删除成功！");
    }

    @PostMapping("/status/{status}")
    @Operation(summary = "停售/上架菜品")
    public ResultVo startOrStop(@PathVariable("status") Integer status, @RequestParam("id") Long id) {
        log.info("停售/上架菜品：{}, {}", status, id);
        dishService.startOrStop(status, id);
        return ResultVo.success("修改成功！");
    }
}