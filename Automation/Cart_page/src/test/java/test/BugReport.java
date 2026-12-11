package test;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BugReport {

    static List<String> bugs = new ArrayList<>();

    public static void addBug(
            String title,
            String expected,
            String actual,
            String severity,
            String priority,
            String screenshot
    ) {
        String bug = """
            <div class="bug">
                <h2>%s</h2>
                <p><b>Expected:</b> %s</p>
                <p><b>Actual:</b> %s</p>
                <p><b>Severity:</b> %s</p>
                <p><b>Priority:</b> %s</p>
                <p><b>Evidence:</b> %s</p>
                <img src="%s" width="500">
            </div>
            """.formatted(
                title, expected, actual,
                severity, priority, screenshot, screenshot
        );

        bugs.add(bug);
    }

    public static void generateReport() throws IOException {

        String html = """
            <html>
            <head>
                <title>NovaMart Bug Report</title>
                <style>
                    body { font-family: Arial; margin: 30px; }
                    .bug {
                        border: 1px solid #ccc;
                        padding: 20px;
                        margin-bottom: 20px;
                    }
                </style>
            </head>
            <body>
                <h1>NovaMart - Bug Report</h1>
                <h3>Total Bugs: %d</h3>
                %s
            </body>
            </html>
            """.formatted(bugs.size(), String.join("\n", bugs));

        try (FileWriter writer = new FileWriter("BugReport.html")) {
            writer.write(html);
        }

        System.out.println("Bug Report Generated: BugReport.html");
    }
}
