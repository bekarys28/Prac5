package Practice5.Builder;

public class TextReportBuilder implements IReportBuilder {
    private Report report = new Report();

    public void setHeader(String h){ report.header = h; }
    public void setContent(String c){ report.content = c; }
    public void setFooter(String f){ report.footer = f; }

    public Report getReport(){
        return report;
    }
}