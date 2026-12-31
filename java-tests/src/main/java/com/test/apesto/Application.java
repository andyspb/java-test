package com.test.apesto;

import java.io.IOException;
import java.nio.file.Path;
import java.text.ParseException;
import java.util.List;
import com.test.util.ProjectDataFiles;

public class Application {
  public static void main(String[] args) throws ParseException, IOException {

    Path path = ProjectDataFiles.resolve("trades.csv");

    StatisticsTrades statisticsTrades = new StatisticsTrades();
    List<StatisticsTrades.DescriptorAnswer> answers = statisticsTrades.execute(path);
    for (StatisticsTrades.DescriptorAnswer answer : answers) {
      System.out.println(
          "Maximum trades per one-second window: "
              + answer.getStartSecond()
              + " to "
              + answer.getEndSecond()
              + ". Trades: "
              + answer.getCount()
              + " at exchange "
              + answer.getExchange()
              + ".");
    }
  }
}
