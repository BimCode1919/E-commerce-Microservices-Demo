package org.overcode250204.identityservice.httpclient;

import org.overcode250204.identityservice.base.BaseResponse;
import org.overcode250204.identityservice.dtos.UserProfileDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "user-service")
public interface ProfileClient {

    @PostMapping(value = "/users/")
    BaseResponse<UserProfileDTO> createUserProfile(@RequestBody UserProfileDTO request);
}
