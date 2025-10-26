package com.app.controller;

import com.app.dtos.ApiResponseDto;
import com.app.dtos.MailRequestDto;
import com.app.services.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/send")
    ResponseEntity<ApiResponseDto<?>> sendEmail(@RequestBody MailRequestDto requestDto) {
        log.info("Sending email to {}", requestDto.getTo() );
        return notificationService.sendEmail(requestDto);
    }

}
