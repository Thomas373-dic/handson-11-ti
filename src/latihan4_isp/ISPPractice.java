package latihan4_isp;

import java.util.ArrayList;
import java.util.List;

// GOOD (import spesifik untuk menghindari konflik nama)
import latihan4_isp.good.PdfDocument;
import latihan4_isp.good.WordDocument;
import latihan4_isp.good.SpreadsheetDocument;
import latihan4_isp.good.ImageDocument;

import latihan4_isp.good.Readable;
import latihan4_isp.good.Printable;

public class ISPPractice {
    public static void main(String[] args) {

        /*
         * LATIHAN 4: INTERFACE SEGREGATION PRINCIPLE (ISP)
         * "A client should not be forced to depend on methods it does not use."
         */

        // =======================
        // PART 1: BAD PRACTICE
        // =======================
        System.out.println("=== BAD PRACTICE: Melanggar ISP ===\n");

        System.out.println("--- Testing PDF Document ---");
        latihan4_isp.bad.Document pdf = new latihan4_isp.bad.PdfDocument("Contract.pdf");
        pdf.read();   // PDF bisa dibaca
        pdf.print();  // PDF bisa dicetak

        System.out.println("\nTrying to edit PDF (not supported):");
        try {
            pdf.edit("New content");
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n--- Testing Image Document ---");
        latihan4_isp.bad.Document image = new latihan4_isp.bad.ImageDocument("Photo.jpg");
        image.read();  // image bisa dibaca

        System.out.println("\nTrying to print image (not supported):");
        try {
            image.print();
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("Document interface terlalu BESAR (FAT INTERFACE):");
        System.out.println("1. read() - semua dokumen butuh ✓");
        System.out.println("2. edit() - hanya Word & Spreadsheet butuh ✗");
        System.out.println("3. print() - PDF, Word, Spreadsheet butuh (Image tidak) ✗");
        System.out.println("4. calculate() - hanya Spreadsheet butuh ✗");
        System.out.println("5. resize() - hanya Image butuh ✗");
        System.out.println("\nPDF & Image dipaksa implement method yang tidak digunakan!");
        System.out.println("Banyak method yang hanya throw UnsupportedOperationException!");
        System.out.println("Interface tidak fleksibel = MELANGGAR ISP!");

        System.out.println("\n" + "=".repeat(70));

        // =======================
        // PART 2: GOOD PRACTICE
        // =======================
        System.out.println("\n=== GOOD PRACTICE: Mengikuti ISP ===\n");

        // --- Testing PDF ---
        System.out.println("--- Testing PDF Document ---");
        PdfDocument goodPdf = new PdfDocument("Contract.pdf");
        goodPdf.read();
        goodPdf.print();

        // --- Testing Word ---
        System.out.println("\n--- Testing Word Document ---");
        WordDocument word = new WordDocument("Report.docx");
        word.read();
        word.edit("Updated content for report");
        word.print();

        // --- Testing Spreadsheet ---
        System.out.println("\n--- Testing Spreadsheet Document ---");
        SpreadsheetDocument spreadsheet = new SpreadsheetDocument("Budget.xlsx");
        spreadsheet.read();
        spreadsheet.edit("A1: 1000");
        spreadsheet.calculate("SUM(A1:A10)");
        spreadsheet.print();

        // --- Testing Image ---
        System.out.println("\n--- Testing Image Document ---");
        ImageDocument goodImage = new ImageDocument("Photo.jpg");
        goodImage.read();
        goodImage.resize(800, 600);

        // --- Polymorphic Usage ---
        System.out.println("\n--- Polymorphic Usage ---");
        Readable r1 = new PdfDocument("Doc1.pdf");
        Readable r2 = new ImageDocument("Image1.jpg");
        r1.read();
        r2.read();

        // --- List Printable ---
        List<Printable> printableDocuments = new ArrayList<>();
        printableDocuments.add(new PdfDocument("Doc.pdf"));
        printableDocuments.add(new WordDocument("Report.docx"));
        printableDocuments.add(new SpreadsheetDocument("Data.xlsx"));

        System.out.println("\nPrinting all printable documents:");
        for (Printable doc : printableDocuments) {
            doc.print();
        }

        System.out.println("\n--- Keuntungan Setelah Refactoring ---");
        System.out.println("✓ Focused - Setiap interface punya capability yang spesifik");
        System.out.println("✓ Flexible - Class hanya implement method yang dibutuhkan");
        System.out.println("✓ Type-safe - Compile-time checking, bukan runtime exception");
        System.out.println("✓ Clean - Tidak ada UnsupportedOperationException");
        System.out.println("✓ Extensible - Mudah tambah tipe dokumen baru");
    }
}
