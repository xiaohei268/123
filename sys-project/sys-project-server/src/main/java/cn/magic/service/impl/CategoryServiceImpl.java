package cn.magic.service.impl;

import cn.magic.entity.Category;
import cn.magic.mapper.CategoryMapper;
import cn.magic.service.CategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 分类服务实现类
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Override
    public List<Category> selectByType(Integer type) {
        return baseMapper.selectByType(type);
    }

    @Override
    public List<Category> selectAll() {
        return baseMapper.selectAll();
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        Category category = new Category();
        category.setStatus(status);
        category.setId(id);
        baseMapper.updateById(category);
    }
}
