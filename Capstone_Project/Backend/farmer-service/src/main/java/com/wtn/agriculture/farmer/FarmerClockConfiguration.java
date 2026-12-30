package com.wtn.agriculture.farmer;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration public class FarmerClockConfiguration { @Bean Clock farmerClock(){return Clock.systemUTC();} }
