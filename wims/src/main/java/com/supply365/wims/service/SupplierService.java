package com.supply365.wims.service;

import com.supply365.common.models.Activity;
import com.supply365.common.models.Employee;
import com.supply365.common.models.Role;
import com.supply365.common.models.SupplierCompany;
import com.supply365.common.repos.ActivityRepo;
import com.supply365.common.repos.EmployeeRepo;
import com.supply365.common.repos.SupplierCompanyRepo;
import com.supply365.common.services.ActivityService;
import com.supply365.common.services.RoleService;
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
    private RoleService roleService;
    private ActivityService activityService;
    private EmployeeRepo employeeRepo;



    @Autowired
    public SupplierService(SupplierCompanyRepo supplierCompanyRepo,
                           ActivityRepo activityRepo,
                           RoleService roleService,
                           ActivityService activityService,
                           EmployeeRepo employeeRepo){
        this.supplierCompanyRepo = supplierCompanyRepo;
        this.activityRepo = activityRepo;
        this.roleService = roleService;
        this.activityService = activityService;
        this.employeeRepo = employeeRepo;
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

        Employee admin = this.createAdminEmployeeForSupplier(supplierCompany);
        return supplierCompany;

    }


        public Employee createAdminEmployeeForSupplier(SupplierCompany supplierCompany){
            Role adminRole = roleService.createAdminRoleForCompany(supplierCompany.getLegalName(), "SUPPLIER_COMPANY");
            Employee admin = SystemTransformer.transformCompanyToAdminEmployee(supplierCompany, adminRole);
            Activity activity = activityService.createActivity("SYSTEM", "CREATE");
            admin.getActivities().add(activity);
            return employeeRepo.save(admin);
        }





    }



