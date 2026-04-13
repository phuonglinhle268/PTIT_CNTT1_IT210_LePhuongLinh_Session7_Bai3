package org.example.java_web_session7_bai3.controller;

import org.example.java_web_session7_bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {
    List<Food> foodList = new ArrayList<>();

    // Hiển thị form
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("categories", List.of("Khai vị", "Món chính", "Đồ uống"));
        return "food-form";
    }

    //thêm
    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("price") double price,
            @RequestParam("category") String category,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {

        //Check file rỗng
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "food-form";
        }

        //Kiểm tra extension (.jpg, .png, .jpeg) → lỗi.
        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".png") ||
                        fileName.endsWith(".jpeg"))) {

            model.addAttribute("error", "Sai cấu hình file");
            return "food-form";
        }

        //Check giá
        if (price < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "food-form";
        }

        //Lưu file
        String uploadDir = "C:/RikkeiFood_Temp/";
        File dir = new File(uploadDir);  //Tạo đối tượng File - đại diện cho folder
        if (!dir.exists()) {
            dir.mkdirs();   //tạo thư mục + tự tạo luôn các thư mục cha nếu chưa có
        }

        String filePath = uploadDir + fileName;

        try {
            //lưu file
            //transferTo(...) sẽ:
            //Lấy nội dung file (binary) từ request
            //Ghi xuống ổ cứng tại đường dẫn chỉ định
            file.transferTo(new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Lưu vào List
        Food food = new Food(name, price, category, filePath);
        foodList.add(food);

        //kiểm tra
        System.out.println("Đã thêm món: " + name);
        System.out.println("Tổng số món: " + foodList.size());

        return "success";
    }
}