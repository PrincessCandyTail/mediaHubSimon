package ch.bbw.mediahub.service;

import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.ProfileStatus;
import ch.bbw.mediahub.entity.UserProfile;
import ch.bbw.mediahub.exceptions.InvalidProfileStateException;
import ch.bbw.mediahub.exceptions.ProfileNotFoundException;
import ch.bbw.mediahub.repository.AccountRepository;
import ch.bbw.mediahub.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserProfileService {
    private final AccountRepository accountRepository;
    private final UserProfileRepository userProfileRepository;

    @Autowired
    public UserProfileService(AccountRepository accountRepository, UserProfileRepository userProfileRepository) {
        this.accountRepository = accountRepository;
        this.userProfileRepository = userProfileRepository;
    }

    public UserProfile getOwnProfile(String username) {
        return accountRepository.findAccountByUsername(username)
                .map(Account::getUserProfile)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));
    }

    public UserProfile updateOwnProfile(String username, UserProfile request) {
        Account account = accountRepository.findAccountByUsername(username)
                .orElse(null);
        if (account == null) {
            throw new ProfileNotFoundException("Profile not found");
        }
        Long userProfileId = account.getUserProfile().getId();
        return userProfileRepository.save(new UserProfile(
                userProfileId,
                request.getFirstName(),
                request.getLastName(),
                request.getAddress(),
                request.getProfileImgUrl(),
                request.getProfileStatus()
        ));
    }

    public UserProfile updateOwnProfile(Long profileId, UserProfile request) {
        Account account = accountRepository.findById(profileId)
                .orElse(null);
        if (account == null) {
            throw new ProfileNotFoundException("Profile not found");
        }
        Long userProfileId = account.getUserProfile().getId();
        return userProfileRepository.save(new UserProfile(
                userProfileId,
                request.getFirstName(),
                request.getLastName(),
                request.getAddress(),
                request.getProfileImgUrl(),
                request.getProfileStatus()
        ));
    }

    public UserProfile setProfileStatus(Long profileId, ProfileStatus status) {
        UserProfile profile = userProfileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));

        if (status == profile.getProfileStatus()) {
            throw new InvalidProfileStateException("Profile status is already set to the requested value");
        } else if (status == ProfileStatus.UNVERIFIED && profile.getProfileStatus() == ProfileStatus.VERIFIED) {
            throw new InvalidProfileStateException("Profile can not be unlocked in a verified state");
        }

        profile.setProfileStatus(status);

        return userProfileRepository.save(profile);
    }
}