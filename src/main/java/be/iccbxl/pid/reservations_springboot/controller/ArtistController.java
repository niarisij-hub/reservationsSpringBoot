package be.iccbxl.pid.reservations_springboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import jakarta.validation.Valid;
import be.iccbxl.pid.reservations_springboot.model.Artist;
import be.iccbxl.pid.reservations_springboot.service.ArtistService;


@Controller
public class ArtistController {
    @Autowired
    ArtistService service;

    @GetMapping("/artists")
    public String index(Model model) {
        List<Artist> artists = service.getAllArtists();
        model.addAttribute("artists", artists);
        model.addAttribute("title", "Liste des artistes");
        return "artist/index";
    }

    @GetMapping("/artists/{id}")
    public String show(Model model, @PathVariable("id") long id) {
        Artist artist = service.getArtist(id);
        model.addAttribute("artist", artist);
        model.addAttribute("title", "Fiche d'un artiste");
        return "artist/show";
    }

    @GetMapping("/artists/{id}/edit")
    public String edit(Model model, @PathVariable("id") long id) {
        model.addAttribute("artist", service.getArtist(id));
        model.addAttribute("title", "Modifier un artiste");
        return "artist/edit";
    }

    @PutMapping("/artists/{id}/edit")
    public String update(@Valid @ModelAttribute Artist artist, BindingResult result,
                         @PathVariable("id") long id) {
        if (result.hasErrors()) {
            return "artist/edit";
        }
        artist.setId(id);
        service.updateArtist(id, artist);
        return "redirect:/artists/" + id;
    }
    @GetMapping("/artists/create")
public String create(Model model) {
    model.addAttribute("artist", new Artist());
    model.addAttribute("title", "Ajouter un artiste");
    return "artist/create";
}

@PostMapping("/artists/create")
public String store(@Valid @ModelAttribute Artist artist, BindingResult result) {
    if (result.hasErrors()) {
        return "artist/create";
    }
    service.addArtist(artist);
    return "redirect:/artists/" + artist.getId();
}

@DeleteMapping("/artists/{id}")
public String delete(@PathVariable("id") long id) {
    service.deleteArtist(id);
    return "redirect:/artists";
}
}