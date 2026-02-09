package Lesson2_openClosedPrinciple.Example3.ProblematicCode;

public class ReportGenerator {

    public String generateReport(String reportType) {
        if (reportType.equals("PDF")) {
            //logic to generate PDF report
            return "Generating PDF Report";
        }
        else if(reportType.equals("WORD")){
            return "Generating Word Report";
        }
        return "Report type not supported";
    }
}
