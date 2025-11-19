package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.dto.User;
import com.library.util.DBConnection;

public class UserDAO {

    // LOGIN VALIDATION
    public boolean validate(User user) {

        boolean status = false;
        String sql = "SELECT * FROM users WHERE loginId=? AND password=? AND role=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getLoginId());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());

            System.out.println("\n===== DEBUG QUERY DATA =====");
            System.out.println("DB loginId: " + user.getLoginId());
            System.out.println("DB password: " + user.getPassword());
            System.out.println("DB role:     " + user.getRole());
            System.out.println("============================\n");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

            System.out.println("[UserDAO.validate] MATCH FOUND = " + status);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // CREATE ACCOUNT
    public boolean createAccount(User user) {

        boolean status = false;
        String sql = "INSERT INTO users (loginId, password, role) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getLoginId());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole()); // always student

            int rows = ps.executeUpdate();
            status = rows > 0;

            System.out.println("[UserDAO.createAccount] Insert success = " + status);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}
