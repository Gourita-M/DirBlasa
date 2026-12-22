package org.finalproject.dirblasa.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.finalproject.dirblasa.dto.request.ListingRequest;
import org.finalproject.dirblasa.dto.response.ListingResponse;
import org.finalproject.dirblasa.service.ListingService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/listings")
@RequiredArgsConstructor
public class ListingController {

    private final ListingService listingService;

    @PostMapping
    public ListingResponse create(
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody ListingRequest request
    ) {
        return listingService.create(user.getUsername(), request);
    }

    @GetMapping("/{id}")
    public ListingResponse getById(@PathVariable Long id) {
        return listingService.getById(id);
    }

    @PutMapping("/{id}")
    public ListingResponse update(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody ListingRequest request
    ) {
        return listingService.update(id, user.getUsername(), request);
    }

    @PostMapping("/{id}/publish")
    public ListingResponse publish(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails user
    ) {
        return listingService.publish(id, user.getUsername());
    }
}
