package be.kdg.votify.service.contracts;
import be.kdg.votify.domain.user.User;

import java.util.List;

public interface UserService {
    User getUserByUserName(String username);

    User getFacilitatorByUserName(String username);
    User getUserByID(Long userId);

    void updatePassword(Long userId, String password);

    List<User> getFacilitatorsByOrganization(Long organizationId);

    void deleteFacilitator(Long organizationId, String username);
}
