
package com.campus.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.campus.dto.ProfileDto;
import com.campus.entity.Profile;
import com.campus.entity.User;
import com.campus.exception.AppException;
import com.campus.repo.ProfileRepo;
import com.campus.repo.UserRepo;
import com.campus.request.ProfileRequest;
import com.campus.service.ImageService;
import com.campus.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo prepo;

    @Autowired
    private UserRepo urepo;
    
    @Autowired
    private ImageService imageService;

    private final ModelMapper Mapper;

    public ProfileServiceImpl(ModelMapper Mapper) {
        this.Mapper = Mapper;
    }

    @Override
    public ProfileDto createProfile(Integer userId, ProfileRequest req) {

        User user = urepo.findById(userId)
                .orElseThrow(() -> new AppException(
                        "User not found", HttpStatus.NOT_FOUND));

        if (prepo.findByUser_UserId(userId).isPresent()) {
            throw new AppException(
                    "Profile already exists", HttpStatus.CONFLICT);
        }

        Profile profile = new Profile();
        profile.setPhoneNumber(req.getPhoneNumber());
        profile.setAddress(req.getAddress());
        
        if (req.getProfileImage() != null && !req.getProfileImage().isEmpty()) {
        	String imageUrl=imageService.uploadImage(req.getProfileImage());
            
            profile.setProfileImage(imageUrl);
        }

        profile.setUser(user);
        user.setProfile(profile);

        profile = prepo.save(profile);

        ProfileDto dto = Mapper.map(profile, ProfileDto.class);
        dto.setUserId(user.getUserId());
        dto.setRole(profile.getUser().getRole());
        dto.setEmail(profile.getUser().getEmail());
        dto.setFullName(profile.getUser().getFullName());

        return dto;
    }

    @Override
    public ProfileDto getProfileByUserId(Integer userId) {

        Profile profile = prepo.findByUser_UserId(userId)
                .orElseThrow(() -> new AppException(
                        "Profile not found", HttpStatus.NOT_FOUND));

        ProfileDto dto = Mapper.map(profile, ProfileDto.class);
        dto.setUserId(profile.getUser().getUserId());
        dto.setRole(profile.getUser().getRole());
        dto.setEmail(profile.getUser().getEmail());
        dto.setFullName(profile.getUser().getFullName());

        return dto;
    }

    @Override
    public ProfileDto updateProfile(Integer userId, ProfileRequest req) {

        Profile profile = prepo.findByUser_UserId(userId)
                .orElseThrow(() -> new AppException(
                        "Profile not found", HttpStatus.NOT_FOUND));

        if (req.getPhoneNumber() != null && !req.getPhoneNumber().isBlank()) {
            profile.setPhoneNumber(req.getPhoneNumber());
        }

        if (req.getAddress() != null && !req.getAddress().isBlank()) {
            profile.setAddress(req.getAddress());
        }

        if (req.getProfileImage() != null && !req.getProfileImage().isEmpty()) {
            
            String imageUrl=imageService.uploadImage(req.getProfileImage());
            profile.setProfileImage(imageUrl);
        }

        profile = prepo.save(profile);

        ProfileDto dto = Mapper.map(profile, ProfileDto.class);
        dto.setUserId(profile.getUser().getUserId());
        dto.setRole(profile.getUser().getRole());
        dto.setEmail(profile.getUser().getEmail());
        dto.setFullName(profile.getUser().getFullName());

        return dto;
    }

    @Override
    public void deleteProfile(Integer userId) {

        Profile profile = prepo.findByUser_UserId(userId)
                .orElseThrow(() -> new AppException(
                        "Profile not found", HttpStatus.NOT_FOUND));

        prepo.delete(profile);
    }
}
