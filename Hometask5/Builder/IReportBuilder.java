package Hometask5.Builder;



public interface IReportBuilder {
    void setHeader(String h);
    void setContent(String c);
    void setFooter(String f);
    Report getReport();
}
