import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.io.IOException;


public class SimpleReport {
    public static void main(String[] args) throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        PDPageContentStream content = new PDPageContentStream(document, page);

        PDImageXObject image = PDImageXObject.createFromFile("img/header.png", document);
        content.drawImage(image, 70, 700, 175, 40);

        content.beginText();
        content.setFont(PDType1Font.HELVETICA, 18);
        content.newLineAtOffset(70, 750);
        content.showText("Student Grades Report");
        content.endText();

        float startX = 70;
        float startY = 600;
        float columnSpacing = 150;

        content.beginText();
        content.setFont(PDType1Font.HELVETICA_BOLD, 14);
        content.newLineAtOffset(startX, startY);
        content.showText("Nombre");
        content.newLineAtOffset(columnSpacing, 0);
        content.showText("Curso");
        content.newLineAtOffset(columnSpacing, 0);
        content.showText("Calificación");
        content.endText();

        float dataY = startY - 30;
        float dataX = startX;

        for (Students s : Datos.data) {
            content.beginText();
            content.setFont(PDType1Font.HELVETICA, 12);
            content.newLineAtOffset(dataX, dataY);
            content.showText(s.getName());
            content.newLineAtOffset(columnSpacing, 0);
            content.showText(s.getCourse());
            content.newLineAtOffset(columnSpacing, 0);
            content.showText(String.valueOf(s.getGrade()));
            content.endText();
            dataY -= 20;


            content.beginText();
            content.setFont(PDType1Font.HELVETICA, 12);
            content.newLineAtOffset(dataX, dataY);
            content.endText();

            /*ChartUtils.saveChartAsPNG(new File("chart.png"), chart, 500, 300);
            PDImageXObject chartImage = PDImageXObject.createFromFile("chart.png", document);
            content.drawImage(chartImage, 70, 200, 500, 300);*/
        }

        content.close();
        document.save("src/Students.pdf");
        document.close();
 }
    }



