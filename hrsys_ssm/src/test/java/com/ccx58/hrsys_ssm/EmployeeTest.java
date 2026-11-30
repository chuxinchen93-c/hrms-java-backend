package com.ccx58.hrsys_ssm;

import com.ccx58.hrsys_ssm.dao.EmployeeDao;
import com.ccx58.hrsys_ssm.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
public class EmployeeTest {

    @Autowired
    private EmployeeDao employeeDao;

    //查询全部员工
    @Test
    void testFindAll(){
        List<Employee> list = employeeDao.findAll();
        for(Employee emp : list){
            System.out.println(emp);
        }
    }

    //根据id查询单个员工
    @Test
    void testFindById(){
        Employee emp = employeeDao.findById(1);
        System.out.println(emp);
    }

    //新增员工
    @Test
    void testAddEmployee(){
        Employee emp = new Employee();
        emp.setName("张三");
        emp.setDepId(2);
        employeeDao.add(emp);
        System.out.println("新增成功");
    }

    //修改员工
    @Test
    void testUpdate(){
        Employee emp = new Employee();
        emp.setId(1);
        emp.setName("张三_修改");
        emp.setDepId(3);
        employeeDao.update(emp);
        System.out.println("修改成功");
    }

    //删除员工
    @Test
    void testDelete(){
        employeeDao.delete(5);
        System.out.println("删除成功");
    }
}
