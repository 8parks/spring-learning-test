package cholog;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MemberController {
    @GetMapping("/hello")
    public String world(@RequestParam(name = "name", required = false, defaultValue = "World") String name, Model model) {
        // /hello 요청 시 resources/templates/static.html 페이지가 응답
        model.addAttribute("name", name);
        // 쿼리 파라미터로 name 요청이 들어왔을 때 해당 값을 hello.html에서 사용 가능
        return "hello";
    }

    @GetMapping("/json")
    @ResponseBody
    public Person json() {
        // /json 요청 시 {"name": "brown", "age": 20} 데이터를 응답
        return new Person("brown", 20);
    }
}
