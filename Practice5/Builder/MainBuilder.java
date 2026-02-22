package Practice5.Builder;

public class MainBuilder {
    public static void main(String[] args) {

        ReportDirector director = new ReportDirector();

        IReportBuilder textBuilder =
                new TextReportBuilder();

        director.build(textBuilder);
        System.out.println(
                textBuilder.getReport().show()
        );

        IReportBuilder htmlBuilder =
                new HtmlReportBuilder();

        director.build(htmlBuilder);
        System.out.println(
                htmlBuilder.getReport().show()
        );
    }
}
