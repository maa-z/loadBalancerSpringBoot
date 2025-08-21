package com.example.loadBalancer.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DispatchPlanResponse {
    private List<VehiclePlanDTO> dispatchPlan;

    public DispatchPlanResponse(List<VehiclePlanDTO> dispatchPlan) {
        this.dispatchPlan = dispatchPlan;
    }

//    public List<VehiclePlanDTO> getDispatchPlan() {
//        return dispatchPlan;
//    }
//
//    public void setDispatchPlan(List<VehiclePlanDTO> dispatchPlan) {
//        this.dispatchPlan = dispatchPlan;
//    }
}

