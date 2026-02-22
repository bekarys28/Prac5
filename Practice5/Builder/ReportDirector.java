package Practice5.Builder;

public class ReportDirector {
    public void build(IReportBuilder builder){
        builder.setHeader("Header");
        builder.setContent("Content");
        builder.setFooter("Footer");
    }
}
