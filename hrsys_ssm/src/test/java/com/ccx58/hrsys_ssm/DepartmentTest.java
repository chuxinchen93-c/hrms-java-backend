package com.ccx58.hrsys_ssm;

import com.ccx58.hrsys_ssm.dao.DepartmentDao;
import com.ccx58.hrsys_ssm.entity.Department;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
public class DepartmentTest {

    @Autowired
    private DepartmentDao departmentDao;

    //查询全部部门
    @Test
    void testSearch(){
        List<Department> list = departmentDao.search();
        for(Department dep : list){
            System.out.println(dep);
        }
    }

    //根据id查询部门
    @Test
    void testSearchById(){
        Department dep = departmentDao.searchById(1);
        System.out.println(dep);
    }

    //新增部门
    @Test
    void testAdd(){
        Department dep = new Department();
        dep.setName("研发部");
        dep.setNumber(1);
        departmentDao.add(dep);
        System.out.println("新增成功");
    }

    //修改部门
    @Test
    void testUpdate(){
        Department dep = new Department();
        dep.setId(1);
        dep.setName("研发部_修改");
        dep.setNumber(1);
        departmentDao.update(dep);
        System.out.println("修改成功");
    }

    //删除部门
    @Test
    void testDelete(){
        departmentDao.delete(1);
        System.out.println("删除成功");
    }
}
