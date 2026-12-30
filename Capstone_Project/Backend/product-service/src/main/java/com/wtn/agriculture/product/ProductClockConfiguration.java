package com.wtn.agriculture.product;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration public class ProductClockConfiguration { @Bean Clock productClock(){return Clock.systemUTC();} }
