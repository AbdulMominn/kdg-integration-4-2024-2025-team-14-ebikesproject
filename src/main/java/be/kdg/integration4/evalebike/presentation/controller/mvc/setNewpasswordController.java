package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.PasswordSetupToken;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.repository.PasswordSetupTokenRepository;
import be.kdg.integration4.evalebike.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
@Controller
public class setNewpasswordController {

    private final PasswordSetupTokenRepository passwordSetupTokenRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserService userService;

    public setNewpasswordController(BCryptPasswordEncoder bCryptPasswordEncoder, PasswordSetupTokenRepository passwordSetupTokenRepository, UserService userService) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.passwordSetupTokenRepository = passwordSetupTokenRepository;
        this.userService = userService;
    }

    @GetMapping("/set-password")
    public String showSetPasswordPage(@RequestParam("token") String token, Model model) {
        PasswordSetupToken setupToken =
                passwordSetupTokenRepository.findByToken(token);

        if (setupToken == null || setupToken.getExpiry().isBefore(LocalDateTime.now())) {
            return "error/invalidToken"; // a view that shows token expired or invalid
        }

        model.addAttribute("token", token);
        return "setPassword"; // refers to `templates/auth/setPassword.html`
    }


    @PostMapping("/set-password")
    public String handleSetPassword(@RequestParam("token") String token,
                                    @RequestParam("password") String password,
                                    RedirectAttributes redirectAttributes) {
        PasswordSetupToken setupToken = passwordSetupTokenRepository.findByToken(token);

        if (setupToken == null || setupToken.getExpiry().isBefore(LocalDateTime.now())) {
            return "error/invalidToken";
        }

        User user = setupToken.getUser();
        user.setPassword(bCryptPasswordEncoder.encode(password));
        userService.save(user);

        // Clean up token
        passwordSetupTokenRepository.delete(setupToken);

        redirectAttributes.addFlashAttribute("message", "Your password has been set. You can now log in.");
        return "redirect:/Login";
    }

}
