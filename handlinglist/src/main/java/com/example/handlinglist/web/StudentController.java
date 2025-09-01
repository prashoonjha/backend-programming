package com.example.handlinglist.web;

import com.example.handlinglist.domain.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {

  @GetMapping("/hello")
  public String studentList(Model model) {
    List<Student> students = new ArrayList<>();
    students.add(new Student("Minna", "Pellikka"));
    students.add(new Student("Tanja", "Bergius"));
    students.add(new Student("Jukka", "Juslin"));

    model.addAttribute("message", "Welcome to Student List!");
    model.addAttribute("students", students);

    return "studentlist";
  }
}
