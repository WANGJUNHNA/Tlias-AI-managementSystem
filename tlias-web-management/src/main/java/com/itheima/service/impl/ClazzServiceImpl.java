package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;

    //分页查询
    @Override
    public PageResult page(ClazzQueryParam clazzQueryParam) {
        //1.设置PageHelper分页参数,简化数据库查询的分页操作
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        //2.调用mapper接口，查询结果列表
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);
        //3.封装结果数据
        Page<Clazz> P  = (Page<Clazz>)clazzList;//获取分页结果对象，强制转化
        return new PageResult(P.getTotal(), clazzList);//总记录数，结果集
    }

    //添加班级
    @Override
    public void save(Clazz clazz) {
        //1.补全基础属性
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        //2.保存班级基本信息
        clazzMapper.insert(clazz);
    }
    //根据ID查询班级信息（查询回显）
    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.getInfo(id);
    }

    //修改班级信息
    @Override
    public void update(Clazz clazz) {
        //1.补全基础属性
        clazz.setUpdateTime(LocalDateTime.now());
        //2.根据ID修改班级基本信息
        clazzMapper.updateById(clazz);
    }

    //删除班级信息
    @Override
    public void delete(Integer id) {
        clazzMapper.deleteById(id);
    }

    //查询所有班级信息
    @Override
    public Object list() {
        return clazzMapper.findAll();
    }
}
