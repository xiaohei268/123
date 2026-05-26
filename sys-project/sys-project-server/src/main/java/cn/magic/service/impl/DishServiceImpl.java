package cn.magic.service.impl;

import cn.magic.entity.Dish;
import cn.magic.mapper.DishMapper;
import cn.magic.service.DishService;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DishServiceImpl implements DishService {

    private final DishMapper dishMapper;

    @Override
    public IPage<Dish> pageQuery(Page<Dish> page, Wrapper<Dish> queryWrapper) {
        return dishMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<Dish> selectAll() {
        return dishMapper.selectList(null);
    }

    @Override
    public Dish getById(Long id) {
        return dishMapper.selectById(id);
    }

    @Transactional
    @Override
    public void save(Dish dish) {
        dishMapper.insert(dish);
    }

    @Transactional
    @Override
    public void update(Dish dish) {
        dishMapper.updateById(dish);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        dishMapper.deleteById(id);
    }

    @Transactional
    @Override
    public void startOrStop(Integer status, Long id) {
        Dish dish = Dish.builder()
                .id(id)
                .status(status)
                .build();
        dishMapper.updateById(dish);
    }
}