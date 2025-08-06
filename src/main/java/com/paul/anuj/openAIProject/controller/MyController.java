package com.paul.anuj.openAIProject.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.paul.anuj.openAIProject.models.MovieRequest;
import com.paul.anuj.openAIProject.models.MovieResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

@RestController()
@RequestMapping("ai")
class MyController {

    private final ChatClient chatClient;

    public MyController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("{userInput}")
    public String generation(@PathVariable String userInput) {
    	String response = this.chatClient.prompt()
            .user(userInput)
            .call()
            .content();
        System.out.println("Response is : " +response);
        return response;
    //    return userInput;
    }
    @PostMapping("recommendmovie")
    public String recommendMovie(@RequestBody MovieRequest movieRequest) throws JsonProcessingException {

        String movieDetails = """
                                Suggest me a list of top movies of type {type} in {language} of year {year}
                                in json format {format}
                                """;

        System.out.println(movieDetails);

        BeanOutputConverter<MovieResponse> beanOutputConverter = new BeanOutputConverter<>(MovieResponse.class);

        PromptTemplate template = new PromptTemplate(movieDetails);


        Prompt prompt = template.create(Map.of("type", movieRequest.getType(), "language", movieRequest.getLanguage(), "year", movieRequest.getYear() ,"format", beanOutputConverter.getFormat()));

        String movies = chatClient.prompt(prompt).call().content();



        return movies;
      //  System.out.println(name);
        //return movies;
    }


    @PostMapping("describeImage")
    public List<MovieResponse>  describeImage(@RequestParam String query, @RequestParam MultipartFile file) throws JsonProcessingException {

        System.out.println("Query : " +query);
        System.out.println("File : " +file.getOriginalFilename());




        String response = this.chatClient.prompt()
                .user(consumer -> consumer.text(query).media(MimeTypeUtils.IMAGE_PNG, file.getResource()))
                .call()
                .content();

        System.out.println(response);
        ObjectMapper mapper = new ObjectMapper();

        List<MovieResponse> movies = mapper.readValue(response, new TypeReference<List<MovieResponse>>() { }
        );

        return movies;
    }
}