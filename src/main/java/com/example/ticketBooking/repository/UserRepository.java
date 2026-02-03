package com.example.ticketBooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ticketBooking.model.User;
public interface UserRepository extends JpaRepository<User,Long> {
}
