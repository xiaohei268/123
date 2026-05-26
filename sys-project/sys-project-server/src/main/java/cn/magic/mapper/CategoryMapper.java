package cn.magic.mapper;

import cn.magic.entity.Category;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 分类Mapper
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    /**
     * 根据类型查询分类列表
     * @param type
     * @return
     */
    @Select("select * from category where type = #{type} and status = 1 order by sort asc")
    List<Category> selectByType(Integer type);

    /**
     * 查询所有分类（包含禁用状态）
     * @return
     */
    @Select("select * from category order by type asc, sort asc")
    List<Category> selectAll();
}
