package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

public interface ClazzService {

    //分页查询
    PageResult page(ClazzQueryParam clazzQueryParam);

    //添加班级
    void save(Clazz clazz);

    //查询班级
    Clazz getInfo(Integer id);

    //修改班级
    void update(Clazz clazz);

    //删除班级
    void delete(Integer id);

    //查询班级列表
    Object list();
}
