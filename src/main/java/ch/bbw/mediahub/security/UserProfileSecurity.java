package ch.bbw.mediahub.security;

import ch.bbw.mediahub.entity.Account;
import ch.bbw.mediahub.entity.UserProfile;
import ch.bbw.mediahub.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("userProfileSecurity")
public class UserProfileSecurity {
    private final AccountRepository accountRepository;

    @Autowired
    public UserProfileSecurity(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public boolean isOwner(Authentication authentication, Long profileId) {
        if (authentication == null || profileId == null) {
            return false;
        }
        return accountRepository.findAccountByUsername(authentication.getName())
                .map(Account::getUserProfile)
                .map(UserProfile::getId)
                .map(profileId::equals)
                .orElse(false);
    }
}
