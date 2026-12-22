package org.finalproject.dirblasa.repository;

import org.finalproject.dirblasa.entity.Listing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListingRepository extends JpaRepository<Listing, Long> {
}
