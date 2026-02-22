package practic;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

enum LogLevel {
    INFO,
    WARNING,
    ERROR
}

class Logger {

    private static Logger instance;
    private LogLevel currentLevel = LogLevel.INFO;
    private String filePath = "log.txt";

    private Logger() {}

    public static synchronized Logger getInstance() {
        if (instance == null)
            instance = new Logger();
        return instance;
    }

    public void setLogLevel(LogLevel level) {
        this.currentLevel = level;
    }

    public void loadConfig(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            filePath = br.readLine();
            currentLevel = LogLevel.valueOf(br.readLine());
        } catch (Exception e) {
            System.out.println("Ошибка загрузки конфигурации");
        }
    }

    public synchronized void log(String message, LogLevel level) {
        if (level.ordinal() < currentLevel.ordinal())
            return;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {

            String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
            bw.write("[" + time + "][" + level + "] " + message);
            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class LogReader {
    public static void read(String path, LogLevel level) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains(level.toString()))
                    System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println("Ошибка чтения логов");
        }
    }
}

public class singleton {
    public static void main(String[] args) {

        Logger logger = Logger.getInstance();
        logger.setLogLevel(LogLevel.INFO);

        Runnable task = () -> {
            Logger log = Logger.getInstance();
            log.log("Поток пишет INFO", LogLevel.INFO);
            log.log("Поток пишет WARNING", LogLevel.WARNING);
            log.log("Поток пишет ERROR", LogLevel.ERROR);
        };

        new Thread(task).start();
        new Thread(task).start();
        new Thread(task).start();

        try { Thread.sleep(1000); } catch (Exception e) {}

        System.out.println("ERROR");
        LogReader.read("log.txt", LogLevel.ERROR);
    }
}