package furnipojodaoimpl.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import com.furni.pojo.userinfo;
import com.furnipojo.dao.furnipojodao;

public class furnipojodaoimpl implements furnipojodao {

    Connection con = null;

    public furnipojodaoimpl() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ipsjava?user=root&password=root"
            );
        } catch (Exception e) {
            System.out.println("Error in loading drivers or making connection");
            e.printStackTrace();
        }
    }

    @Override
   
    public boolean addUser(userinfo user) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO userinfo(username, password, phone, email, address) VALUES(?,?,?,?,?)"
            );

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getAddress());

            int x = ps.executeUpdate();
            return x > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public boolean updateUser(userinfo user) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE userinfo SET username=?, password=?, phone=?, email=?, address=? WHERE id=?"
            );

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getAddress());
            ps.setInt(6, user.getId());

            int x = ps.executeUpdate();
            return x > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteUser(int userId) {
        try {
            PreparedStatement ps = con.prepareStatement("DELETE FROM userinfo WHERE id=?");
            ps.setInt(1, userId);

            int x = ps.executeUpdate();
            return x > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ FINAL getUserByLoginCredential accepting both credential and password
    @Override
    public userinfo getUserByLoginCredential(String credential, String password) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM userinfo WHERE (email=? OR username=?) AND password=?"
            );

            ps.setString(1, credential);
            ps.setString(2, credential);
            ps.setString(3, password);

            var rs = ps.executeQuery();

            if (rs.next()) {
                userinfo user = new userinfo();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setEmail(rs.getString("email"));
                user.setAddress(rs.getString("address"));
                return user;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<userinfo> getAllUsers() {
        List<userinfo> userList = new ArrayList<>();

        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM userinfo");
            var rs = ps.executeQuery();

            while (rs.next()) {
                userinfo user = new userinfo();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setEmail(rs.getString("email"));
                user.setAddress(rs.getString("address"));
                userList.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return userList;
    }
    public boolean isUsernameExists(String username) {
        try {
            PreparedStatement ps = con.prepareStatement("SELECT id FROM userinfo WHERE username = ?");
            ps.setString(1, username);
            var rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isEmailExists(String email) {
        try {
            PreparedStatement ps = con.prepareStatement("SELECT id FROM userinfo WHERE email = ?");
            ps.setString(1, email);
            var rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
