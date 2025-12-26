package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.controller.LoginController;
import com.itheima.mapper.EmpExperMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
//员工管理Service接口实现类
@Service
public class EmpServiceImpl implements EmpService {
    private static final org.slf4j.Logger log  = LoggerFactory.getLogger(EmpServiceImpl.class);
    @Autowired
    private EmpMapper empMapper;//创建EmpMapper对象
    @Autowired
    private EmpExperMapper empExperMapper;

/*    //-------------原始分页查询的实现-------------
    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        //1.调用mapper接口，查询总记录数
        long total = empMapper.count();

        //2.调用mapper接口，查询结果列表
        Integer start = (page-1)*pageSize;//计算起始索引
        List<Emp> rows = empMapper.list(start, pageSize);

        //3.封装结果数据PageResult<Emp>
        return  new PageResult<Emp>(total,rows);
    }*/

    //基于MyBatis分页插件PageHelper的分页查询
    /*
    * 1.定义的SQL语句的结尾不能加分号
    * 2.分页查询结果，返回Page对象，里面封装了分页结果数据
    * 3.PageHelper仅只能对紧跟在其后的第一个查询语句进行处理
    * */
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {//前两个为分页参数，后四个为条件查询参数
            //1. 设置分页参数（PageHelper）
            PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());//page:当前页码  pageSize:每页记录数
            //2. 调用mapper接口查询
            List<Emp> emplist = empMapper.list(empQueryParam);//查询所有员工数据
            //3. 封装结果数据
            Page< Emp> p = (Page<Emp>) emplist;//强转成Page<Emp>，因为emp实际上就是Page，继承了ArrayList。封装成PageResult
            return new PageResult(p.getPages(),p.getResult());//第一个参数是总页数，第二个参数是结果列表
        }

    @Override
    public void save(Emp emp) {
        //1.保存员工的基本信息
        emp.setCreateTime(LocalDateTime.now());//设置创建时间和更新时间
        emp.setUpdateTime(LocalDateTime.now());

        //保存员工基本信息
        empMapper.insert(emp);

        //2.保存员工的工作信息
        List<EmpExpr> emprList = emp.getExpriList();
        if (!CollectionUtils.isEmpty( emprList)) {
            //遍历集合，为empId赋值，为每个员工工作信息设置员工id
            emprList.forEach(empExpr ->{ empExpr.setEmpId(emp.getId());
            });
            empExperMapper.insertBatch(emprList);//批量保存员工工作信息
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        //1.批量删除员工基本信息
        empMapper.deleteByIds(ids);
        //2.批量删除员工工作信息
        empExperMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }


    //修改员工信息
    @Transactional(rollbackFor = Exception.class)//添加事务注解，出现任何异常都回滚
    @Override
    public void update(Emp emp) {
        //1.根据ID修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //2.根据ID修改员工的工作经历信息

        //2.1 删除员工原来的工作信息
        empExperMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        //2.2 批量保存员工新的工作信息
        List<EmpExpr> expriList = emp.getExpriList();
        if (!CollectionUtils.isEmpty( expriList)) {
            //遍历集合，为empId赋值，为每个员工工作信息设置员工id
            expriList.forEach(empExpr ->{ empExpr.setEmpId(emp.getId());
            });
            empExperMapper.insertBatch(expriList);//批量保存员工工作信息
        }
    }

    @Override
    public LoginInfo login(Emp emp) {
        //1.调用mapper接口，根据用户名和密码查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        //2.判断：是否存在员工，如果存在则组装登录成功信息
        if(e != null){
            log.info("登录成功：{}",e);
            return new LoginInfo("",e.getName(),e.getUsername(),e.getId());

        }
        //3.不存在，返回null
        return null;
    }


}
