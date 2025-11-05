package uaemex.fi.isii.monotitic.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LoginController.class)
class LoginControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LoginController loginController;

    @Test
    void handleLogin_validateSuccessCredentials_test01() throws Exception {
            mockMvc.perform(post("/login")
                    .param("username", "admin")
                    .param("password", "password"))
                    .andExpect(status().isOk());
    }

    @Test
    void handleLogin_validateUnsuccessCredentials_test01() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "erronea")
                        .param("password", "erronea"))
                .andExpect(status().isOk())
                //Como validar que venga en ese 200 el mensaje de error? Tarea 1.
    }

    @Test
    void handleLogin_nonParams_test01() throws Exception {
        mockMvc.perform(post("/login"))
                .andExpect(status().isBadRequest());
    }
}