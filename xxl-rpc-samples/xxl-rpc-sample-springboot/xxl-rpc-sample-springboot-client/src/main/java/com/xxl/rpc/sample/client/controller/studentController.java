package com.xxl.rpc.sample.client.controller;

import com.xxl.rpc.core.invoker.annotation.XxlRpcReference;
import com.xxl.rpc.sample.api.StudentService;
import com.xxl.rpc.sample.api.dto.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/student")
public class studentController {
    //从远程获取服务端提供的服务（找8090端口）
    //appname 服务端的项目名称，用来精确获取服务
    @XxlRpcReference(appname = "xxl-rpc-sample-springboot-server")
    private StudentService studentService;//远程代理服务对象

    /*
    @RequestMapping("")
    @ResponseBody
    public String student(Long id,String name){
        String result = "";
        result += ("<br> RPC Reqeuslt: id = " + id);
        result += ("<br> RPC Reqeuslt: name = " + name);
        try{
            Student student = studentService.getStudent(id,name);//调用远程服务
            result += ("<br><br> RPC Response: " + student);
        }catch (Throwable e){
            result += ("<br><br> RPC error: " + e.getMessage());
        }
        return result;
    }
    */
    @RequestMapping("/get")
    @ResponseBody
    public String student(Long id){
        Student student = studentService.getById(id);
        return student==null?"学生不存在":student.toString();
    }

    @RequestMapping("/add")
    @ResponseBody
    public String add(Long id,String name,Integer age,String className){
        Student student = new Student(name,id,age,className);
        boolean result = studentService.add(student);
        return result?"添加成功":"添加失败";
    }

    @RequestMapping("/list")
    @ResponseBody
    public String list(){
        return studentService.list().toString();
    }

}
