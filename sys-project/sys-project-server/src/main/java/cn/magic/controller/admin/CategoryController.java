package cn.magic.controller.admin;

import cn.magic.entity.Category;
import cn.magic.service.CategoryService;
import cn.magic.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 分类管理
 */
@RestController
@RequestMapping("/admin/category")
@Slf4j
@Tag(name = "分类相关接口")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 新增分类
     * @param category
     * @return
     */
    @PostMapping
    @Operation(summary = "新增分类")
    public ResultVo save(@RequestBody Category category){
        log.info("新增分类：{}", category);
        categoryService.save(category);
        return ResultVo.success();
    }

    /**
     * 根据类型查询分类列表
     * @param type
     * @return
     */
    @GetMapping("/type/{type}")
    @Operation(summary = "根据类型查询分类")
    public ResultVo listByType(@PathVariable Integer type){
        log.info("根据类型查询分类：{}", type);
        List<Category> list = categoryService.selectByType(type);
        return ResultVo.success(list);
    }

    /**
     * 查询所有分类
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "查询所有分类")
    public ResultVo list(){
        List<Category> list = categoryService.selectAll();
        return ResultVo.success(list);
    }

    /**
     * 根据id查询分类
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据id查询分类")
    public ResultVo getById(@PathVariable Long id){
        Category category = categoryService.getById(id);
        return ResultVo.success(category);
    }

    /**
     * 修改分类信息
     * @param category
     * @return
     */
    @PutMapping
    @Operation(summary = "修改分类信息")
    public ResultVo update(@RequestBody Category category){
        log.info("修改分类信息：{}", category);
        categoryService.updateById(category);
        return ResultVo.success("修改成功！");
    }

    /**
     * 删除分类
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除分类")
    public ResultVo delete(@PathVariable Long id){
        log.info("删除分类：{}", id);
        categoryService.removeById(id);
        return ResultVo.success("删除成功！");
    }

    /**
     * 启用禁用分类
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @Operation(summary = "启用禁用分类")
    public ResultVo startOrStop(@PathVariable Integer status, Long id){
        log.info("启用禁用分类：{}, {}", status, id);
        categoryService.startOrStop(status, id);
        return ResultVo.success("修改成功！");
    }
}
