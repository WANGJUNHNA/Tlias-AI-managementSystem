package com.itheima.mapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/*
* 员工信息
* */
@Mapper
public interface EmpMapper {
/*
//----------------原始分页查询的实现-----------------
    */
/*
    * 查询总记录数
    * *//*

    @Select("select count(*) from emp e  left join  dept d on e.dept_id = d.id;")
    public  long count();

    */
/*
    * 分页查询：查询员工信息
    * *//*

    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc limit #{start},#{pageSize};")
    public List<Emp> list(Integer start,Integer pageSize);
*/
    //@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id  order by e.update_time desc")
    //public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);
    //条件查询员工信息
    public List<Emp> list(EmpQueryParam empQueryParam);//用EmpQueryParam来接收参数优化代码

    //新增员工基本信息
    @Options(useGeneratedKeys = true,keyProperty = "id") // 主键返回：MyBatis 自动生成员工ID填充到 emp.id 属性中
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime}")
    void insert(Emp emp);

    //批量删除员工基本信息
    void deleteByIds(List<Integer> ids);
    //根据ID查询员工信息
    Emp getById(Integer id);

    //修改员工基本信息
    void updateById(Emp emp);

    //统计员工职位人数
    @MapKey("pos")
    List<Map<String, Object>>countEmpJobData();

    //统计员工性别人数
    @MapKey("pos")
    List<Map<String, Object>> countEmpGenderData();

    @Select("select id,username,name from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}