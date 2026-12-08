package org.example.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    //@Bean tell spring that the below method returns an object that should be registered as a Spring Bean.
    //So it can inject it where needed
    public ModelMapper modelMapper(){
        //Used for automatically converting one java object type into another.
        // Student <--> StudentDto
        return new ModelMapper();
    }
}