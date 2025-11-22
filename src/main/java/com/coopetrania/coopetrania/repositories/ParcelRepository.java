package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParcelRepository extends JpaRepository<Parcel, Long> {
}
