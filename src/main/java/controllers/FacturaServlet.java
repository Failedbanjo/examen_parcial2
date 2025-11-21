package controllers;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;
import java.io.IOException;
import java.awt.Color;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
@WebServlet("/generar-factura")
public class FacturaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");

        if (detalleCarro == null || detalleCarro.getItem().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/ver-carro");
            return;
        }

        double subtotal = detalleCarro.getTotal();
        double iva = subtotal * 0.15;
        double totalFinal = subtotal + iva;

        resp.setContentType("application/pdf");
        resp.setHeader("Content-Disposition", "attachment; filename=\"factura_compra.pdf\"");

        try {
            Document document = new Document();
            PdfWriter.getInstance(document, resp.getOutputStream());
            document.open();

            Paragraph title = new Paragraph("Factura de Compra", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.BLACK));
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.addCell("Producto");
            table.addCell("Precio Unit.");
            table.addCell("Cantidad");
            table.addCell("Subtotal Item");

            for (ItemCarro item : detalleCarro.getItem()) {
                table.addCell(item.getProducto().getNombreProducto());
                table.addCell(String.format("$ %.2f", item.getProducto().getPrecio()));
                table.addCell(String.valueOf(item.getCantidad()));
                table.addCell(String.format("$ %.2f", item.getSubtotal()));
            }
            document.add(table);
            document.add(new Paragraph(" "));

            Paragraph pTotal = new Paragraph(String.format("Total Final (inc. IVA): $ %.2f", totalFinal));
            pTotal.setAlignment(Element.ALIGN_RIGHT);
            document.add(pTotal);

            document.close();
        } catch (DocumentException e) {
            throw new IOException(e.getMessage());
        }
    }
}