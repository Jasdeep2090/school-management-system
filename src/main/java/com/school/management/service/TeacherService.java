package com.school.management.service;

import com.school.management.entity.Teacher;
import com.school.management.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    public org.springframework.data.domain.Page<Teacher> findPaginated(int pageNo, int pageSize, String sortField,
            String sortDirection) {
        org.springframework.data.domain.Sort sort = sortDirection
                .equalsIgnoreCase(org.springframework.data.domain.Sort.Direction.ASC.name())
                        ? org.springframework.data.domain.Sort.by(sortField).ascending()
                        : org.springframework.data.domain.Sort.by(sortField).descending();

        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(pageNo - 1,
                pageSize, sort);
        return teacherRepository.findAll(pageable);
    }
}