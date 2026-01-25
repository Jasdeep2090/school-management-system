package com.school.management.service;

import com.school.management.entity.Student;
import com.school.management.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    public void testGetAllStudents() {
        Student s1 = new Student();
        s1.setFirstName("John");
        Student s2 = new Student();
        s2.setFirstName("Jane");

        when(studentRepository.findAll()).thenReturn(Arrays.asList(s1, s2));

        List<Student> students = studentService.getAllStudents();

        assertEquals(2, students.size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    public void testGetStudentById() {
        Student s1 = new Student();
        s1.setId(1L);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(s1));

        Optional<Student> found = studentService.getStudentById(1L);

        assertTrue(found.isPresent());
        assertEquals(1L, found.get().getId());
    }

    @Test
    public void testSaveStudent() {
        Student s1 = new Student();
        s1.setFirstName("John");
        when(studentRepository.save(any(Student.class))).thenReturn(s1);

        Student saved = studentService.saveStudent(s1);

        assertEquals("John", saved.getFirstName());
        verify(studentRepository, times(1)).save(s1);
    }

    @Test
    public void testDeleteStudent() {
        doNothing().when(studentRepository).deleteById(1L);

        studentService.deleteStudent(1L);

        verify(studentRepository, times(1)).deleteById(1L);
    }

    @Test
    public void testFindPaginated() {
        int pageNo = 1;
        int pageSize = 5;
        String sortField = "lastName";
        String sortDir = "asc";

        Student s1 = new Student();
        Page<Student> page = new PageImpl<>(Arrays.asList(s1));

        Sort sort = Sort.by(sortField).ascending();
        PageRequest pageable = PageRequest.of(pageNo - 1, pageSize, sort);

        when(studentRepository.findAll(pageable)).thenReturn(page);

        Page<Student> result = studentService.findPaginated(pageNo, pageSize, sortField, sortDir);

        assertEquals(1, result.getTotalElements());
        verify(studentRepository, times(1)).findAll(pageable);
    }
}
