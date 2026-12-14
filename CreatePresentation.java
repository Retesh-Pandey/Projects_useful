import org.apache.poi.xslf.usermodel.*;

import java.awt.Color;
import java.io.FileOutputStream;

public class CreatePresentation {
    public static void main(String[] args) throws Exception {
        try (XMLSlideShow ppt = new XMLSlideShow()) {
            ppt.setPageSize(new java.awt.Dimension(960, 540));

            // Title slide
            XSLFSlide titleSlide = ppt.createSlide();
            addText(titleSlide, "The Future of Clean Energy",
                    70, 150, 820, 70, 32, Color.BLACK);
            addText(titleSlide, "Presented by Alex Morgan",
                    72, 235, 820, 40, 18, new Color(80, 80, 80));

            // Content slide
            XSLFSlide contentSlide = ppt.createSlide();
            addText(contentSlide, "Why clean energy matters",
                    60, 50, 840, 55, 28, new Color(20, 90, 70));
            addText(contentSlide,
                    "• Reduces greenhouse gas emissions\n" +
                    "• Creates new jobs and industries\n" +
                    "• Makes energy supplies more sustainable",
                    90, 150, 780, 220, 22, Color.BLACK);

            try (FileOutputStream out =
                         new FileOutputStream("clean-energy-presentation.pptx")) {
                ppt.write(out);
            }
        }
    }

    private static void addText(
            XSLFSlide slide, String text,
            int x, int y, int width, int height,
            int fontSize, Color color) {

        XSLFTextBox box = slide.createTextBox();
        box.setAnchor(new java.awt.Rectangle(x, y, width, height));

        XSLFTextRun run = box.addNewTextParagraph().addNewTextRun();
        run.setText(text);
        run.setFontSize(fontSize);
        run.setFontColor(color);
        run.setFontFamily("Arial");
    }
}