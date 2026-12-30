package com.wtn.agriculture.farmer.service;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.wtn.agriculture.farmer.api.FarmerProfileRequest;
import com.wtn.agriculture.farmer.api.FarmerProfileResponse;
import com.wtn.agriculture.farmer.model.FarmerProfile;
import com.wtn.agriculture.farmer.repository.FarmerProfileRepository;

@Service
public class FarmerProfileService {
    private final FarmerProfileRepository profiles;
    private final Clock clock;

    public FarmerProfileService(FarmerProfileRepository profiles, Clock clock) {
        this.profiles = profiles;
        this.clock = clock;
    }

    @Transactional
    public FarmerProfileResponse create(Long userId, FarmerProfileRequest request) {
        if (profiles.existsByUserId(userId)) throw new FarmerProfileAlreadyExistsException();
        Instant now = Instant.now(clock);
        return FarmerProfileResponse.from(profiles.saveAndFlush(new FarmerProfile(userId, request.farmName(), request.location(),
                request.address(), request.contact(), request.description(), now)));
    }

    @Transactional(readOnly = true)
    public FarmerProfileResponse getMine(Long userId) {
        return FarmerProfileResponse.from(profiles.findByUserId(userId).orElseThrow(FarmerProfileNotFoundException::new));
    }

    @Transactional(readOnly = true)
    public FarmerProfileResponse get(Long id) {
        return FarmerProfileResponse.from(profiles.findById(id).orElseThrow(FarmerProfileNotFoundException::new));
    }

    @Transactional(readOnly = true)
    public List<FarmerProfileResponse> list() {
        return profiles.findAll().stream().map(FarmerProfileResponse::from).toList();
    }

    @Transactional
    public FarmerProfileResponse update(Long id, FarmerProfileRequest request) {
        FarmerProfile profile = profiles.findById(id).orElseThrow(FarmerProfileNotFoundException::new);
        profile.update(request.farmName(), request.location(), request.address(), request.contact(), request.description(), Instant.now(clock));
        return FarmerProfileResponse.from(profile);
    }

    @Transactional
    public void delete(Long id) {
        if (!profiles.existsById(id)) throw new FarmerProfileNotFoundException();
        profiles.deleteById(id);
    }
}
