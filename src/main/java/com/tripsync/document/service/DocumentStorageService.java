package com.tripsync.document.service;

import jakarta.mail.Multipart;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class DocumentStorageService {

    private final Path root;

    public DocumentStorageService(@Value("${app.document.storage-dir:uploads/documents}") String storageDirectory){
        this.root = Paths.get(storageDirectory)
                .toAbsolutePath()
                .normalize();
    }
    //Paths.get(storageDirectory) turns the string into a Path.
      //.toAbsolutePath() converts a relative path like uploads/documents into a full one like /home/app/uploads/documents, resolved against the JVM's working directory. This makes the location unambiguous, even if the working directory is different from what you expect.
        //.normalize() cleans up redundant parts, removing . and resolving ... For example, /app/uploads/../uploads/./documents becomes /app/uploads/documents.

    public String store(MultipartFile file)
    {
        try{
            Files.createDirectories(root);
            String originalName = file.getOriginalFilename(); //get file name of file
            String extension =""; //to extract file extention
            if(originalName!=null) //this to prevent null file name to prevent null pointer exception
            {
                int dotIndex = originalName.lastIndexOf('.'); //finds the dot position of file name
                if(dotIndex>=0)
                {
                    extension =originalName.substring(dotIndex).replaceAll("[^A-Za-z0-9]","");
                    //extract extention from filename .replaceAll removes the characters that are not english letters or number
                }   // ^ in replace all function sign for negative regex
            }
            String storageKey = UUID.randomUUID()+extension;
            //Storage key to avoid duplicate file name we can append date also.

            Path target = root.resolve(storageKey).normalize();// Creates the Path as resolves combine the both and normalise removes unnecessary path ./../
            if(!target.startsWith(root)){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Inavlid file path");
            }
            Files.copy(file.getInputStream(),target);
            return storageKey;
        }catch(IOException exception)
        {
throw  new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Unaable to load the uploaded file");
        }
    }


    public Resource load(String storageKey){
        Path target = root.resolve(storageKey).normalize();
        if (!target.startsWith(root)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid file path");
        }
        Resource resource = new FileSystemResource(target);
        if (!resource.exists()||!resource.isReadable()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Store document file not found");
        }
        return resource;
    }

    public void delete(String storageKey){
        Path target = root.resolve(storageKey).normalize();
        if (!target.startsWith(root)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid file path");
        }
        try{
            Files.deleteIfExists(target);
        }catch (IOException exception){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Unable to delete the stored file");
        }

    }
}
