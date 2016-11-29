package com.infotreco.model;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import com.infotreco.model.Consulta;
import com.infotreco.model.Dentista;
import com.infotreco.model.Paciente;
import com.infotreco.repository.ConsultaDAO;
import com.infotreco.repository.DAO;
import com.itextpdf.*;

public class GerarPDF {

	public static void main(String[] args) throws Exception {

	}

	public void GeraPDF() {

		Document document = new Document();

		try {
			PdfWriter.getInstance(document, new FileOutputStream("D://Java//Spring Projects//maven.1480053031146//Infotreco//src//pdf//Relatorio.pdf"));
			document.open();
			
			

			// adicionando um parágrafo ao documento

			document.add(new Paragraph("Relatórios"));
			

			
			PdfPTable table = new PdfPTable(3);
			
			PdfPCell header = new PdfPCell(new Paragraph("Consultas"));
			
			header.setColspan(3);
			
			table.addCell(header); 
			
			table.addCell("abstract");
			
			table.addCell("extends");
			
			table.addCell("import");
			
			table.addCell("while");
			
			table.addCell("if");
			
			table.addCell("switch");
			
			document.add(table);

		} catch (DocumentException de) {

			System.err.println(de.getMessage());
			
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		document.close();
	}

}
/*
 * Document doc = null;
 * 
 * OutputStream os = null;
 * 
 * try { // cria o documento tamanho A4, margens de 2,54cm doc = new
 * Document(PageSize.A4, 72, 72, 72, 72);
 * 
 * // cria a stream de saída
 * 
 * os = new FileOutputStream("out.pdf");
 * 
 * // associa a stream de saída ao
 * 
 * PdfWriter.getInstance(doc, os);
 * 
 * // abre o documento
 * 
 * doc.open();
 * 
 * // adiciona o texto ao PDF
 * 
 * Paragraph p = new Paragraph("Meu primeiro arquivo PDF!");
 * 
 * doc.add(p);
 * 
 * } finally {
 * 
 * if (doc != null) { // fechamento do documento doc.close(); }
 * 
 * if (os != null) { // fechamento da stream de saída os.close(); } } }
 */
