package com.erhemunerar.domain.utils;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.erhemunerar.domain.pesquisa.Cargo;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.csv.QuoteMode;
import org.springframework.web.multipart.MultipartFile;


public class CSVHelper {
  public static String TYPE = "text/csv";
  static String[] HEADERs = {"Codigo do Cargo", "Nome do Cargo", "Descricao"};

  public static boolean hasCSVFormat(MultipartFile file) {
    if (TYPE.equals(file.getContentType())
    		|| file.getContentType().equals("application/vnd.ms-excel")) {
      return true;
    }

    return false;
  }

  public static List<Cargo> csvToCargos(InputStream is) {
    try (BufferedReader fileReader = new BufferedReader(new InputStreamReader(is, "ISO-8859-1"));
        CSVParser csvParser = new CSVParser(fileReader,
            CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim().withDelimiter(';'));) {

      List<Cargo> cargos = new ArrayList<>();

      Iterable<CSVRecord> csvRecords = csvParser.getRecords();
      for (CSVRecord csvRecord : csvRecords) {
        Cargo cargo = new Cargo();
        cargo.setCodigo(strToUtf8(csvRecord.get("Codigo do Cargo").toString()));
        cargo.setNome(strToUtf8(csvRecord.get("Nome do Cargo").toString()));
        cargo.setDescricao(strToUtf8(csvRecord.get("Descricao").toString()));
        cargo.setCreatedAt(LocalDateTime.now());

    	  cargos.add(cargo);
      }

      return cargos;
    } catch (IOException e) {
      throw new RuntimeException("fail to parse CSV file: " + e.getMessage());
    }
  }

  public static String strToUtf8(String rawString){
    
    ByteBuffer buffer = StandardCharsets.UTF_8.encode(rawString); 

    String utf8EncodedString = StandardCharsets.UTF_8.decode(buffer).toString();

    return utf8EncodedString;
  }

  /*
  public static ByteArrayInputStream tutorialsToCSV(List<DeveloperTutorial> developerTutorialList) {
    final CSVFormat format = CSVFormat.DEFAULT.withQuoteMode(QuoteMode.MINIMAL);

    try (ByteArrayOutputStream out = new ByteArrayOutputStream();
        CSVPrinter csvPrinter = new CSVPrinter(new PrintWriter(out), format);) {
      for (DeveloperTutorial developerTutorial : developerTutorialList) {
        List<String> data = Arrays.asList(
              String.valueOf(developerTutorial.getId()),
              developerTutorial.getTitle(),
              developerTutorial.getDescription(),
              String.valueOf(developerTutorial.isPublished())
            );

        csvPrinter.printRecord(data);
      }

      csvPrinter.flush();
      return new ByteArrayInputStream(out.toByteArray());
    } catch (IOException e) {
      throw new RuntimeException("fail to import data to CSV file: " + e.getMessage());
    }
  }
  */
}
