package org.example;

public class CricketRunsScored extends Cricket {

    public CricketRunsScored(String NameofBatsman, String StadiumName, int Runs) {
        super(NameofBatsman, StadiumName, Runs);
    }


    public void printReport() {
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("--------------------------");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
    }}
