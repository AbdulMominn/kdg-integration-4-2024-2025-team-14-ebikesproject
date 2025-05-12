//package be.kdg.integration4.evalebike.service;
//import com.lowagie.text.DocumentException;
//import org.springframework.stereotype.Service;
//import org.thymeleaf.TemplateEngine;
//import org.thymeleaf.context.Context;
//import org.xhtmlrenderer.pdf.ITextRenderer;
//
//import java.io.ByteArrayOutputStream;
//import java.io.OutputStream;
//import java.util.Map;
//
//@Service
//public class PdfGenerationService {
//
//    private final TemplateEngine templateEngine;
//
//    public PdfGenerationService(TemplateEngine templateEngine) {
//        this.templateEngine = templateEngine;
//    }
//
//    public byte[] generatePdf(String templateName, Map<String, Object> dataModel) throws DocumentException {
//        Context context = new Context();
//        context.setVariables(dataModel);
//
//        String htmlContent = templateEngine.process(templateName, context);
//
//        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
//            ITextRenderer renderer = new ITextRenderer();
//            renderer.setDocumentFromString(htmlContent);
//            renderer.layout();
//            renderer.createPDF(outputStream);
//
//            return outputStream.toByteArray();
//        } catch (Exception e) {
//            throw new RuntimeException("PDF generation failed", e);
//        }
//    }
//}
