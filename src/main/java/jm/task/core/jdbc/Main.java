package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        // реализуйте алгоритм здесь
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Krek", "Ivanov", (byte)100);
        System.out.println("User с именем - Krek добавлен в базу данных");

        userService.saveUser("Andrey", "Shishkov", (byte)1);
        System.out.println("User с именем - Andrey добавлен в базу данных");

        userService.saveUser("Greek", "Zalypkin", (byte)56);
        System.out.println("User с именем - Greek добавлен в базу данных");

        userService.saveUser("Sanya", "Dolgov", (byte)20);
        System.out.println("User с именем - Sanya добавлен в базу данных");


        List<User> users = userService.getAllUsers();
        System.out.println("Все пользователи в базе: ");
        for (User u : users) {
            System.out.println(u);
        }

        userService.cleanUsersTable();
        System.out.println("Таблица users очищена");

        userService.dropUsersTable();
        System.out.println("Таблица users удалена");
    }
}
