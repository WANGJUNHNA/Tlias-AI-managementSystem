package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.*;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    //添加学生信息
    @Override
    public void save(Student student) {
        //1.补全基础属性
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());

        //2.添加学生信息
        studentMapper.insert(student);
    }
    //分页查询
    @Override
    public PageResult page(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        List<Student> studentList = studentMapper.list(studentQueryParam);
        Page<Student> P  = (Page<Student>)studentList;
        return new PageResult(P.getTotal(), studentList);
    }
    //查询学生信息（查询回显）
    @Override
    public Student getInfo(Integer id) {
        return studentMapper.getById( id);
    }

    //修改学生信息
    @Override
    public void update(Student student) {
        //1.补全基础属性
         student.setUpdateTime(LocalDateTime.now());
         //2.修改学生信息
         studentMapper.updateById(student);
    }

    //删除学生信息
    @Override
    public void delete(Integer id) {
         studentMapper.deleteById(id);
    }

    //学生违纪处理
    @Override
    public void violationHandle(Integer id, Integer score) {
        studentMapper.updateViolation(id,score);
    }


}
