package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {


        UserDaoJDBCImpl userDao = new UserDaoJDBCImpl();

        userDao.createUsersTable();
        userDao.saveUser("Stefan", "Salvator", (byte) 150);
        System.out.println(userDao.getAllUsers());

//        UserService userService = new UserServiceImpl();
//
//        userService.createUsersTable();
//
//        userService.saveUser("Александр", "Александров", (byte) 25);
//        userService.saveUser("Петр", "Петров", (byte) 30);
//        userService.saveUser("Slay", "Slayev", (byte) 29);
//        userService.saveUser("Nikolay", "Nikolaev", (byte) 22);
//        List<User> users = userService.getAllUsers();
//        for (User user : users) {
//            System.out.println(user);
//        }
//
//
//        userService.cleanUsersTable();
//
//        userService.dropUsersTable();
    }
}
