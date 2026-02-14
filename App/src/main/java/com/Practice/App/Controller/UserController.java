package com.Practice.App.Controller;

import com.Practice.App.Aop.RouteByStateCd;
import com.Practice.App.Dao.Repo.UserRepository;
import com.Practice.App.Entity.UserDetails;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.net.ssl.SSLEngineResult;
import java.util.List;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    private final UserRepository userRepository;
    @GetMapping("/details/{stateCd}")
    @RouteByStateCd(param = "stateCd")
    public ResponseEntity<List<UserDetails>> eligibleUsersByStates(@PathVariable String stateCd){
        List<UserDetails> userListByStateCd = userRepository.findByStateCd(stateCd);
        return new ResponseEntity<>(userListByStateCd, HttpStatus.OK);
    }
}
