package com.example.helloworld.controller;

import com.example.helloworld.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Operation(summary = "简短描述，显示在接口标题",description = "添加用户")
    /*
    @Operation(
        summary = "简短描述，显示在接口标题",           // 必填，相当于原来的 value
        description = "详细描述，显示在接口展开后",      // 相当于原来的 notes
        tags = {"用户模块", "管理模块"},                // 接口分组标签
        operationId = "getUserById",                   // 接口唯一ID
        deprecated = false,                            // 是否标记为已废弃
        hidden = false                                 // 是否在文档中隐藏
    )
    */
    @GetMapping("/user/{id}")
    public String getUserById(@PathVariable int id){
        System.out.println(id);
        return "获取信息";
    }

    @PostMapping("/user")
    public String save(User user){
        return  "添加用户";
    }

    @PutMapping("/user")
    public String update(User user){
        return "更新用户";
    }

    @DeleteMapping("/user/{id}")
    public String deleteById(@PathVariable int id){
        System.out.println(id);
        return "根据id删除用户";
    }
}
