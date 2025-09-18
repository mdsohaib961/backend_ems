package canteenManagment.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import canteenManagment.main.UserEntity.TimesheetEntry;
import canteenManagment.main.service.TimesheetService;

import java.util.List;


@RestController
@RequestMapping("/api/timesheets")
public class TimesheetController {
    
    @Autowired
    private TimesheetService service;

    @GetMapping
    public List<TimesheetEntry> getAll() {
        return service.getAll();
    }

    @PostMapping
    public TimesheetEntry save(@RequestBody TimesheetEntry entry) {
        return service.save(entry);
    }
}
