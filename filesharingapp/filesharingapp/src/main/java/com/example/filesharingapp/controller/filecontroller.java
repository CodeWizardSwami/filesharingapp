package com.example.filesharingapp.controller;
import java.util.Map;

import java.util.concurrent.ConcurrentHashMap;
import org.springframework.ui.Model;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.example.filesharingapp.model.FileModel;

import com.example.filesharingapp.service.FileService;




@Controller
@RequestMapping("/files")

public class filecontroller{

    @Autowired
    private FileService fileService;

    // 1. Static In-Memory Storage for Demo: username -> password
    private static final Map<String, String> userStorage = new ConcurrentHashMap<>();

    // Initialize with a default user for testing
    static {
        userStorage.put("testuser", "password");
    }
    // >>>>> DECLARATION यहाँ समाप्त होता है <<<<<
@GetMapping("/login") 
    public String login() {
        
        return "home";
    }

@PostMapping("/user/login")
    public ResponseEntity<String> userLogin(@RequestParam("username") String username, @RequestParam("password") String password) {
        
        String storedPassword = userStorage.get(username);
        
        // Check if the username exists AND the provided password matches the stored password
        if (storedPassword != null && storedPassword.equals(password)) {
            // Successful login!
            
            return ResponseEntity.ok("/files/home"); 
        } else {
            // Failed login
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password.");
        }
    }

    // --- UPDATED: Handle User Signup ---
    @PostMapping("/user/signup")
    public ResponseEntity<String> userSignup(@RequestParam("username") String username, @RequestParam("password") String password) {
        
        if (userStorage.containsKey(username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already taken.");
        }
        
        // Store the new user credentials in the in-memory map
        userStorage.put(username, password);
        
        // Successful signup. 
        return ResponseEntity.ok("Signup successful. Please log in.");
    }


@GetMapping("/home")
public String index(Model model){
    model.addAttribute("files", fileService.getAll());
    return "list_file";
}

   @PostMapping("/upload")
public String postMethodName(@RequestParam("file") MultipartFile file,@RequestParam("uploadedBy") String uploadedBy) throws IOException{
    fileService.uploadFile(file, uploadedBy);
    return "redirect:/files/home";
}


       @GetMapping("/share/{id}")
    public String shareFile(@PathVariable("id") int id, Model model) {
        ResponseEntity<?> fileModel = fileService.shareFile(id);
        if(fileModel.hasBody()) {
            String currentUrl = ServletUriComponentsBuilder.fromCurrentRequestUri().toUriString();
            model.addAttribute("shareUrl", currentUrl);                       
            model.addAttribute("file", fileModel.getBody());
            return "share-files"; 
        }
        else {
            return "redirect:/file/";
        }
    }


@PostMapping("/delete/{id}")
public String deleteFile(@PathVariable int id) {
    ResponseEntity<?> response = fileService.deleteFile(id);
   
    if (response.getStatusCode().is2xxSuccessful()) {
        return "redirect:/files/home";
    } else {
        return "redirect:/files/home?error=deletefailed";
    }
}



 @GetMapping("/download/{id}")
     public ResponseEntity<?> downloadFile(@PathVariable("id") int id) {
        return fileService.getFile(id);
    }


@GetMapping("/share")
public String share(Model model){
    return "share-files";
}




}
