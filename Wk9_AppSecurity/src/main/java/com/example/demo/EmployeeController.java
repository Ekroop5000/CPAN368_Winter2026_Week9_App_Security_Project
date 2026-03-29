package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

public class EmployeeController {
	
	  @Autowired
      private EmployeeRepository empRepository;

     @RequestMapping("/index")
     public String home()
     {
     return "index";
     }

    @PostMapping("/add")
public @ResponseBody String add(@RequestParam("empId") int empId,
@RequestParam("empName") String empName,

    @RequestParam("jobTitle") String jobTitle,
    @RequestParam("salary") double salary,
    @RequestParam("deptNo") int deptNo)
{
Employee employee=new Employee(empId,empName,jobTitle,salary,deptNo);
empRepository.save(employee);
return "An employee info added";
}

    @RequestMapping("/edit")
    public String Modify()
    {
              return "edit";
    }

    @PostMapping("/update")
    public @ResponseBody String edit(@RequestParam("empId") int empId,
    @RequestParam("empName") String empName,
    @RequestParam("jobTitle") String jobTitle,
    @RequestParam("salary") double salary,
    @RequestParam("deptNo") int deptNo)
{
    Employee employee=new Employee(empId,empName,jobTitle,salary,deptNo);
    empRepository.save(employee);
    return "updated";
}

    @RequestMapping("/show")
    public String show(Model model)
{
    model.addAttribute("employees", empRepository.findAll());
    return "show";
    }

}
