package com.example.demo.controller;

import com.example.demo.model.Feedback;
import com.example.demo.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // 根据你的前端端口修改
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // 获取某个顾客的所有留言
    @GetMapping("/feedback/{username}")
    public ResponseEntity<List<Feedback>> getFeedback(@PathVariable String username) {
        List<Feedback> feedbacks = feedbackService.getFeedbackByUser(username);
        return ResponseEntity.ok(feedbacks);
    }

    // 获取所有顾客留言（餐厅端使用）
    @GetMapping("/feedback/all")
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        List<Feedback> feedbacks = feedbackService.getAllFeedback();
        return ResponseEntity.ok(feedbacks);
    }

    // 添加新留言
    @PostMapping("/feedback/add")
    public ResponseEntity<Map<String, String>> addFeedback(@RequestBody Map<String, String> body) {
        try {
            String username = body.get("username");
            String content = body.get("content");
            if (username == null || username.isEmpty() || content == null || content.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "用户名和留言内容不能为空"));
            }
            feedbackService.addFeedback(username, content);
            return ResponseEntity.ok(Map.of("message", "留言成功"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "留言失败: " + e.getMessage()));
        }
    }

    // 删除留言
    @DeleteMapping("/feedback/{id}")
    public ResponseEntity<Map<String, String>> deleteFeedback(@PathVariable Long id) {
        try {
            boolean deleted = feedbackService.deleteFeedbackById(id);
            if (deleted) {
                return ResponseEntity.ok(Map.of("message", "留言删除成功"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "留言不存在"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "删除失败: " + e.getMessage()));
        }
    }
}
