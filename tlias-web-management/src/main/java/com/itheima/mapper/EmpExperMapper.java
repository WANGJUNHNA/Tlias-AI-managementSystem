package com.itheima.mapper;

import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*
* 员工工作经历
* */
@Mapper
public interface EmpExperMapper {
    //批量保存员工工作信息
    void insertBatch(List<EmpExpr> emprList);
    //批量删除员工工作信息
    void deleteByEmpIds(List<Integer> empIds);
}
