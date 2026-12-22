package org.finalproject.dirblasa.service;

import org.finalproject.dirblasa.dto.request.ListingRequest;
import org.finalproject.dirblasa.dto.response.ListingResponse;
import org.finalproject.dirblasa.entity.Listing;
import org.finalproject.dirblasa.entity.User;
import org.finalproject.dirblasa.enums.ListingStatus;
import org.springframework.transaction.annotation.Transactional;

public interface ListingService {

    ListingResponse create(String email, ListingRequest request);
    ListingResponse update(
            Long id, String email, ListingRequest request
    );
    ListingResponse getById(Long id);
    ListingResponse publish(Long id, String email);
}
