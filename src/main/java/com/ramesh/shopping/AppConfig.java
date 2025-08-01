package com.ramesh.shopping;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.ramesh.shopping")
@EnableAspectJAutoProxy
public class AppConfig {
}
