package core.basesyntax;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.db.Storage;
import core.basesyntax.exceptions.ValidationException;
import core.basesyntax.model.User;
import core.basesyntax.service.RegistrationService;
import core.basesyntax.service.RegistrationServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RegistrationServiceTest {
    private RegistrationService registrationService = new RegistrationServiceImpl();

    @Test
    void register_validUser_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(0L);
        user.setLogin("userLogin");
        user.setPassword("userPassword");
        user.setAge(18);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(user, actual,
                "Test failed! Method register(user) should return correct value");
        Assertions.assertEquals(user, expected,
                "Test failed! Method get(user) should return correct value");
    }

    @Test
    void register_loginAlreadyExists_notOk() {
        Storage.people.clear();
        User user1 = new User();
        user1.setId(0L);
        user1.setLogin("userLogin");
        user1.setPassword("userPassword1");
        user1.setAge(18);
        User user2 = new User();
        user2.setId(0L);
        user2.setLogin(user1.getLogin());
        user2.setPassword("userPassword2");
        user2.setAge(18);
        Storage.people.add(user2);
        Assertions.assertThrows(ValidationException.class,
                () -> registrationService.register(user1), "Test failed!");
    }

    @Test
    void register_nullUser_notOk() {
        Storage.people.clear();
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(null),
                "Test failed! user value is null");
    }

    @Test
    void register_nullLogin_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(0L);
        user.setLogin(null);
        user.setPassword("userPassword");
        user.setAge(18);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login value is null");
    }

    @Test
    void register_shortLogin_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(0L);
        user.setLogin("12345");
        user.setPassword("userPassword");
        user.setAge(18);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Login length is wrong");
    }

    @Test
    void register_minLengthLogin_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(0L);
        user.setLogin("123456");
        user.setPassword("userPassword");
        user.setAge(18);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! The registered user does not meet expectations");
    }

    @Test
    void register_nullPassword_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(0L);
        user.setLogin("userLogin");
        user.setPassword(null);
        user.setAge(18);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Password value is null");
    }

    @Test
    void register_shortPassword_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(0L);
        user.setLogin("userLogin");
        user.setPassword("12345");
        user.setAge(18);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Password length is wrong");
    }

    @Test
    void register_minLengthPassword_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(0L);
        user.setLogin("userLogin");
        user.setPassword("123456");
        user.setAge(18);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! The registered user does not meet expectations");
    }

    @Test
    void register_underageUser_notOk() {
        Storage.people.clear();
        User user = new User();
        user.setId(0L);
        user.setLogin("userLogin");
        user.setPassword("userPassword");
        user.setAge(17);
        Assertions.assertThrows(ValidationException.class, () -> registrationService.register(user),
                "Test failed! Age value is wrong");
    }

    @Test
    void register_minAgeUser_ok() {
        Storage.people.clear();
        StorageDao storageDao = new StorageDaoImpl();
        User user = new User();
        user.setId(0L);
        user.setLogin("userLogin");
        user.setPassword("userPassword");
        user.setAge(18);
        User actual = registrationService.register(user);
        User expected = storageDao.get(user.getLogin());
        Assertions.assertEquals(expected, actual,
                "Test failed! The registered user does not meet expectations");
    }
}
