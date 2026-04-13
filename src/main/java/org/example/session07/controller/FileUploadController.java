package org.example.session07.controller;

import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/")
public class FileUploadController {
//    @Autowired
//    private ServletContext servletContext;

    @GetMapping
    public String home(){
        return "upload";
    }


    @PostMapping("/upload")
    public String uploadProduct(@RequestParam("file") MultipartFile file) {
        if (!file.isEmpty()) {
            try {
                // 1. Định nghĩa đường dẫn lưu trữ (Ví dụ: C:/uploads/)
                String uploadDir =  "D:/PTIT/Java_Web_Application/Session07/src/main/resources/uploads/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // 2. Lưu file vào thư mục
                String fileName = file.getOriginalFilename();
                file.transferTo(new File(uploadDir + fileName));

                System.out.println("Lưu file thành công: " + fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "redirect:/";
    }
}