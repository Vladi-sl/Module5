package hw;

class Report {
    String header;
    String content;
    String footer;

    public void show() {
        System.out.println(header);
        System.out.println(content);
        System.out.println(footer);
    }
}

interface IReportBuilder {
    void setHeader(String header);
    void setContent(String content);
    void setFooter(String footer);
    Report getReport();
}

class TextReportBuilder implements IReportBuilder {
    private Report report = new Report();

    public void setHeader(String header) {
        report.header = "TEXT HEADER: " + header;
    }

    public void setContent(String content) {
        report.content = "TEXT CONTENT: " + content;
    }

    public void setFooter(String footer) {
        report.footer = "TEXT FOOTER: " + footer;
    }

    public Report getReport() {
        return report;
    }
}

class HtmlReportBuilder implements IReportBuilder {
    private Report report = new Report();

    public void setHeader(String header) {
        report.header = "<h1>" + header + "</h1>";
    }

    public void setContent(String content) {
        report.content = "<p>" + content + "</p>";
    }

    public void setFooter(String footer) {
        report.footer = "<footer>" + footer + "</footer>";
    }

    public Report getReport() {
        return report;
    }
}

class ReportDirector {
    public void construct(IReportBuilder builder) {
        builder.setHeader("Заголовок");
        builder.setContent("Содержимое отчета");
        builder.setFooter("Подвал");
    }
}

public class builder {
    public static void main(String[] args) {

        ReportDirector director = new ReportDirector();

        IReportBuilder textBuilder = new TextReportBuilder();
        director.construct(textBuilder);
        Report textReport = textBuilder.getReport();
        textReport.show();

        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        director.construct(htmlBuilder);
        Report htmlReport = htmlBuilder.getReport();
        htmlReport.show();
    }
}
