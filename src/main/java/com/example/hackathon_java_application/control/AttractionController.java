package com.example.hackathon_java_application.control;

import com.example.hackathon_java_application.model.Attraction;
import com.example.hackathon_java_application.service.AttractionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AttractionController {
    private final AttractionService attractionService;

    public AttractionController(AttractionService attractionService) {
        this.attractionService = attractionService;
    }

    @GetMapping({"/", "/attractions"})
    public String list(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("attractions", attractionService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "list";
    }

    @GetMapping("/attractions/new")
    public String showCreateForm(Model model) {
        model.addAttribute("attraction", new Attraction());
        model.addAttribute("title", "Thêm địa danh");
        return "create";
    }

    @PostMapping("/attractions")
    public String create(@Valid @ModelAttribute("attraction") Attraction attraction,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("title", "Thêm địa danh");
            return "create";
        }

        attractionService.save(attraction);
        return "redirect:/attractions";
    }

    @GetMapping("/attractions/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Attraction attraction = attractionService.findById(id).orElse(null);
        if (attraction == null) {
            return "redirect:/attractions";
        }

        model.addAttribute("attraction", attraction);
        model.addAttribute("title", "Sửa địa danh");
        return "create";
    }

    @PostMapping("/attractions/edit/{id}")
    public String update(@PathVariable("id") Long id,
                         @Valid @ModelAttribute("attraction") Attraction attraction,
                         BindingResult bindingResult,
                         Model model) {
        attraction.setId(id);
        if (bindingResult.hasErrors()) {
            model.addAttribute("title", "Sửa địa danh");
            return "create";
        }

        attractionService.save(attraction);
        return "redirect:/attractions";
    }

    @PostMapping("/attractions/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        attractionService.deleteById(id);
        return "redirect:/attractions";
    }
}
