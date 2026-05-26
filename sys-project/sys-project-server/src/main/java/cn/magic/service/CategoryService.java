package cn.magic.service;

import cn.magic.entity.Category;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 分类服务接口
 */
public interface CategoryService extends IService<Category> {

    /**
     * 根据类型查询分类列表
     * @param type
     * @return
     */
    List<Category> selectByType(Integer type);

    /**
     * 查询所有分类
     * @return
     */
    List<Category> selectAll();

    /**
     * 启用禁用分类
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);
}
