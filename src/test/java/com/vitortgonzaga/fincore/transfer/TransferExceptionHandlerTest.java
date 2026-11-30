package com.vitortgonzaga.fincore.transfer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TransferExceptionHandlerTest.FakeController.class)
@Import({TransferExceptionHandler.class, TransferExceptionHandlerTest.FakeController.class})
public class TransferExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @RestController
    static class FakeController {
        @GetMapping("/test/invalid-transfer")
        void boom() { throw new InvalidTransferException("Amount must be bigger than zero"); }
    }

    @Test
    void shouldReturn422ForInvalidTransfer() throws Exception {
        mockMvc.perform(get("/test/invalid-transfer").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.title").value("Invalid Transfer"))
                .andExpect(jsonPath("$.type").value("/errors/invalid-transfer"))
                .andExpect(jsonPath("$.detail").value("Amount must be bigger than zero"));
    }
}