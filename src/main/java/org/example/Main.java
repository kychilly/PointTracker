package org.example;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.*;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.ServiceAccountCredentials;

import java.io.FileInputStream;
import java.util.Arrays;
import java.util.List;

public class SheetUpdater {
    private static final String APPLICATION_NAME = "Point Tracker";
    private static final String SPREADSHEET_ID = "YOUR_SPREADSHEET_ID";
    private static final String RANGE = "Sheet1!A:B";

    public static void main(String[] args) throws Exception {
        // Load service account credentials
        FileInputStream serviceAccountStream = new FileInputStream("path/to/your/service-account.json");
        ServiceAccountCredentials credentials = ServiceAccountCredentials.fromStream(serviceAccountStream)
                .createScoped(List.of("https://www.googleapis.com/auth/spreadsheets"));

        Sheets service = new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials)
        ).setApplicationName(APPLICATION_NAME).build();

        // Example: Add points
        List<List<Object>> values = Arrays.asList(
                Arrays.asList("Alice", 10),
                Arrays.asList("Bob", 20)
        );
        ValueRange body = new ValueRange().setValues(values);

        service.spreadsheets().values()
                .append(SPREADSHEET_ID, RANGE, body)
                .setValueInputOption("RAW")
                .execute();

        System.out.println("Points updated successfully!");
    }
}
