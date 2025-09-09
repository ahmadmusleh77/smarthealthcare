package com.example.smarthealthcare.controller;

import com.example.smarthealthcare.dto.DoctorDtos.CreateDoctorRequest;
import com.example.smarthealthcare.model.Doctor;
import com.example.smarthealthcare.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class DoctorControllerTest {

    @Test
    void createDoctorRequiresBody() throws Exception {
        DoctorService svc = Mockito.mock(DoctorService.class);
        DoctorController controller = new DoctorController(svc);
        MockMvc mvc = MockMvcBuilders.standaloneSetup(controller).build();

        mvc.perform(post("/api/doctors").contentType(MediaType.APPLICATION_JSON).content("{}"))
           .andExpect(status().is4xxClientError());
    }
}
