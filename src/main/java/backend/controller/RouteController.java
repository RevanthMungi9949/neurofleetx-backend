package backend.controller;

import backend.model.Route;
import backend.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteRepository routeRepository;

    @GetMapping
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }

    @PostMapping
    public Route createRoute(@RequestBody Route route) {
        return routeRepository.save(route);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoute(@PathVariable Long id) {
        routeRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // AI Route Optimization endpoint
    @PostMapping("/optimize")
    public ResponseEntity<Map<String, Object>> optimizeRoute(
            @RequestBody Map<String, String> request) {

        String start = request.get("start");
        String end = request.get("end");

        // Simulated AI route options
        List<Map<String, Object>> routes = new ArrayList<>();

        Map<String, Object> route1 = new HashMap<>();
        route1.put("type", "Fastest");
        route1.put("eta", 32);
        route1.put("distance", 14.5);
        route1.put("traffic", "Low");
        route1.put("color", "#2ed573");
        route1.put("recommended", true);
        routes.add(route1);

        Map<String, Object> route2 = new HashMap<>();
        route2.put("type", "Shortest");
        route2.put("eta", 41);
        route2.put("distance", 11.2);
        route2.put("traffic", "Medium");
        route2.put("color", "#ffa502");
        route2.put("recommended", false);
        routes.add(route2);

        Map<String, Object> route3 = new HashMap<>();
        route3.put("type", "Eco Friendly");
        route3.put("eta", 55);
        route3.put("distance", 13.8);
        route3.put("traffic", "High");
        route3.put("color", "#00d2ff");
        route3.put("recommended", false);
        routes.add(route3);

        Map<String, Object> response = new HashMap<>();
        response.put("start", start);
        response.put("end", end);
        response.put("routes", routes);
        response.put("aiSuggestion",
                "Route 1 recommended: Lowest traffic detected on this path.");

        return ResponseEntity.ok(response);
    }
}