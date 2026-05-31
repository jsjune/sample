package org.example.samplememo.memo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MemoController {

    private final MemoService memoService;

    public MemoController(MemoService memoService) {
        this.memoService = memoService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/memos";
    }

    @GetMapping("/memos")
    public String list(Model model) {
        model.addAttribute("memos", memoService.findAll());
        return "memos/list";
    }

    @GetMapping("/memos/new")
    public String createForm(Model model) {
        model.addAttribute("memo", new Memo("", ""));
        return "memos/new";
    }

    @PostMapping("/memos")
    public String create(
            @Valid @ModelAttribute("memo") Memo memo,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "memos/new";
        }

        Memo savedMemo = memoService.create(memo.getTitle(), memo.getContent());
        redirectAttributes.addFlashAttribute("message", "메모를 저장했습니다.");
        return "redirect:/memos/" + savedMemo.getId();
    }

    @GetMapping("/memos/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("memo", memoService.findById(id));
        return "memos/detail";
    }

    @GetMapping("/memos/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("memo", memoService.findById(id));
        return "memos/edit";
    }

    @PostMapping("/memos/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("memo") Memo memo,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "memos/edit";
        }

        memoService.update(id, memo.getTitle(), memo.getContent());
        redirectAttributes.addFlashAttribute("message", "메모를 수정했습니다.");
        return "redirect:/memos/" + id;
    }

    @PostMapping("/memos/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        memoService.delete(id);
        redirectAttributes.addFlashAttribute("message", "메모를 삭제했습니다.");
        return "redirect:/memos";
    }

    @ExceptionHandler(MemoNotFoundException.class)
    public String handleNotFound(MemoNotFoundException exception, Model model) {
        model.addAttribute("message", exception.getMessage());
        return "error/404";
    }
}
