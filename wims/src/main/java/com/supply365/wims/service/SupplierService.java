package com.supply365.wims.service;

import com.supply365.common.models.Activity;
import com.supply365.common.models.Employee;
import com.supply365.common.models.Role;
import com.supply365.common.models.SupplierCompany;
import com.supply365.common.repos.ActivityRepo;
import com.supply365.common.repos.SupplierCompanyRepo;
import com.supply365.wims.dtos.requests.SupplierCompanyRegistrationRequest;
import com.supply365.wims.transformers.SystemTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class SupplierService {

    private SupplierCompanyRepo supplierCompanyRepo;
    private ActivityRepo activityRepo;

    @Autowired
    public SupplierService(SupplierCompanyRepo supplierCompanyRepo,
                           ActivityRepo activityRepo){
        this.supplierCompanyRepo = supplierCompanyRepo;
        this.activityRepo = activityRepo;
    }

    public SupplierCompany saveOrUpdate(SupplierCompany supplierCompany, String action, String performer){
       Activity activity = new Activity();
       activity.setAction(action);
       activity.setUserEmail(performer);
       activity.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
       activity.setUpdatedAt(LocalDateTime.now(ZoneOffset.UTC));
       activity.setCreatedBy(performer);
       activity.setUpdatedBy(performer);
       activity = activityRepo.save(activity);
       supplierCompany.getActivities().add(activity);
        supplierCompany = this.supplierCompanyRepo.save(supplierCompany);
        return  supplierCompany;
    }

    public SupplierCompany registerSupplerCompany(SupplierCompanyRegistrationRequest supplierCompanyRegistrationRequest) {
        // 1. Map DTO to model
        SupplierCompany supplierCompany = SystemTransformer.transformRegistrationDtoToSupplierCompany(supplierCompanyRegistrationRequest);

        supplierCompany = this.saveOrUpdate(supplierCompany, "CREATE", "SYSTEM");

        return  supplierCompany;




    }


}
