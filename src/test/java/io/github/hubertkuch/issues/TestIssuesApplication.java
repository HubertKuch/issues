package io.github.hubertkuch.issues;

import org.springframework.boot.SpringApplication;

public class TestIssuesApplication {

    public static void main(String[] args) {
        SpringApplication.from(IssuesApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
