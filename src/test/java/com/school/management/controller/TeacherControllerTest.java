package com.school.management.controller;

import com.school.management.entity.Teacher;
import com.school.management.service.TeacherService;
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

@WebMvcTest(TeacherController.class)
public class TeacherControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TeacherService teacherService;

    @Test
    public void testGetAllTeachers() throws Exception {
        // Since getAllTeachers redirects/forwards to findPaginated, we test the effect
        Teacher t1 = new Teacher();
        Page<Teacher> page = new PageImpl<>(Arrays.asList(t1));

        given(teacherService.findPaginated(1, 5, "lastName", "asc")).willReturn(page);

        mockMvc.perform(get("/teachers"))
                .andExpect(status().isOk())
                .andExpect(view().name("teachers/list"));
    }

    @Test
    public void testFindPaginated() throws Exception {
        int pageNo = 1;
        Teacher t1 = new Teacher();
        Page<Teacher> page = new PageImpl<>(Arrays.asList(t1));

        given(teacherService.findPaginated(1, 5, "lastName", "asc")).willReturn(page);

        mockMvc.perform(get("/teachers/page/1?sortField=lastName&sortDir=asc"))
                .andExpect(status().isOk())
                .andExpect(view().name("teachers/list"))
                .andExpect(model().attributeExists("teachers"))
                .andExpect(model().attribute("currentPage", 1))
                .andExpect(model().attribute("sortField", "lastName"))
                .andExpect(model().attribute("sortDir", "asc"));
    }

    @Test
    public void testCreateTeacherForm() throws Exception {
        mockMvc.perform(get("/teachers/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("teachers/form"))
                .andExpect(model().attributeExists("teacher"));
    }

    @Test
    public void testSaveTeacher() throws Exception {
        Teacher t1 = new Teacher();
        t1.setId(1L);
        given(teacherService.saveTeacher(any(Teacher.class))).willReturn(t1);

        mockMvc.perform(post("/teachers")
                .flashAttr("teacher", t1))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teachers"));
    }

    @Test
    public void testEditTeacherForm() throws Exception {
        Teacher t1 = new Teacher();
        t1.setId(1L);
        given(teacherService.getTeacherById(1L)).willReturn(Optional.of(t1));

        mockMvc.perform(get("/teachers/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("teachers/form"))
                .andExpect(model().attributeExists("teacher"));
    }

    @Test
    public void testDeleteTeacher() throws Exception {
        doNothing().when(teacherService).deleteTeacher(1L);

        mockMvc.perform(get("/teachers/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teachers"));
    }
}
