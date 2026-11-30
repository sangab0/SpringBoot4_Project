package com.inspirecamp7.myspringbootproject4.Controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @Controller + @ResponseBody = @RestController
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {

    private final UserRepository userRepository;

    // Constructor Injection
//    public UserRestController(UserRepository userRepository) {
//        System.out.println("UserRepository 구현 클래스명 = " + userRepository.getClass().getName());
//        this.userRepository = userRepository;
//    }

    // User 등록
    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
//        UserEntity savedUser = userRepository.save(user);
//        return savedUser;
        return userRepository.save(user);
    }

    // User 목록 조회
    // 여러개 담겨야하니까 List
    @GetMapping
    public List<UserEntity> getUsers(){
//        List<UserEntity> userEntityList = userRepository.findAll();
//        return userEntityList;
        return userRepository.findAll();
    }

    // User 수정


}
