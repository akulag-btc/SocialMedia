package com.btc.socialmedia.service.impl;

import com.btc.socialmedia.dto.RegisterRequestDto;
import com.btc.socialmedia.dto.UserRequestDto;
import com.btc.socialmedia.entity.User;
import com.btc.socialmedia.exception.*;
import com.btc.socialmedia.repository.UserRepository;
import com.btc.socialmedia.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private  UserRepository userRepository; // field injection

    // ✅ Constructor Injection
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User createUser(UserRequestDto dto) {
        if (dto.getUserName() == null ||
                !dto.getUserName().matches("^[A-Za-z]+$")) {

            throw new InvalidInptException(
                    "Username must contain only uppercase and lowercase letters."
            );
        }
        if (userRepository.existsByUserEmail(dto.getUserEmail())) {
            throw new UserEmailAlreadyExsistException("Entered email already exist");
        }

        if (userRepository.existsByUserPassword(dto.getUserPassword())) {
            throw new UserPasswordExistAlreadyException("Entered password already exists, so give other password.");
        }
        // Convert DTO → Entity
        User user = new User();
        user.setUserName(dto.getUserName());

        user.setUserEmail(dto.getUserEmail());
        user.setUserPassword(dto.getUserPassword());
        user.setUserLoggedIn(dto.getUserLoggedIn());
        user.setUserGender(dto.getUserGender());
        user.setUserPhoto(dto.getUserPhoto());
        user.setUserAccountType(dto.getUserAccountType());
        user.setUserOpted(dto.getUserOpted());

        // Save entity to database
        return userRepository.save(user);
    }
    @Override
    public List<User> getUsersByNamePrefix(
            String namePrefix,
            int page,
            int size,
            String sortBy,
            String sortDir
    ) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> userPage =
                userRepository.findByUserNameStartingWithIgnoreCase(namePrefix, pageable);

        if (userPage.isEmpty()) {
            throw new UserIsEmptyException("No users found with name starting with " + namePrefix);
        }

        return userPage.getContent(); // only list
    }

    @Override
    public List<User> getAllUsers(int page, int size, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by("userId").descending()
                : Sort.by("userId").ascending(); // we have to give only the column name properly if not it will not fetch the data properly

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> userPage = userRepository.findAll(pageable);

        if (userPage.isEmpty()) {
            throw new UserIsEmptyException("No users found.");
        }

        return userPage.getContent();
    }

//    @Override
//    public Page<User> getAllUsers(int page, int size) {
//        return userRepository.findAll(PageRequest.of(page, size));
//    }
//@Transactional(readOnly = true)
//    @Override
//    public User getUserById(Long id) {
//        return userRepository.findById(id)
//                .orElseThrow(() ->
//                        new UserNotFoundException("User not found with id " + id)
//                );
//    }

    @Override
    public User updateUser(Long id, UserRequestDto dto) {

        User user = getUserById(id);
        if (dto.getUserName() == null ||
                !dto.getUserName().matches("^[A-Za-z ]+$")) {

            throw new InvalidInptException(
                    "Username must contain only letters"
            );
        }
        user.setUserName(dto.getUserName());
        user.setUserEmail(dto.getUserEmail());

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(
                    "User not found with id " + id
            );
        }
        userRepository.deleteById(id); // here I have kept this line above the exception so it is deleting and also throwing the exception so it is again shifted this below
//  to check first to id is present are not and then throw if preset delete it
    }
    @Override
    public User getUserById(Long id) {
        return userRepository.findUserWithPosts(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id " + id)
                );
    }

    @Override
    public String register(RegisterRequestDto dto) {

        if (userRepository.existsByUserEmail(dto.getUserEmail())) {
            throw new UserEmailAlreadyExsistException("USER_ALREADY_EXISTS");
        }

        //  New user → register
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setUserEmail(dto.getUserEmail());
        user.setUserPassword(dto.getUserPassword());
        user.setUserLoggedIn(dto.getUserLoggedIn());
        userRepository.save(user);

        return "USER_REGISTERED_SUCCESSFULLY";
    }
}
// 1️⃣ First, set up the parameters
//Map<String, Object> params = new HashMap<>();
//params.put(
//    "REPORT_DIR",
//            new ClassPathResource("reports/").getFile().getAbsolutePath() + File.separator
//);
//
//// 2️⃣ Set up a custom class loader to handle the java.Lang vs java.lang issue
//JRClassLoader classLoader = new JRClassLoader(Thread.currentThread().getContextClassLoader()) {
//    @Override
//    public Class<?> loadClass(String name) throws ClassNotFoundException {
//        if (name.startsWith("java.Lang.")) {
//            return super.loadClass(name.replace("java.Lang.", "java.lang."));
//        }
//        return super.loadClass(name);
//    }
//};

//// 3️⃣ Set the class loader as context class loader
//Thread.currentThread().setContextClassLoader(classLoader);
//
//try {
//// 4️⃣ Compile the report with the parameters
//JasperReport report = JasperCompileManager.compileReport(reportStream);
//
//// 5️⃣ Use the report with the parameters
//// ... rest of your code ...
//
//} catch (JRException e) {
//        log.error("Error compiling Jasper report", e);
//    throw new RuntimeException("Failed to compile report", e);
//} finally {
//        // Reset the original class loader
//        Thread.currentThread().setContextClassLoader(Thread.currentThread().getContextClassLoader().getParent());
//        }
