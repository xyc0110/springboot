package com.example.demo.controller;

import com.example.demo.model.Menu;
import com.example.demo.service.MenuService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "http://localhost:8081")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    // ---------- 菜单接口 ----------
    @GetMapping("/all")
    public List<Menu> getAllMenus() {
        return menuService.getAllMenus();
    }

    @GetMapping("/restaurant/{name}")
    public List<Menu> getByRestaurant(@PathVariable String name) {
        return menuService.getMenusByRestaurant(name);
    }

    // 新增：按分类查询
    @GetMapping("/category/{category}")
    public List<Menu> getByCategory(@PathVariable String category) {
        return menuService.getMenusByCategory(category);
    }

    @PostMapping("/add")
    public Menu addMenu(@RequestBody Menu menu) {
        return menuService.addMenu(menu);
    }

    @PutMapping("/update")
    public Menu updateMenu(@RequestBody Menu menu) {
        return menuService.updateMenu(menu);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteMenu(@PathVariable Long id) {
        menuService.deleteMenu(id);
    }

    // ---------- 图片上传 ----------
    private static final String UPLOAD_DIR = "uploads/"; // 与 WebConfig 一致

    @PostMapping("/upload")
    public Map<String, String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return Map.of("error", "File is empty");
            }

            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) dir.mkdirs();

            String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File dest = new File(UPLOAD_DIR, filename);
            file.transferTo(dest);

            String imageUrl = "http://localhost:8080/images/" + filename;
            return Map.of("url", imageUrl);

        } catch (IOException e) {
            e.printStackTrace();
            return Map.of("error", e.getMessage());
        }
    }
}
