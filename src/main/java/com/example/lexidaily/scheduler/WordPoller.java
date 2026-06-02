package com.example.lexidaily.scheduler;

import com.example.lexidaily.model.Word;
import com.example.lexidaily.repository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;

@Component
public class WordPoller {

    @Autowired
    private WordRepository wordRepository;

    // Fires automatically every 10 seconds for easy testing
    @Scheduled(fixedRate = 10000)
    public void fetchWordAutomation() {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String apiUrl = "https://random-word-api.herokuapp.com/word";
            String[] response = restTemplate.getForObject(apiUrl, String[].class);

            if (response != null && response.length > 0) {
                String randomWord = response[0];

                Word newWord = new Word();
                newWord.setWord(randomWord);
                newWord.setDefinition("Automated definitions placeholder");
                newWord.setFetchedDate(LocalDate.now());

                wordRepository.save(newWord);
                System.out.println("★ Saved Word via Poller: " + randomWord);
            }
        } catch (Exception e) {
            System.out.println("Poller error occurred: " + e.getMessage());
        }
    }
}