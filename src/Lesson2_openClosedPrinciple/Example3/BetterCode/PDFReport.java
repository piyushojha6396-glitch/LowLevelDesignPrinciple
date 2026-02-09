package Lesson2_openClosedPrinciple.Example3.BetterCode;

public class PDFReport implements ReportGenerator {
    @Override
    public String generator() {
        //logic to generate PDF report
        return "Generating PDF Report";
    }

}
