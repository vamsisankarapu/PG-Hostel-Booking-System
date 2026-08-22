package com.example.hostelmanagement.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
@Controller
public class ImageController {
	
	@Value("${app.upload.dir}")
	private String folderPath;
	
	@GetMapping("/uploadpic")
	public String uploadForm()
	{
		return "uploadpic";
	}
	@PostMapping("/upload")
	public String upload(@RequestParam("file") MultipartFile file,@RequestParam("folder")  String FolderName,Model model)
	{
		try {
			File folder=new File(folderPath,FolderName);
			if(!folder.exists())
			{
				folder.mkdirs();
			}
			
			File dest=new File(folder,file.getOriginalFilename());
			file.transferTo(dest);
			
			model.addAttribute("message", "Image uploaded successfully!");
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return "status";
	}
	
	
	 @GetMapping("/photos")
	    public String viewPhotos(@RequestParam String location,Model model) {
		 File folder = new File(folderPath, location);
	     List<String> imageNames = new ArrayList<>();

	     if (folder.exists()) {
	         String[] files = folder.list();
	         if (files != null) {
	             imageNames.addAll(Arrays.asList(files));
	         }
	     }

	     model.addAttribute("imageNames", imageNames);
	     model.addAttribute("folderName", location); // JSP needs this to build image URLs
	     return "Image";
	    }
	 @GetMapping("/images/{folderName}/{fileName}")
	 @ResponseBody
	 public ResponseEntity<Resource> getImage(@PathVariable String folderName, @PathVariable String fileName) throws IOException
	 
	 {
		 File file=new File(new File(folderPath,folderName),fileName);
		 if(!file.exists())
		 {
			 return ResponseEntity.notFound().build();
		 }
		 Resource resource = new UrlResource(file.toURI());
		 return ResponseEntity.ok()
	             .contentType(MediaType.IMAGE_JPEG)
	             .body(resource);
		 
	 }

}
