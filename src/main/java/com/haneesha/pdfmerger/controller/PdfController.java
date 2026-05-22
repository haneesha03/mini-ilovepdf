package com.haneesha.pdfmerger.controller;

import com.haneesha.pdfmerger.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;

@RestController
@CrossOrigin("*")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @PostMapping("/merge")
    public ResponseEntity<InputStreamResource> mergePdf(
            @RequestParam("file1")
            MultipartFile file1,

            @RequestParam("file2")
            MultipartFile file2
    ) throws Exception {

        File mergedFile =
                pdfService.mergePdfs(file1, file2);

        InputStreamResource resource =
                new InputStreamResource(
                        new FileInputStream(mergedFile)
                );

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=merged.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}