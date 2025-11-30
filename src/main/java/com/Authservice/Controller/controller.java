package com.Authservice.Controller;

import com.Authservice.APIResponse.APIResponse;
import com.Authservice.Service.JWTService;
import com.Authservice.Service.service;
import com.Authservice.UserDTO.LoginDTO;
import com.Authservice.UserDTO.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class controller {


    private AuthenticationManager authenticationManager ;
     private service service;
     private JWTService jwtService;

    public controller(AuthenticationManager authenticationManager, com.Authservice.Service.service service, JWTService jwtService) {
        this.authenticationManager = authenticationManager;
        this.service = service;
        this.jwtService = jwtService;
    }

    @GetMapping("admin/welcome")
    public String welcome(){
        return "welcome";
    }

    @PostMapping("/register")
    public ResponseEntity<APIResponse> registration(@RequestBody UserDTO dto){
       APIResponse response= service.register(dto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }


    @PostMapping("/login")
    public ResponseEntity<APIResponse<String>> login(@RequestBody LoginDTO logindto){
        APIResponse<String> response=new APIResponse<>();
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                logindto.getUsername(), logindto.getPassword());

        try {
            Authentication authentication = authenticationManager.authenticate(token);

            if (authentication.isAuthenticated()){
                String jwttoken= jwtService.generatetoken(logindto.getUsername(),
                        authentication.getAuthorities().iterator().next().getAuthority());

                response.setMessage("Login sucessfull");
                response.setStatus(201);
                response.setData("user logged In");
                return  new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        response.setData("username or password is not matched");
        response.setStatus(401);
        response.setMessage("Failed");
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));
    }




    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    @GetMapping("hi")
    public  String hi(){
        return "hi";
    }
}
