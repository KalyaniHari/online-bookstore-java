package com.project.bookstore.controller;

import com.project.bookstore.database.MembershipDAO;
import com.project.bookstore.model.Memberships;

public class MembershipManager {
    private MembershipDAO membershipDAO;

    public MembershipManager() {
        membershipDAO = new MembershipDAO();
    }

    public void addMembership(Memberships membership) {
        membershipDAO.addMembership(membership);
    }

    public Memberships getMembership(int membershipId) {
        // Business logic for retrieving a membership
        return membershipDAO.getMembership(membershipId);
    }

    public void updateMembership(Memberships membership) {
        // Business logic for updating a membership
        membershipDAO.updateMembership(membership);
    }

    public void cancelMembership(int membershipId) {
        // Business logic for canceling a membership
        membershipDAO.deleteMembership(membershipId);
    }
}

