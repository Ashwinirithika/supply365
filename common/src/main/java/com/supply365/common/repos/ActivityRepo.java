package com.supply365.common.repos;

import com.supply365.common.models.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ActivityRepo extends JpaRepository<Activity, UUID> {
}
