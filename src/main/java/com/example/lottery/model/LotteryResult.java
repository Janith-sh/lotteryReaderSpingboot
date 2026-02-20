package com.example.lottery.model;

import jakarta.persistence.*;

@Entity
@Table(name = "newResults_70")
public class LotteryResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lotteryName;
    private String drawNumber;
    private String drawDate;
    private String winningNumbers;

    public LotteryResult() {}

    public LotteryResult(String lotteryName, String drawNumber, String drawDate, String winningNumbers) {
        this.lotteryName = lotteryName;
        this.drawNumber = drawNumber;
        this.drawDate = drawDate;
        this.winningNumbers = winningNumbers;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLotteryName() { return lotteryName; }
    public void setLotteryName(String lotteryName) { this.lotteryName = lotteryName; }

    public String getDrawNumber() { return drawNumber; }
    public void setDrawNumber(String drawNumber) { this.drawNumber = drawNumber; }

    public String getDrawDate() { return drawDate; }
    public void setDrawDate(String drawDate) { this.drawDate = drawDate; }

    public String getWinningNumbers() { return winningNumbers; }
    public void setWinningNumbers(String winningNumbers) { this.winningNumbers = winningNumbers; }
}
