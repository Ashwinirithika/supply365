package com.supply365.common.services;

import com.supply365.common.models.Activity;
import com.supply365.common.repos.ActivityRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class ActivityService {
    private ActivityRepo activityRepo;

    public ActivityService(ActivityRepo activityRepo){
        this.activityRepo = activityRepo;
    }

    public Activity createActivity(String performer, String action){
        Activity activity = new Activity();
        activity.setAction(action);
        activity.setUserEmail(performer);
        activity.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC));
        activity.setUpdatedAt(LocalDateTime.now(ZoneOffset.UTC));
        activity.setCreatedBy(performer);
        activity.setUpdatedBy(performer);
        return activityRepo.save(activity);
    }

}
