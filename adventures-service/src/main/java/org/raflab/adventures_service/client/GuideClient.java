package org.raflab.adventures_service.client;

import org.raflab.adventures_service.dto.external.GuideDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name = "guides-service", url = "http://localhost:8086/api/guides")
public interface GuideClient {

    @GetMapping("/{id}")
    GuideDTO getGuideById(@PathVariable("id") Long id);

    @GetMapping
    List<GuideDTO> getAllGuides();

    @GetMapping("/top-rated")
    List<GuideDTO> getTopRatedGuides(@RequestParam("minRating") Double minRating);
}