package com.practice.springRest;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CourseService {

	private CourseRepository repo;

	public CourseService(CourseRepository repo) {
		this.repo = repo;
	}

	// getAllCourses
	public List<Course> getAllCourses() {
		return repo.findAll();
	}

	// addCourse
	public Course addCourse(Course course) {
		return repo.save(course);
	}

	// updateCourse
	public Course updateCourse(Course course) {
		Optional<Course> updatedCourse = repo.findById(course.getId());
		if(updatedCourse.isPresent()) {
			return repo.save(course);
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
	}

	// getCouresById
	public Course getCourseById(int id) {
		Optional<Course> course = repo.findById(id);
		if(course.isPresent()) {
			return course.get();
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
	}

	// deleteCourse
	public void deleteCourse(int id) {
		Optional<Course> course = repo.findById(id);
		if(course.isPresent()) {
			repo.deleteById(id);
			return;
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
	}

//--------------------------understanding Optional methods------------------------------
//	isPresent() 	– Checks whether a value exists
//	get() 			– Retrieves the value
//	orElse() 		– Returns a default value
//	orElseGet() 	– Lazily supplies a default value
//	orElseThrow() 	– Throws an exception if empty
//	ifPresent() 	– Executes an action if present

	// getCouresByIdUsingisPresent()
	public Course getCourseByIdUsingisPresent(int id) {
		Optional<Course> course = repo.findById(id);
		if (course.isPresent()) {
			return course.get();
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
	}

	// getCourseOrDefaultUsingOrElse
	public Course getCourseOrDefaultUsingOrElse(int id) {
		Optional<Course> course = repo.findById(id);

		return course.orElse(new Course());
	}

	// getCourseOrDefaultUsingOrElseGet
	public Course createDefaultCourse() {
		return new Course();
	}

	public Course getCourseOrDefaultUsingOrElseGet(int id) {
		Optional<Course> course = repo.findById(id);

		return course.orElseGet(new Supplier<Course>() {
			@Override
			public Course get() {
				return createDefaultCourse();
			}
		});
	}

	// getCourseByIdUsingOrElseThrow
	public Course getCourseByIdUsingOrElseThrow(int id) {

		Optional<Course> course = repo.findById(id);

		return course.orElseThrow(new Supplier<ResponseStatusException>() {
			@Override
			public ResponseStatusException get() {
				return new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
			}
		});
	}

	// ifPresent()
	public void getCourseUsingIfPresent(int id) {

		Optional<Course> course = repo.findById(id);

		course.ifPresent(new Consumer<Course>() {
			@Override
			public void accept(Course c) {
				System.out.println(c);
			}

		});
	}

}
