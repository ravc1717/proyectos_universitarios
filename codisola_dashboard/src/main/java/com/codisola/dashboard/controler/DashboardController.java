package com.codisola.dashboard.controler;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.codisola.dashboard.service.ExcelService;

@Controller
public class DashboardController {

    @Autowired
    private ExcelService excelService;

    private List<String> headers = new ArrayList<>();

    private List<List<String>> datos = new ArrayList<>();

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("headers", headers);
        model.addAttribute("datos", datos);

        return "index";
    }

    @PostMapping("/upload")
    public String uploadExcel(
            @RequestParam("file") MultipartFile file) {

        try {

            List<List<String>> excelData =
                    excelService.leerExcel(
                            file.getInputStream());

            headers = excelData.get(0);

            datos = excelData.subList(
                    1,
                    excelData.size());

        } catch (Exception e) {

            e.printStackTrace();
        }

        return "redirect:/";
    }
}