package com.diamante.motos.controller;

import com.diamante.motos.model.Moto;
import com.diamante.motos.service.MotoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/motos")
public class MotoController {

    private final MotoService service;

    public MotoController(MotoService service){
        this.service = service;
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("motos", service.listar());
        return "motos/list";
    }

    @GetMapping("/nova")
    public String createForm(Model model){
        model.addAttribute("moto", new Moto());
        return "motos/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute Moto moto, BindingResult br){
        if(br.hasErrors()){
            return "motos/form";
        }
        service.salvar(moto);
        return "redirect:/motos";
    }

    @GetMapping("/{id}/editar")
    public String editForm(@PathVariable Long id, Model model){
        model.addAttribute("moto", service.buscar(id));
        return "motos/form";
    }

    @PostMapping("/{id}/excluir")
    public String delete(@PathVariable Long id){
        service.excluir(id);
        return "redirect:/motos";
    }
}
