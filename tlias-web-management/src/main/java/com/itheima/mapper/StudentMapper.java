package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    //添加学生信息
    void insert(Student student);

    //分页查询
    List<Student> list(StudentQueryParam studentQueryParam);

    //根据ID查询学生信息
    Student getById(Integer id);

    //根据ID修改学生信息
    void updateById(Student student);

    //根据ID删除学生信息
    void deleteById(Integer id);

    //根据ID修改学生信息
    @Update("update student set violation_count = violation_count + 1 , violation_score = violation_score + #{score} , update_time = now() where id = #{id}")
    void updateViolation(Integer id, Integer score);

    //统计学生学历数据
    @MapKey("name")
    List<Map<String, Object>> countStudentDegreeData();

    //统计学生人数
    @Select("select c.name cname , count(s.id) scount from clazz c  left join student s on s.clazz_id = c.id group by c.name order by count(s.id) desc ")
    List<Map<String,Object>> countStudentData();
}
