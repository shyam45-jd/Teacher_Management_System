package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Teacher;
import com.example.demo.repoditory.TeacherRepository;
import com.example.demo.service.TeacherService;


	@Service
	public class TeacherServiceImpl implements TeacherService {


	private final TeacherRepository repository;


	public TeacherServiceImpl(TeacherRepository repository) {
	this.repository = repository;
	}


	@Override
	public Teacher saveTeacher(Teacher teacher) {
	return repository.save(teacher);
	}


	@Override
	public List<Teacher> getAllTeachers() {
	return repository.findAll();
	}


	@Override
	public Teacher getTeacherById(Long id) {
	return repository.findById(id)
	.orElseThrow(() -> new RuntimeException("Teacher not found"));
	}


	@Override
	public Teacher updateTeacher(Long id, Teacher teacher) {
	Teacher existing = getTeacherById(id);
	existing.setName(teacher.getName());
	existing.setSubject(teacher.getSubject());
	existing.setEmail(teacher.getEmail());
	return repository.save(existing);
	}


	@Override
	public void deleteTeacher(Long id) {
	repository.deleteById(id);
	}
	}


