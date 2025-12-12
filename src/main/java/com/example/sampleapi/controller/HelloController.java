package com.example.sampleapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Hello API", description = "샘플 Hello API")
public class HelloController {

    @GetMapping("/hello")
    @Operation(summary = "Hello 메시지 반환", description = "이름을 받아 Hello 메시지를 반환합니다.")
    public String hello(
            @Parameter(description = "인사할 이름", example = "Spring")
            @RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/health")
    @Operation(summary = "헬스 체크", description = "서버 상태를 확인합니다.")
    public String health() {
        return "OK";
    }
}
