package com.example.courseregistration_trankimhuong;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CourseSearchTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void searchByCourseNameReturnsMatchingCourses() throws Exception {
        mockMvc.perform(get("/courses").param("keyword", "java"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Lap trinh Java")))
                .andExpect(content().string(not(containsString("Kinh te vi mo"))));
    }
}

