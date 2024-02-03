package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Activity;
import org.springframework.stereotype.Repository;

@Repository
public class ActivityRepository extends AbstractRepository<Activity> {
    public ActivityRepository(DataStore store) {
        super(store, "activities", Activity.class);
    }
}
