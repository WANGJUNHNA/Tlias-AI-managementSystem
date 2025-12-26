package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {

    //分页动态查询
    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    //添加班级
    void insert(Clazz clazz);

    //查询班级
    Clazz getInfo(Integer id);

    //修改班级
    void updateById(Clazz clazz);

    //删除班级
    void deleteById(Integer id);

    //查询所有班级
    Object findAll();
}
