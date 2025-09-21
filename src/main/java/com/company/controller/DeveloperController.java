package com.company.controller;

import com.company.entity.Developer;
import com.company.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/developer")
public class DeveloperController {

    @Autowired
    private DeveloperService developerService;

    @PostMapping("/add")
    public ResponseEntity<String> addDeveloper(@RequestBody Developer developer){

        System.err.println(developer);
        developerService.saveDeveloper(developer);
        return new ResponseEntity<>("Data Saved Successfully", HttpStatus.CREATED);
    }
@GetMapping("/getAllData")
public ResponseEntity<List<Developer>> getAllData() {
      List<Developer> developerList= developerService.getAllDevelopers();
        return new ResponseEntity<>(developerList,HttpStatus.OK);
}
@GetMapping("/getById/{id}")
public ResponseEntity<Developer> getById (@PathVariable("id") int id) {

    Developer developer = developerService.getDeveloperById(id);
    return new ResponseEntity<>(developer, HttpStatus.OK);
}
@DeleteMapping("/deleteById/{id}")
public ResponseEntity<String> deleteById(@PathVariable("id") int id){
       String msg= developerService.deleteDEveloperById(id);
       return new ResponseEntity<>(msg,HttpStatus.OK) ;
}
@PutMapping("/update/{id}")
public ResponseEntity<Developer> updatedDeveloper(@PathVariable("id") int id,@RequestBody Developer developer){

     Developer updatedDeveloper=   developerService.updateDeveloper(id,developer);
        return new ResponseEntity<>(updatedDeveloper,HttpStatus.OK);
}
@GetMapping("/filter")
public ResponseEntity<List<Developer>> filterDeveloper(@RequestParam (required = false) String city,@RequestParam(required = false) String fName){

        List<Developer> sortedList=new ArrayList<>();
       if(fName !=null) {
           sortedList=  developerService.filterDataByFname(fName);

       }
        else{
           sortedList=   developerService.filterDataByCity(city);

       }


        return new ResponseEntity<>(sortedList,HttpStatus.OK);
}

@GetMapping("/filtered")
public ResponseEntity<List<Developer>> filterdDeveloper(@RequestParam (required = false) String gender){

     List<Developer> sortList=  developerService.filterDataByGender(gender);

        return new ResponseEntity<>(sortList,HttpStatus.OK);
}







}
