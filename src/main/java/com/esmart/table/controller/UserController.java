package com.esmart.table.controller;

import com.esmart.table.model.UserDO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = {"http://127.0.0.1:8000", "http://localhost:8000"},
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class UserController {


    @GetMapping("/account")
    public ResponseEntity<UserDO> login(UserDO user) {
        UserDO userDO = new UserDO();
        return new ResponseEntity<>(userDO, HttpStatus.OK);
    }

}