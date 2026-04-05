package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;

@RestController
@RequestMapping("/articles")
public class BlogContoller {
    @Autowired
    private ArticleRepository articleRepository;
    @GetMapping
    public String listArticles(Model model) {
        model.addAttribute("articles", articleRepository.findAll());
        return "article-list";
    }
    @GetMapping("/new")
    public String showNewArticleForm(Model model) {
        model.addAttribute("article", new Article());
        return "article-form";
    }
}
