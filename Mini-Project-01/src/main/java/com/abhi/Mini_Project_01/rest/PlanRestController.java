package com.abhi.Mini_Project_01.rest;

import com.abhi.Mini_Project_01.constants.AppConstants;
import com.abhi.Mini_Project_01.entity.Plan;
import com.abhi.Mini_Project_01.props.AppProperties;
import com.abhi.Mini_Project_01.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class PlanRestController {

    private Map<String, String> messages;

    private PlanService planService;

    public PlanRestController(PlanService planService, AppProperties appProperties) {
        this.planService= planService;
        this.messages= appProperties.getMessage();
    }

    @GetMapping("/categories")
    public ResponseEntity<Map<Integer,String>> planCategpries(){

        Map<Integer, String> categories = planService.getPlanCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @PostMapping("/plan")
    public ResponseEntity<String>  savePlan(@RequestBody Plan plan){

        String reponseMsg= AppConstants.EMPTY_STR;

        boolean isSaved = planService.savePlan(plan);

        if(isSaved){
            reponseMsg = messages.get(AppConstants.PLAN_SAVE_SUCC);
        }else{
            reponseMsg = messages.get(AppConstants.PLAN_SAVE_FAIL);
        }

        return new ResponseEntity<>(reponseMsg,HttpStatus.CREATED);
    }

    @GetMapping("/plans")
    public ResponseEntity<List<Plan>> plans(){
        List<Plan> allPlans = planService.getAllPlans();
        return new ResponseEntity<>(allPlans, HttpStatus.OK);
    }

    @GetMapping("/plan/{planId}")
    public ResponseEntity<Plan> editPlan(@PathVariable Integer planoId){
        Plan plan = planService.getPlanById(planoId);
        return new ResponseEntity<>(plan, HttpStatus.OK);
    }

    @PutMapping("/plan")
    public ResponseEntity<String> updatedPlan(Plan plan){
        boolean isUpdated = planService.updatedPlan(plan);

        String msg = AppConstants.EMPTY_STR;

        if (isUpdated){
            msg = messages.get(AppConstants.PLAN_UPDATE_SUCC);
        }else{
            msg = messages.get(AppConstants.PLAN_UPDATE_FAIL);
        }

        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @DeleteMapping("/plan/{planId}")
    public ResponseEntity<String> deletePlan(@PathVariable Integer planoId){
        boolean isDeleted = planService.deletePlanById(planoId);

        String msg = AppConstants.EMPTY_STR;

        if (isDeleted){
            msg = messages.get(AppConstants.PLAN_DELETE_SUCC);
        }else{
            msg = messages.get(AppConstants.PLAN_DELETE_FAIL);
        }

        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @PutMapping("/status-change")
    public ResponseEntity<String> statusChange(@PathVariable Integer planId,@PathVariable String status){

        boolean isStatusChanged = planService.planStatusChange(planId, status);

        String msg = AppConstants.EMPTY_STR;

        if (isStatusChanged){
            msg = messages.get(AppConstants.PLAN_STATUS_CHANGE_SUCC);
        }else{
            msg = messages.get(AppConstants.PLAN_STATUS_CHANGE_FAIL);
        }

        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
}
