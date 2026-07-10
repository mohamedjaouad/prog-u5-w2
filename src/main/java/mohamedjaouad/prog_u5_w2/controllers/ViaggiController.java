package mohamedjaouad.prog_u5_w2.controllers;

import mohamedjaouad.prog_u5_w2.entities.Viaggio;
import mohamedjaouad.prog_u5_w2.services.ViaggiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/viaggi")
public class ViaggiController {
    private final ViaggiService viaggiService;

    public ViaggiController(ViaggiService viaggiService) {
        this.viaggiService = viaggiService;
    }

    @GetMapping
    public List<Viaggio> findAll() {
        return this.viaggiService.findAll();
    }}
