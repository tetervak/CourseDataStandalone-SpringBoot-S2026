package ca.tetervak.coursedata.controller;

import ca.tetervak.coursedata.repository.CourseRepository;
import ca.tetervak.coursedata.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.util.NoSuchElementException;

@Controller
public class CourseController {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseController(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping({"/", "/index"})
    public String showIndex() {
        return "index";
    }

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "course-list";
    }

    @GetMapping("/courses/{code}")
    public String showCourseDetails(@PathVariable String code, Model model) {
        model.addAttribute("course", courseRepository.findById(code).orElseThrow());
        return "course-details";
    }

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "student-list";
    }

    @GetMapping("/students/{id}")
    public String showStudentDetails(@PathVariable Integer id, Model model) {
        model.addAttribute("student", studentRepository.findById(id).orElse(null));
        return "student-details";
    }

    @ModelAttribute("localDate")
    LocalDate getlLocalDate(){
        return LocalDate.now();
    }

    @ExceptionHandler(NoSuchElementException.class)
    ModelAndView dataNotFound(NoSuchElementException e){
        ModelAndView mv = new ModelAndView("data-not-found", "message", e.getMessage());
        mv.addObject("localDate", getlLocalDate());
        return mv;
    }
}
