package my.fpt.springboot3x.controller;

import jakarta.validation.Valid;
import my.fpt.springboot3x.dto.request.UserRequestDto;
import my.fpt.springboot3x.entity.User;
import my.fpt.springboot3x.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @PostMapping("/save")
    public ResponseEntity<User> save(@Valid @RequestBody UserRequestDto userRequestDto) {
        return ResponseEntity.ok(userService.save(userRequestDto));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> findUser(@PathVariable String userId) {
        return ResponseEntity.ok(userService.findById(userId));
    }
}
