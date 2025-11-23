package com.paxier.year2015.day01;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class PartOne {

  public int partOne(String input) {
   var countOfOpenParn = input.chars().filter(ch -> ch == '(').count();
   var countOfCloseParn = input.chars().filter(ch -> ch == ')').count();
    return (int)(countOfOpenParn - countOfCloseParn);
  }

  public int partTwo(String input) {
    int pos = 1;
    int floor1 = 0;
    char[] arrayOfString = input.toCharArray();
    for (int i = 0; i < arrayOfString.length; i++) {
      if (arrayOfString[i] == '(') {
        floor1++;
      }
      if (arrayOfString[i] == ')') {
        floor1--;
      }
      if (floor1 == -1) {
        pos = i + 1;
        break;
      }
    }
    return pos;
  }
}
