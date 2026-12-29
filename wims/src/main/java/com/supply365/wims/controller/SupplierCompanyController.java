package com.supply365.wims.controller;

import com.supply365.common.models.SupplierCompany;
import com.supply365.wims.dtos.requests.SupplierCompanyRegistrationRequest;
import com.supply365.wims.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/wims/supplier")
public class SupplierCompanyController {

    private SupplierService supplierService;

    @Autowired
    public SupplierCompanyController(SupplierService supplierService){
        this.supplierService = supplierService;
    }

    /**
     * This endpoint will create new supplier company in the system + company admin and admin will receive email with the credentials.
     * @return
     */
    //ToDo -> Companies will submit there logo Images also with the request and we need to write that logic as well which will submit image to ImageKit and imageKit URL we will add it in supplier company model mapping.
    @PostMapping("/register-company")
    public ResponseEntity registerSupplierCompany(
            @RequestBody SupplierCompanyRegistrationRequest supplierCompanyRegistrationRequest
    ){
        // We need to call service from here such that we can create supplier company and the admin
        SupplierCompany supplierCompany = this.supplierService.registerSupplerCompany(supplierCompanyRegistrationRequest);
        return new ResponseEntity(supplierCompany, HttpStatus.CREATED);
    }

}
