package org.example;

public abstract class Cricket implements iCricket {

    String BatsmanName;
     String StadiumName;
     int RunsScored;


    public Cricket(String batsmanName, String stadiumName, int runsScored) {
        this.BatsmanName = batsmanName;
        this.StadiumName = stadiumName;
        this.RunsScored = runsScored;
    }


    public String getBatsman() {
        return BatsmanName;
    }

    public String getStadium() {
        return StadiumName;
    }

    public int getRunsScored() {
        return RunsScored;
    }
}
