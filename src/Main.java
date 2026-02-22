import java.io.FileWriter;
import java.io.IOException;

class Logger {
    private static Logger instance; // единственный объект
    private String file = "log.txt";

    private Logger() { } // приватный конструктор

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(message + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class Report {
    String header, content, footer;
    public String toString() {
        return header + "\n" + content + "\n" + footer;
    }
}

interface ReportBuilder {
    void setHeader(String h);
    void setContent(String c);
    void setFooter(String f);
    Report getReport();
}

class TextReportBuilder implements ReportBuilder {
    private Report report = new Report();
    public void setHeader(String h) { report.header = h; }
    public void setContent(String c) { report.content = c; }
    public void setFooter(String f) { report.footer = f; }
    public Report getReport() { return report; }
}

class ReportDirector {
    public Report makeReport(ReportBuilder builder, String h, String c, String f) {
        builder.setHeader(h);
        builder.setContent(c);
        builder.setFooter(f);
        return builder.getReport();
    }
}

class Weapon {
    String name; int damage;
    Weapon(String n, int d) { name = n; damage = d; }
    public Weapon clone() { return new Weapon(name, damage); }
}

class Character {
    int health;
    Weapon weapon;

    public Character clone() {
        Character copy = new Character();
        copy.health = health;
        copy.weapon = weapon.clone();
        return copy;
    }
}

public class Main {
    public static void main(String[] args) {

        Logger log1 = Logger.getInstance();
        Logger log2 = Logger.getInstance();
        log1.log("Программа запущена");
        System.out.println("Singleton: один объект? " + (log1 == log2));


        ReportDirector director = new ReportDirector();
        Report report = director.makeReport(new TextReportBuilder(),
                "Заголовок", "Содержимое", "Подвал");
        System.out.println("\nОтчёт:\n" + report);


        Character hero = new Character();
        hero.health = 100;
        hero.weapon = new Weapon("Меч", 20);

        Character cloneHero = hero.clone();
        cloneHero.weapon.damage = 30; // изменили копию

        System.out.println("\nОригинал урон: " + hero.weapon.damage);
        System.out.println("Клон урон: " + cloneHero.weapon.damage);
    }
}
