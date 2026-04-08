package com.imen.hotels.controller;

import com.imen.hotels.dto.HotelDTO;
import com.imen.hotels.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
// @RestController = @Controller + @ResponseBody
// → chaque méthode retourne du JSON directement (pas un nom de template HTML)
@RestController
// Toutes les routes de ce contrôleur commencent par /api/hotels
@RequestMapping("/api/hotels")
public class HotelRESTController {
@Autowired
HotelService hotelService;
// GET /api/hotels → retourne tous les hôtels en JSON
@GetMapping
public List<HotelDTO> getAllHotels() {
return hotelService.getAllHotelsDto();
}
// GET /api/hotels/1 → retourne l'hôtel avec id=1
@GetMapping("/{id}")
public HotelDTO getHotelById(@PathVariable("id") Long id) {
return hotelService.getHotelDto(id);
}
// POST /api/hotels → crée un nouvel hôtel
// @RequestBody → le JSON du corps de la requête est converti en HotelDTO
@PostMapping
public HotelDTO createHotel(@RequestBody HotelDTO hotelDTO) {
return hotelService.saveProduit(hotelDTO);
}
// PUT /api/hotels → met à jour un hôtel existant
@PutMapping
public HotelDTO updateHotel(@RequestBody HotelDTO hotelDTO) {
return hotelService.updateHotelDto(hotelDTO);
}
}
