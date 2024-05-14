package com.example.votify.presentation.controllers.mvc;
import com.example.votify.presentation.viewModels.FlowViewModel;
import com.example.votify.security.CustomUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class IndexController {

    @GetMapping
    public String allInstallationsForOrg() {
        return "/project/questionare";
    }

}
