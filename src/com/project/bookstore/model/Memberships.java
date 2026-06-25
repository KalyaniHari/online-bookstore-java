package com.project.bookstore.model;

import java.util.Date;

public class Memberships {
    private int membershipID;
    private int userID;
    private Date startDate;
    private Date endDate;
    private String status;

    // Constructor
    public Memberships(int membershipID, int userID, Date startDate, Date endDate) {
        this.membershipID = membershipID;
        this.userID = userID;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters
    public int getMembershipID() {
        return membershipID;
    }

    public int getUserID() {
        return userID;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    // Setters
    public void setMembershipID(int membershipID) {
        this.membershipID = membershipID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
