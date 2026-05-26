package cn.magic.controller;

import cn.magic.utils.ResultVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

//@Controller
@RestController
@RequestMapping("/hello")
public class HelloController {


    @GetMapping
    public ResultVo hello(){

        return ResultVo.success("请求成功！","hello --- 马小小同学！！");
    }


    @GetMapping("/list")
    public ResultVo list(){
        List list = new ArrayList();
        list.add("班长");
        list.add("刘涛");
        list.add("小马同学");

        return ResultVo.success(list);
    }

}
