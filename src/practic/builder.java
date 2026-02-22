package practic;

import java.util.*;

class ReportStyle {
    String backgroundColor;
    String fontColor;
    int fontSize;

    public ReportStyle(String bg, String fc, int fs) {
        backgroundColor = bg;
        fontColor = fc;
        fontSize = fs;
    }
}

class Report {
    String header;
    String footer;
    String content;
    Map<String,String> sections = new LinkedHashMap<>();
    ReportStyle style;

    public void export() {
        System.out.println("HEADER: " + header);
        System.out.println("STYLE: " + style.backgroundColor + " " + style.fontColor + " " + style.fontSize);

        for(String name: sections.keySet())
            System.out.println("SECTION " + name + ": " + sections.get(name));

        System.out.println("CONTENT: " + content);
        System.out.println("FOOTER: " + footer);
    }
}

interface IReportBuilder {
    void setHeader(String h);
    void setContent(String c);
    void setFooter(String f);
    void addSection(String name,String content);
    void setStyle(ReportStyle style);
    Report getReport();
}

class TextReportBuilder implements IReportBuilder {
    private Report r = new Report();

    public void setHeader(String h){ r.header=h; }
    public void setContent(String c){ r.content=c; }
    public void setFooter(String f){ r.footer=f; }
    public void addSection(String n,String c){ r.sections.put(n,c); }
    public void setStyle(ReportStyle s){ r.style=s; }
    public Report getReport(){ return r; }
}

class HtmlReportBuilder implements IReportBuilder {
    private Report r = new Report();

    public void setHeader(String h){ r.header="<h1>"+h+"</h1>"; }
    public void setContent(String c){ r.content="<p>"+c+"</p>"; }
    public void setFooter(String f){ r.footer="<footer>"+f+"</footer>"; }
    public void addSection(String n,String c){ r.sections.put("<b>"+n+"</b>",c); }
    public void setStyle(ReportStyle s){ r.style=s; }
    public Report getReport(){ return r; }
}

class ReportDirector {
    public void construct(IReportBuilder b, ReportStyle style){
        b.setHeader("Отчет");
        b.addSection("Продажи","1000$");
        b.addSection("Клиенты","50");
        b.setContent("Основная часть");
        b.setFooter("Конец");
        b.setStyle(style);
    }
}

public class builder{
    public static void main(String[] args) {

        ReportDirector director = new ReportDirector();
        ReportStyle style = new ReportStyle("White","Black",12);

        IReportBuilder text = new TextReportBuilder();
        director.construct(text,style);
        text.getReport().export();

        IReportBuilder html = new HtmlReportBuilder();
        director.construct(html,style);
        html.getReport().export();
    }
}