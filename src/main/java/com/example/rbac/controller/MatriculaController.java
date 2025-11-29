package com.example.rbac.controller;

import com.example.rbac.model.Matricula;
import com.example.rbac.repo.MatriculaRepository;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaRepository repo;

    public MatriculaController(MatriculaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('matricula:READ')")
    public String list(Model model) {
        model.addAttribute("items", repo.findAll());
        return "matriculas/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAuthority('matricula:CREATE')")
    public String createForm(Model model) {
        model.addAttribute("matricula", new Matricula());
        return "matriculas/form";
    }

    @PostMapping
    @PreAuthorize("hasAuthority('matricula:CREATE')")
    public String create(@Valid Matricula m) {
        repo.save(m);
        return "redirect:/matriculas";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAuthority('matricula:UPDATE')")
    public String editForm(@PathVariable Long id, Model model) {
        Matricula m = repo.findById(id).orElseThrow();
        model.addAttribute("matricula", m);
        return "matriculas/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAuthority('matricula:UPDATE')")
    public String update(@PathVariable Long id, @Valid Matricula m) {
        m.setMatriculaId(id);
        repo.save(m);
        return "redirect:/matriculas";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAuthority('matricula:DELETE')")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/matriculas";
    }
}
