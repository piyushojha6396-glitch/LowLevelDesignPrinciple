package Lesson2_openClosedPrinciple.Example3.BetterCode;

public class WordReport implements ReportGenerator {
    @Override
    public String generator() {
        //logic to generate Word report
        return "Generating Word Report";
    }

}
