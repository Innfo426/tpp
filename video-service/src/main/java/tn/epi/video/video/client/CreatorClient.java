package tn.epi.video.video.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "creator-service")
public interface CreatorClient {

    @GetMapping("/creators/{id}/exists")
    Boolean exists(@PathVariable("id") Long id);
}
