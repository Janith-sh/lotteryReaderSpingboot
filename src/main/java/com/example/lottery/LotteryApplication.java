package com.example.lottery;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.lottery.model.LotteryResult;
import com.example.lottery.repository.LotteryRepository;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SpringBootApplication
public class LotteryApplication implements CommandLineRunner {

    @Autowired
    private LotteryRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(LotteryApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        String url = "https://www.dlb.lk/result/6/";

        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8")
                .header("Accept-Language", "en-US,en;q=0.9")
                .header("Accept-Encoding", "gzip, deflate, br")
                .header("Connection", "keep-alive")
                .referrer("https://www.google.com")
                .timeout(10000)
                .get();

        System.out.println("Page Title: " + doc.title());
        System.out.println("================================");
        System.out.println("\nFULL PAGE HTML CONTENT:\n");
        System.out.println(doc.html());
        System.out.println("\n\n================================");
        System.out.println("PAGE TEXT CONTENT:\n");
        System.out.println(doc.text());
        System.out.println("\n\n================================");
        System.out.println("\nSCRAPING DATA - RAW OUTPUT:\n");

        // Find all div elements containing lottery data
        Elements results = doc.select("div");
        System.out.println("Total divs found: " + results.size());
        
        int foundCount = 0;

        for (Element element : results) {
            String text = element.text();
            
            if (text.contains("Jayoda")) {
                foundCount++;
                System.out.println("\n--- Found Lottery Data #" + foundCount + " ---");
                System.out.println("RAW TEXT: " + text);
                System.out.println("\nLength: " + text.length() + " characters");
                
                // Try to parse and show what we extract
                System.out.println("\nPARSING ATTEMPT:");
                LotteryResult result = parseLotteryData(text);
                
                if (result != null) {
                    System.out.println("  Lottery Name: " + result.getLotteryName());
                    System.out.println("  Draw Number: " + result.getDrawNumber());
                    System.out.println("  Draw Date: " + result.getDrawDate());
                    System.out.println("  Winning Numbers: " + result.getWinningNumbers());
                } else {
                    System.out.println("  FAILED TO PARSE");
                }
                System.out.println("========================================");
            }
        }

        System.out.println("\n\nTOTAL FOUND: " + foundCount + " lottery results");
        System.out.println("\n*** DATABASE SAVE DISABLED FOR TESTING ***");
    }

    private LotteryResult parseLotteryData(String text) {
        try {
            // Extract draw number: pattern like "2174"
            Pattern drawPattern = Pattern.compile("(\\d{4})");
            Matcher drawMatcher = drawPattern.matcher(text);
            String drawNumber = drawMatcher.find() ? drawMatcher.group(1) : "Unknown";

            // Extract date: pattern like "2025-Oct-29" or "2025-Ckt-29"
            Pattern datePattern = Pattern.compile("(\\d{4}-[A-Za-z]{3}-\\d{2})");
            Matcher dateMatcher = datePattern.matcher(text);
            String drawDate = dateMatcher.find() ? dateMatcher.group(1) : "Unknown";

            // Extract winning numbers: pattern like "V 15 30 54 55" (4 numbers after V)
            Pattern numbersPattern = Pattern.compile("V\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)");
            Matcher numbersMatcher = numbersPattern.matcher(text);
            String winningNumbers = "Unknown";
            if (numbersMatcher.find()) {
                winningNumbers = numbersMatcher.group(1) + ", " + 
                               numbersMatcher.group(2) + ", " + 
                               numbersMatcher.group(3) + ", " + 
                               numbersMatcher.group(4);
            }

            return new LotteryResult("Jayoda", drawNumber, drawDate, winningNumbers);
            
        } catch (Exception e) {
            System.out.println("Error parsing lottery data: " + e.getMessage());
            return null;
        }
    }
}
