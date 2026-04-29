package com.xxl.rpc.sample.server.service;

import com.xxl.rpc.core.provider.annotation.XxlRpcService;
import com.xxl.rpc.sample.api.StudentService;
import com.xxl.rpc.sample.api.dto.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@XxlRpcService//暴露服务端
@Service
public class StudentServicelmp implements StudentService {

    private static Logger logger = LoggerFactory.getLogger(StudentServicelmp.class);

    //模拟数据库
    private static final Map<Long,Student> studentMap = new ConcurrentHashMap<>();
    /*@Override
    public Student getStudent(Long id, String name) {
        if("error".equalsIgnoreCase(name)){
            throw new RuntimeException("参数错误");
        }

        String word = MessageFormat.format("学生信息:学号：{0}, 姓名:{1}, 该学生在{2}加入了软件2301班, this from {3}",
                id,
                name,
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                StudentServicelmp.class.getName());
        Student student = new Student();//TODO
        logger.info("response:{}", word);
        return student;
    }*/

    @Override
    public Student getById(Long id) {
        return studentMap.get(id);
    }

    @Override
    public boolean add(Student student) {
        if(student==null || student.getId()==null){
            return false;
        }
        studentMap.put(student.getId(),student);
        return true;
    }

    @Override
    public List<Student> list() {
        return new ArrayList<>(studentMap.values());
    }
}
