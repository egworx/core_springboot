package org.egworx.core_springboot.repository.file;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.egworx.core_springboot.exception.FileReadException;
import org.springframework.stereotype.Repository;

@Repository
public class CoreRepositoryFile {
	public String getFilesystemFile(String path) {
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			StringBuilder contents = new StringBuilder();
			String line;
            
			while ((line = br.readLine()) != null) {
                contents.append(line).append(System.lineSeparator());
            }
            
			return contents.toString();
        } catch (IOException e) {
        	// Catch the checked IOException and re-throw as an unchecked exception
            throw new FileReadException("Failed to read file: " + path, e);
        }
	}
}