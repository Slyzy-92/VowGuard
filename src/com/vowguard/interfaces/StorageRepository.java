package com.vowguard.interfaces;

import com.vowguard.model.IncidentEntry;
import com.vowguard.model.UserProfile;
import java.util.List;

public interface StorageRepository {
    void saveProfile(UserProfile profile) throws Exception;
    void saveIncident(UserProfile user, IncidentEntry entry) throws Exception;
    List<IncidentEntry> loadIncidents(UserProfile user) throws Exception;
}