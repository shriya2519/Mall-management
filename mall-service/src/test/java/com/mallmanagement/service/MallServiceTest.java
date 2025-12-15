package com.mallmanagement.service;

import com.mallmanagement.model.Notice;
import com.mallmanagement.repository.MallRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

public class MallServiceTest {

    @Test
    void testPublishNotice() {

        // Mock repository
        MallRepository mockRepo = Mockito.mock(MallRepository.class);

        // Inject mock into service
        MallService service = new MallService(mockRepo);

        // Create a sample notice
        Notice notice = new Notice();
        notice.setTitle("Test Event");
        notice.setDescription("Sample Description");
        notice.setStartDate(LocalDate.of(2025, 12, 15));
        notice.setEndDate(LocalDate.of(2025, 12, 31));

        // Mock repository behavior
        Mockito.when(mockRepo.saveNotice(notice)).thenReturn(1);

        // Call service method
        String result = service.publishNotice(notice);

        // Validate the result
        assertEquals("Notice published successfully!", result);
    }
}
