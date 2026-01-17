package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {

        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Вано", "В", (byte) 35);
        userService.saveUser("Игорь", "И", (byte) 36);
        userService.saveUser("Пётр", "П", (byte) 33);
        userService.saveUser("Гриша", "Г", (byte) 34);

        System.out.println(userService.getAllUsers());
        userService.cleanUsersTable();
        userService.dropUsersTable();
    }
}
