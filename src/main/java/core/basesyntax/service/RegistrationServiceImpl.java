package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exceptions.ValidationException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {
    private final StorageDao storageDao = new StorageDaoImpl();

    @Override
    public User register(User user) {
        if (user == null) {
            throw new ValidationException("Test failed! user value is null");
        }
        if (user.getLogin() == null || user.getLogin().length() < 6) {
            throw new ValidationException("The registered user does not meet expectations");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new ValidationException("The registered user does not meet expectations");
        }
        if (user.getAge() < 18) {
            throw new ValidationException("The registered user does not meet expectations");
        }
        if (storageDao.get(user.getLogin()) != null) {
            throw new ValidationException(
                    "Login is wrong,there is user with  login in the Storage yet");
        }
        return storageDao.add(user);
    }
}
