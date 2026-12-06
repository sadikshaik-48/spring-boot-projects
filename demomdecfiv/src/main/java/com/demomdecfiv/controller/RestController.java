package com.demomdecfiv.controller;


import com.demomdecfiv.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/req")
public class RestController {

    @GetMapping("/geta")
    public String getA(){
        return "String data returned through the get request";
    }

    @GetMapping("/getb")
    public String getB(@PathVariable int i){
        return "You choose the number " + i + " through the url path";
    }

    @PostMapping("/posta")
    public String postA(@RequestBody Data data){
        return "id is: " + data.getId() +
                ", Name is: " + data.getName() +
                ", Gender is: " + data.getGender();
    }

    @PostMapping("/postb")
    public ResponseEntity<String> postB(@RequestBody Data data){
        String a = "id is: " + data.getId() +
                ", Name is: " + data.getName() +
                ", Gender is: " + data.getGender();
        return ResponseEntity.ok(a);
    }

    @PostMapping("/postc/{id}")
    public ResponseEntity<String> postC(@PathVariable int id, @RequestBody Data data){
        String a = "id is: " + id +
                ", Name is: " + data.getName() +
                ", Gender is: " + data.getGender();
        return ResponseEntity.ok(a);
    }

    @PutMapping("/puta")
    public String putA(@PathVariable int id, Data data){
        return "Updated id: " + data.getId() +
                ", UpdatedName: " + data.getName() +
                ", Gender is: " + data.getGender();
    }

    @PatchMapping("/patcha/{/id}")
    public String patchA(@PathVariable int id, @RequestBody Data data){
        return "Updated Name is: " + data.getName();
    }


    @PatchMapping("/patchb/{/id}")
    public String patchB(@PathVariable int id, @RequestBody Data data){
        return "Updated Gender is: " + data.getGender();
    }

    @DeleteMapping("/deletea/{/id}")
    public String deleteA(@PathVariable int id){
        return "Student with Id " + id + "has been Deleted";
    }
}
