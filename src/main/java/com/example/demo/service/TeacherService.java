package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Teacher;


	public interface TeacherService {
	Teacher saveTeacher(Teacher teacher);
	List<Teacher> getAllTeachers();
	Teacher getTeacherById(Long id);
	Teacher updateTeacher(Long id, Teacher teacher);
	void deleteTeacher(Long id);
	}

	
	
