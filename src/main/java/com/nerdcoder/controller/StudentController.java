package com.nerdcoder.controller;

import com.nerdcoder.model.Student;
import com.nerdcoder.sampletestpackage.CompletableFutureTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

@RestController
public class StudentController {

  @Autowired
  private CompletableFutureTest completableFutureTest;


  @RequestMapping("/getStudents")
  public List<Student> getStudents() {
    List<Student> students = List.of(new Student(1, "Jeevan", 24),
            new Student(2, "Harshitha", 26),
            new Student(3, "Pranathi", 24));
    return students;
  }


  @GetMapping("testCompletableFuture")
  public void testCompletableFuture() {
    CompletableFuture.supplyAsync(() -> completableFutureTest.matchingIdGenerator())
            .thenRun(() -> completableFutureTest.validateMatchingId());
  }

}
