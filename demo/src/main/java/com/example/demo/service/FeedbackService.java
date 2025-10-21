package com.example.demo.service;

import com.example.demo.model.Feedback;
import com.example.demo.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // 获取某个用户的所有留言，按时间倒序
    public List<Feedback> getFeedbackByUser(String username) {
        return feedbackRepository.findByUsernameOrderByCreatedAtDesc(username);
    }

    // 获取所有顾客留言，按时间倒序
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAllByOrderByCreatedAtDesc();
    }

    // 新增留言
    public Feedback addFeedback(String username, String content) {
        Feedback feedback = new Feedback(username, content);
        return feedbackRepository.save(feedback);
    }

    // 删除留言
    public boolean deleteFeedbackById(Long id) {
        if (feedbackRepository.existsById(id)) {
            feedbackRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
