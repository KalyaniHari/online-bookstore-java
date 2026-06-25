package com.project.bookstore.database;

import com.project.bookstore.model.Memberships;

import java.sql.*;


public class MembershipDAO {
    private Connection connection;

    public MembershipDAO() {
        // Initialize database connection
        connection = DatabaseConnection.getConnection();
    }

    public void addMembership(Memberships membership) {
        // SQL query to insert a new membership into the memberships table
        String sql = "INSERT INTO memberships (UserID, StartDate, EndDate) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, membership.getUserID());
            statement.setTimestamp(2, new Timestamp(membership.getStartDate().getTime()));
            statement.setTimestamp(3, new Timestamp(membership.getEndDate().getTime()));
            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        membership.setMembershipID(generatedKeys.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Memberships getMembership(int membershipId) {
        // SQL query to retrieve a membership by its ID
        String sql = "SELECT * FROM memberships WHERE MembershipID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, membershipId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Memberships(
                    resultSet.getInt("MembershipID"),
                    resultSet.getInt("UserID"),
                    resultSet.getTimestamp("StartDate"),
                    resultSet.getTimestamp("EndDate")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateMembership(Memberships membership) {
        String sql = "UPDATE Memberships SET StartDate = ?, EndDate = ?, Status = ? WHERE MembershipID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, new java.sql.Date(membership.getStartDate().getTime()));
            statement.setDate(2, new java.sql.Date(membership.getEndDate().getTime()));
            statement.setString(3, membership.getStatus()); // Update the status
            statement.setInt(4, membership.getMembershipID());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean isUserMember(int userId) {
        Connection conn = DatabaseConnection.getConnection();
        try {
            String sql = "SELECT status FROM memberships WHERE userID = ? AND status = 'active'";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next(); // Returns true if the user has an active membership
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void deleteMembership(int membershipId) {
        // SQL query to delete a membership
        String sql = "DELETE FROM memberships WHERE MembershipID = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, membershipId);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
