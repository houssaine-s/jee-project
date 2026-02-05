package org.course;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
@Slf4j
public class CourseServiceApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(CourseServiceApplication.class);
        Environment env = app.run(args).getEnvironment();
        log.info("\n✅ COURSE SERVICE STARTED\n" +
                        "------------------------------------------------------\n" +
                        "🌐 Swagger UI: \thttp://127.0.0.1:{}/swagger-ui/index.html\n" +
                        "🗄️  H2 Console: \thttp://127.0.0.1:{}/h2-console\n" +
                        "🗄️  Courses: \thttp://127.0.0.1:{}/api/courses\n" +
                        "------------------------------------------------------",
                env.getProperty("server.port"),
                env.getProperty("server.port"),
                env.getProperty("server.port"));
    }
}