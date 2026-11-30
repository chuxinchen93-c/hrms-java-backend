package com.ccx58.hrsys_ssm;

import com.ccx58.hrsys_ssm.entity.Employee;
import com.ccx58.hrsys_ssm.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import jakarta.annotation.Resource;
import java.util.List;

@SpringBootTest
public class EmployeeServiceTest {

    @Resource
    private EmployeeService employeeService;

    //测试查询全部员工
    @Test
    void testFindAll(){
        List<Employee> list = employeeService.findAll();
        System.out.println("===查询全部结果===");
        list.forEach(System.out::println);
    }

    //测试根据ID查询
    @Test
    void testFindById(){
        Employee emp = employeeService.findById(1);
        System.out.println("===按ID查询结果===");
        System.out.println(emp);
    }

    //测试新增员工
    @Test
    void testAdd(){
        Employee emp = new Employee();
        emp.setName("张强");
        emp.setDepId(2);
        employeeService.add(emp);
        System.out.println("===新增成功===");
    }

    //测试修改员工
    @Test
    void testUpdate(){
        Employee emp = new Employee();
        emp.setId(1);
        emp.setName("陈cx");
        emp.setDepId(3);
        employeeService.update(emp);
        System.out.println("===修改成功===");
    }

    //测试删除员工
    @Test
    void testDelete(){
        employeeService.delete(25);
        System.out.println("===删除成功===");
    }
}
