package com.example.demo.repository;

import com.example.demo.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    // 根据用户名查询留言
    List<Feedback> findByUsernameOrderByCreatedAtDesc(String username);

    // 查询所有留言，按时间倒序
    List<Feedback> findAllByOrderByCreatedAtDesc();
}
