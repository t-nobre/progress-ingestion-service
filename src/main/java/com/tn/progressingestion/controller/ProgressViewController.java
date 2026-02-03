package com.tn.progressingestion.controller;

import com.tn.progressingestion.domain.ActivityType;
import com.tn.progressingestion.service.ActivityProgressQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/progress")
@RequiredArgsConstructor
public class ProgressViewController {

    private final ActivityProgressQueryService queryService;

    @GetMapping
    public String view(
            @RequestParam(required = false) LocalDate date,
            @RequestParam(required = false) String activity,
            @RequestParam(required = false) String type,
            Model model
    ) {

        model.addAttribute("date", date);
        model.addAttribute("activity", activity);
        model.addAttribute("type", type);

        model.addAttribute("activities", queryService.findActivities());
        model.addAttribute("types", ActivityType.values());

        model.addAttribute(
            "rows",
            queryService.find(date, activity, type)
        );

        return "progress";
    }
}
