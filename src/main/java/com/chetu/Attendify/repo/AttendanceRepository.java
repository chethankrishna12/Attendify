package com.chetu.Attendify.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chetu.Attendify.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}
