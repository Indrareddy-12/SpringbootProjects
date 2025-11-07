package com.exam.MappingProject;

import com.exam.MappingProject.FileHandling.FileDownload;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.core.util.Json;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Iterator;
import java.util.Map;

@SpringBootApplication
public class MappingProjectApplication implements CommandLineRunner {

    @Autowired
    FileDownload download;

	public static void main(String[] args) {
		SpringApplication.run(MappingProjectApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Started ....");
        ObjectMapper mapper = new ObjectMapper();
        String json = "{ \"name\": \"Indra\", \"age\": 25, \"skills\": [\"Java\",\"Spring\"] }";
       jsonPrint(json,mapper);



    }
      public static  void jsonPrint(String json,ObjectMapper mapper) throws JsonProcessingException {

           JsonNode root=mapper.readTree(json);


           ObjectNode obj=(ObjectNode) root;

           obj.put("ramu",3);

           obj.remove("name");

           obj.put("email","indra@gmail.com");


          String output=mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);

          System.out.print(output);


           Iterator<Map.Entry<String, JsonNode>> fields=root.fields();

            while(fields.hasNext())
            {
                Map.Entry<String,JsonNode> field=fields.next();

                System.out.println(field.getKey()+" "+field.getValue());

            }
    }
}
