package org.server;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "client", url = "localhost:8080")
public interface HttpHandler {
    @PostMapping("/api/v1/hash")
    HashCodeDto getHashCode(@RequestBody UserDto userDto);
}
