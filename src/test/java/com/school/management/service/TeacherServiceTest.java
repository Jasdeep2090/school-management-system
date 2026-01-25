package com.school.management.service;

import com.school.management.entity.Teacher;
import com.school.management.repository.TeacherRepository;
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
public class TeacherServiceTest {

    @Mock
    private TeacherRepository teacherRepository;

    @InjectMocks
    private TeacherService teacherService;

    @Test
    public void testGetAllTeachers() {
        Teacher t1 = new Teacher();
        t1.setFirstName("Mr. Smith");
        Teacher t2 = new Teacher();
        t2.setFirstName("Mrs. Johnson");

        when(teacherRepository.findAll()).thenReturn(Arrays.asList(t1, t2));

        List<Teacher> teachers = teacherService.getAllTeachers();

        assertEquals(2, teachers.size());
        verify(teacherRepository, times(1)).findAll();
    }

    @Test
    public void testGetTeacherById() {
        Teacher t1 = new Teacher();
        t1.setId(1L);
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(t1));

        Optional<Teacher> found = teacherService.getTeacherById(1L);

        assertTrue(found.isPresent());
        assertEquals(1L, found.get().getId());
    }

    @Test
    public void testSaveTeacher() {
        Teacher t1 = new Teacher();
        t1.setFirstName("Mr. Smith");
        when(teacherRepository.save(any(Teacher.class))).thenReturn(t1);

        Teacher saved = teacherService.saveTeacher(t1);

        assertEquals("Mr. Smith", saved.getFirstName());
        verify(teacherRepository, times(1)).save(t1);
    }

    @Test
    public void testDeleteTeacher() {
        doNothing().when(teacherRepository).deleteById(1L);

        teacherService.deleteTeacher(1L);

        verify(teacherRepository, times(1)).deleteById(1L);
    }

    @Test
    public void testFindPaginated() {
        int pageNo = 1;
        int pageSize = 5;
        String sortField = "lastName";
        String sortDir = "asc";

        Teacher t1 = new Teacher();
        Page<Teacher> page = new PageImpl<>(Arrays.asList(t1));

        Sort sort = Sort.by(sortField).ascending();
        PageRequest pageable = PageRequest.of(pageNo - 1, pageSize, sort);

        when(teacherRepository.findAll(pageable)).thenReturn(page);

        Page<Teacher> result = teacherService.findPaginated(pageNo, pageSize, sortField, sortDir);

        assertEquals(1, result.getTotalElements());
        verify(teacherRepository, times(1)).findAll(pageable);
    }
}
