
package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

    @Autowired
    private ProfileRepository profileRepository;

    @PostMapping
    public Profile createProfile(@RequestBody Profile profile) {
        return profileRepository.save(profile);
    }

    @GetMapping
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    @GetMapping("/{id}")
    public Profile getProfileById(@PathVariable Long id) {
        return profileRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Profile updateProfile(@PathVariable Long id,
                                 @RequestBody Profile newProfile) {

        Profile profile = profileRepository.findById(id).orElse(null);

        if (profile != null) {
            profile.setName(newProfile.getName());
            profile.setEmail(newProfile.getEmail());
            profile.setSkills(newProfile.getSkills());
            profile.setResume(newProfile.getResume());

            return profileRepository.save(profile);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable Long id) {

        if (profileRepository.existsById(id)) {
            profileRepository.deleteById(id);
            return "Profile deleted successfully";
        }

        return "Profile not found";
    }
}
