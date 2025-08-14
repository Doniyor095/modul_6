package org.example.service;

import lombok.SneakyThrows;
import org.example.entity.User;
import org.example.utils.DBCconnections;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

import static org.example.utils.Tool.intScanner;
import static org.example.utils.Tool.strScanner;

public class AuthService {
    EventServise eventService = EventServise.getInstance();


    public void service() {
        while (true) {
            System.out.println("""
                    0 exit
                    1 sign up
                    2 sign in
                    """);
            switch (intScanner.nextInt()) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    signUp();
                }
                case 2 -> {
                    signIn();
                }
            }
        }
    }

    @SneakyThrows
    private void signIn() {
        System.out.println("enter username");
        String username =strScanner.nextLine();
        System.out.println("enter password");
        String password =strScanner.nextLine();

        Statement chechStatement = DBCconnections.getStatement();
        ResultSet resultSet = chechStatement.executeQuery("select * from users where username = '%s' and password = '%s'".formatted(username, password));
        getUserFromResultSet(resultSet).ifPresent(user -> {
            try {
                eventService.service();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }


    private void signUp() {
        User user = new User();
        System.out.println("enter username");
        user.setUsername(strScanner.nextLine());
        System.out.println("enter password");
        user.setPassword(strScanner.nextLine());
        save(user);
    }

    @SneakyThrows
    private void save(User user) {
        Statement chechStatement = DBCconnections.getStatement();
        ResultSet resultSet = chechStatement.executeQuery("select * from users where username = '" + user.getUsername() + "'");
        if (resultSet.next()) {
            System.out.println("username already exists");
            return;
        }

        Statement statement = DBCconnections.getStatement();
        String sql = "insert into users(username, password, role) values ('%s', '%s')".formatted(user.getUsername(), user.getPassword());
        statement.execute(sql);
        statement.close();
    }

    @SneakyThrows
    public Optional<User> getUserFromResultSet(ResultSet resultSet) {
        User user = null;
        if (resultSet.next()) {
            user = new User();
            user.setId(resultSet.getInt("id"));
            user.setUsername(resultSet.getString("username"));
            user.setPassword(resultSet.getString("password"));}
        return Optional.ofNullable(user);
    }

    static AuthService authService = new AuthService();
    public static AuthService getAuthService() {
        if (authService == null) {
            authService = new AuthService();
        }
        return authService;
    }

}
