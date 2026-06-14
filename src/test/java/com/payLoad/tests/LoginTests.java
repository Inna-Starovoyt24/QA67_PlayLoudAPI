package com.payLoad.tests;

import com.payLoad.core.TestBase;
import com.playLoad.dto.login.LoginRequestDto;
import com.playLoad.dto.login.LoginResponseDto;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class LoginTests extends TestBase {

    LoginRequestDto requestDto = LoginRequestDto.of(EMAIL, PASSWORD);

    @Test
    public void loginSuccessTest() {
        LoginResponseDto loginResponseDto = given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .statusCode(201)
                .extract().response().as(LoginResponseDto.class);

        System.out.println(loginResponseDto.accessToken());

        // eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VySWQiOjIyMCwiaWF0IjoxNzgwMDcxMzI1LCJleHAiOjE3ODAwNzI1MjV9.k_VKeXnK-B4DVnjwuG7AxVEQs1EevrGI9VN3Ed5J6Bg
    }

}
