package cn.magic.service;

import cn.magic.entity.Dish;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface DishService {

    IPage<Dish> pageQuery(Page<Dish> page, Wrapper<Dish> queryWrapper);

    List<Dish> selectAll();

    Dish getById(Long id);

    void save(Dish dish);

    void update(Dish dish);

    void delete(Long id);

    void startOrStop(Integer status, Long id);
}