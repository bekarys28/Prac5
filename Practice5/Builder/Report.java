package Practice5.Builder;

public class Report {
    String header;
    String content;
    String footer;

    public String show(){
        return header + "\n" + content + "\n" + footer;
    }
}