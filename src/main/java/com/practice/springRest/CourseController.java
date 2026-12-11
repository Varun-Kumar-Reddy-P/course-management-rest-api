package com.practice.springRest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
	
	private CourseService service;
	
	public CourseController(CourseService service) {
		this.service = service;
	}
	
	@GetMapping("/courses")
	public ResponseEntity<List<Course>> getAllCoursese(){
		//return service.getAllCourses();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("Custom-Header", "SpringBoot")
							 .body(service.getAllCourses());
	}
	
	@PostMapping("/courses")
	public ResponseEntity<Course> addCourse(@RequestBody Course course) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.addCourse(course));
	}
	
	@PutMapping("/courses/{id}")
	public ResponseEntity<Course> updateCourse(@RequestBody Course course, @PathVariable int id) {
		course.setId(id);
		Course updatedCourse = service.updateCourse(course);
		return ResponseEntity.ok(updatedCourse);
	}
	
	@DeleteMapping("/courses/{id}")
	public ResponseEntity<Void> deleteCourse(@PathVariable int id) {
		service.deleteCourse(id);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/courses/{id}")
	public ResponseEntity<Course> getCourseById(@PathVariable int id) {
		
		  return ResponseEntity.ok(service.getCourseById(id));
	}
	
}
