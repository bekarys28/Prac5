package Hometask5.Builder;

public class MainSimpleBuilder {
    public static void main(String[] args) {

        ReportDirector director =
                new ReportDirector();

        IReportBuilder builder =
                new SimpleReportBuilder();

        director.build(builder);

        System.out.println(
                builder.getReport().show()
        );
    }
}
