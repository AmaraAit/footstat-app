package com.amara.app;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;

import com.amara.app.entities.Matchs;
import com.amara.app.service.IMatchsService;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

@SpringBootApplication
@EnableFeignClients
public class MatchsServiceApplication {
	
	public static void main(String[] args) {
		 System.setProperty("org.apache.tomcat.util.buf.UDecoder.ALLOW_ENCODED_SLASH", "true");
		SpringApplication.run(MatchsServiceApplication.class, args);

	}
	@Bean
	String getmatchsdata(IMatchsService iMatchsService) throws CsvValidationException {
		for (int j = 1; j < 12; j++) {
			try {
				String file="A ("+j+").csv";
	            ClassPathResource resource = new ClassPathResource(file);
	            InputStreamReader inputStreamReader = new InputStreamReader(resource.getInputStream());
	            
	            // Lire avec OpenCSV
	            CSVReader csvReader = new CSVReader(inputStreamReader);
	            String[] nextLine;
	            String ligne = "";
	            int i=0;
	            String[] data;
	            
	            
	            while (((nextLine = csvReader.readNext()) != null)) {
	            	if(i>0) {
	            		ligne =ligne+String.join(", ", nextLine);
	            		data = ligne.split(",");
	            		String[] dateinverse=data[1].trim().split("/");
	            		String date = dateinverse[2]+"-"+dateinverse[1]+"-"+dateinverse[0];
	            		
	                	Matchs m=new Matchs();
	                			m.setDateMatch(date.trim());
	                			m.setIdHomeTeam(data[3].trim());
	                			m.setIdAwayTeam(data[4].trim());
	                			
	                				System.out.println(m.getDateMatch()+" ****** "+m.getIdHomeTeam());
	                			
	                			
	                			if((!m.getDateMatch().contains("2023-12-19") || !m.getIdHomeTeam().contains("Istanbulspor"))&& 
	                					(!m.getDateMatch().contains("2024-09-29") || !m.getIdHomeTeam().contains("Antwerp"))&&
	                					(!m.getDateMatch().contains("2024-12-14") || !m.getIdHomeTeam().contains("Union Berlin"))&&
	                					(!m.getDateMatch().contains("2022-01-15") || !m.getIdHomeTeam().contains("Oud"))&&
	                					(!m.getDateMatch().contains("2022-10-23") || !m.getIdHomeTeam().contains("Standard"))
	                					) {
	                				m.setGHtHoTe(Integer.parseInt(data[8].trim()));
		                			m.setGHtAwTe(Integer.parseInt(data[9].trim()));
		                			m.setGTtHoTe(Integer.parseInt(data[5].trim()));
		                			m.setGTtAwTe(Integer.parseInt(data[6].trim()));
		                			iMatchsService.insMatchs(m);
	                			}else {
	                				continue;
	                			}
	                			
	                	
	                    System.out.println("Ligne : date  "+date+" : " +data[3]+"  "+data[5]+" - ("+data[8]+":"+data[9]+") - " +data[6]+" "+data[4]);
	                    ligne=null;
	                    data=null;
	            	}
	            	i+=1;
	            	
	            }

	            csvReader.close();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
			
		}
			return "done .";
	}

}
