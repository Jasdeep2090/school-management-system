package com.school.management.controller;

import com.school.management.entity.Student;
import com.school.management.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Test
    public void testGetAllStudents() throws Exception {
        // Since getAllStudents redirects/forwards to findPaginated, we test the effect
        Student s1 = new Student();
        Page<Student> page = new PageImpl<>(Arrays.asList(s1));

        given(studentService.findPaginated(1, 5, "lastName", "asc")).willReturn(page);

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/list"));
    }

    @Test
    public void testFindPaginated() throws Exception {
        int pageNo = 1;
        Student s1 = new Student();
        Page<Student> page = new PageImpl<>(Arrays.asList(s1));

        given(studentService.findPaginated(1, 5, "lastName", "asc")).willReturn(page);

        mockMvc.perform(get("/students/page/1?sortField=lastName&sortDir=asc"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/list"))
                .andExpect(model().attributeExists("students"))
                .andExpect(model().attribute("currentPage", 1))
                .andExpect(model().attribute("sortField", "lastName"))
                .andExpect(model().attribute("sortDir", "asc"));
    }

    @Test
    public void testCreateStudentForm() throws Exception {
        mockMvc.perform(get("/students/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/form"))
                .andExpect(model().attributeExists("student"));
    }

    @Test
    public void testSaveStudent() throws Exception {
        Student s1 = new Student();
        s1.setId(1L);
        given(studentService.saveStudent(any(Student.class))).willReturn(s1);

        mockMvc.perform(post("/students")
                .flashAttr("student", s1))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));
    }

    @Test
    public void testEditStudentForm() throws Exception {
        Student s1 = new Student();
        s1.setId(1L);
        given(studentService.getStudentById(1L)).willReturn(Optional.of(s1));

        mockMvc.perform(get("/students/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/form"))
                .andExpect(model().attributeExists("student"));
    }

    @Test
    public void testDeleteStudent() throws Exception {
        doNothing().when(studentService).deleteStudent(1L);

        mockMvc.perform(get("/students/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));
    }
}
