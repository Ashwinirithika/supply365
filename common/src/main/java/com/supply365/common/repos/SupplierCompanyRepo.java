package com.supply365.common.repos;

import com.supply365.common.models.SupplierCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SupplierCompanyRepo extends JpaRepository<SupplierCompany, UUID> {
}
