package com.bookstore.report;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.json.support.Status;
import net.masterthought.cucumber.presentation.PresentationMode;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReportBuilder {

    @Test
    public void buildReport() {
        File reportOutputDirectory = new File("target");
        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/cucumber-reports/report.json");

        String buildNumber = "1";
        String projectName = "bookstore-api-automation";

        Configuration configuration = new Configuration(reportOutputDirectory, projectName);

        configuration.addPresentationModes(PresentationMode.RUN_WITH_JENKINS);

        configuration.setNotFailingStatuses(Collections.singleton(Status.SKIPPED));
        configuration.setBuildNumber(buildNumber);

        configuration.addClassifications("Platform", "Windows");

        net.masterthought.cucumber.ReportBuilder reportBuilder = new net.masterthought.cucumber.ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();

        openHtmlReport();
    }

    public static void openHtmlReport () {
        try {
            File htmlFile = new File("target\\cucumber-html-reports\\overview-features.html");
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(htmlFile.toURI());
            } else {
                System.out.println("Desktop API is not supported on this system.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
