package com.supply365.common.services;

import com.supply365.common.models.Activity;
import com.supply365.common.models.Operation;
import com.supply365.common.models.Role;
import com.supply365.common.repos.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@Service
public class RoleService {
    private OperationService operationService;
    private ActivityService activityService;
    private RoleRepo roleRepo;

    @Autowired
    public RoleService(OperationService operationService,
                       ActivityService activityService,
                       RoleRepo roleRepo){
        this.operationService = operationService;
        this.activityService = activityService;
        this.roleRepo = roleRepo;
    }

    public Role saveOrUpdate(Role role, String performer, String action){
        Activity activity =  activityService.createActivity(performer, action);
        role.getActivities().add(activity);
        return this.roleRepo.save(role);
    }

    /**
     * Purpose of this function is to create admin role for the company on the basis of the company type example - ProcurementCompany, SupplierCompany, InternalCompany
     * @return
     */
    public Role createAdminRoleForCompany(String companyName, String companyType){
        // Prereq for the creation of the role is we need operations that role can perform
        // That means what all permissions that role has
        List<Operation> operationList = operationService.fetchAdminOperationsByCompanyType(companyType);
        Role role = new Role();
        role.setPermissions(operationList);
        role.setRoleName(companyName + "_" + "Admin");
        role.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
        role.setUpdatedAt(LocalDateTime.now(ZoneOffset.UTC));
        role.setActivities(new ArrayList<>());
        role.setUpdatedBy("SYSTEM");
        role.setUpdatedBy("SYSTEM");
        return this.saveOrUpdate(role, "SYSTEM", "CREATE");
    }


}
