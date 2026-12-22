package org.finalproject.dirblasa.service.impl;

import lombok.RequiredArgsConstructor;
import org.finalproject.dirblasa.dto.request.ListingRequest;
import org.finalproject.dirblasa.dto.response.ListingResponse;
import org.finalproject.dirblasa.entity.Listing;
import org.finalproject.dirblasa.entity.User;
import org.finalproject.dirblasa.enums.ListingStatus;
import org.finalproject.dirblasa.exception.AccessDeniedException;
import org.finalproject.dirblasa.mapper.ListingMapper;
import org.finalproject.dirblasa.repository.ListingRepository;
import org.finalproject.dirblasa.repository.UserRepository;
import org.finalproject.dirblasa.service.ListingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ListingServiceImpl implements ListingService {
    private final ListingRepository listingRepository;
    private final UserRepository userRepository;
    private final ListingMapper listingMapper;

    @Override
    public ListingResponse create(String email, ListingRequest request) {
        User owner = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Listing listing = new Listing();
        listingMapper.updateListing(request, listing);

        listing.setOwner(owner);
        listing.setStatus(ListingStatus.DRAFT);

        return toPublicResponse(listingRepository.save(listing));
    }

    @Override
    public ListingResponse update(
            Long id, String email, ListingRequest request
    ) {
        Listing listing = findById(id);
        checkOwner(listing, email);

        listingMapper.updateListing(request, listing);

        return toPublicResponse(listingRepository.save(listing));
    }

    @Transactional(readOnly = true)
    @Override
    public ListingResponse getById(Long id) {
        return toPublicResponse(findById(id));
    }

    @Override
    public ListingResponse publish(Long id, String email) {
        Listing listing = findById(id);
        checkOwner(listing, email);

        if (listing.getRooms() == null || listing.getRooms().isEmpty()) {
            throw new IllegalStateException(
                    "Add at least one room before publishing"
            );
        }

        listing.setStatus(ListingStatus.PUBLISHED);
        return toPublicResponse(listingRepository.save(listing));
    }

    private Listing findById(Long id) {
        return listingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Listing not found"));
    }

    private void checkOwner(Listing listing, String email) {
        if (!listing.getOwner().getEmail().equals(email)) {
            throw new AccessDeniedException("You do not own this listing");
        }
    }

    private ListingResponse toPublicResponse(Listing listing) {
        ListingResponse response = listingMapper.toResponse(listing);

        // Exact address is only visible when the listing's
        // location visibility allows it.
        String publicAddress =
                listing.getLocationVisibility() != null
                        && listing.getLocationVisibility().name().equals("APPROXIMATE")
                        ? listing.getNeighborhood() + ", " + listing.getCity()
                        : null;

        return new ListingResponse(
                response.id(),
                response.title(),
                response.description(),
                response.housingType(),
                response.city(),
                response.neighborhood(),
                publicAddress,
                response.latitude(),
                response.longitude(),
                response.locationVisibility(),
                response.monthlyPrice(),
                response.charges(),
                response.availableFrom(),
                response.genderPreference(),
                response.amenities(),
                response.status(),
                response.owner(),
                response.rooms(),
                response.photos(),
                response.createdAt(),
                response.updatedAt()
        );
    }
}
