package top.mqbu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // 标记为REST控制器，使方法直接返回响应体
@SpringBootApplication  // Spring Boot应用核心注解（包含组件扫描、自动配置等）
public class Application {

    public static void main(String[] args) {
        // 启动Spring Boot应用
        SpringApplication.run(Application.class, args);
    }

    // 映射GET请求到/hello路径，返回"Hello World!"
    @GetMapping("/hello")
    public String index() {
        return "Hello World!";
    }
}