package com.haneesha.pdfmerger.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class PdfService {

    public File mergePdfs(
            MultipartFile file1,
            MultipartFile file2
    ) throws IOException {

        PDFMergerUtility merger =
                new PDFMergerUtility();

        File tempFile1 =
                File.createTempFile("pdf1", ".pdf");

        File tempFile2 =
                File.createTempFile("pdf2", ".pdf");

        file1.transferTo(tempFile1);
        file2.transferTo(tempFile2);

        merger.addSource(tempFile1);
        merger.addSource(tempFile2);

        File mergedFile =
                new File("merged.pdf");

        merger.setDestinationFileName(
                mergedFile.getAbsolutePath()
        );

        merger.mergeDocuments(null);

        return mergedFile;
    }
}