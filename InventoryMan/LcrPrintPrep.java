/*
 * IndentPrintPrep.java
 * 
 * Copyright (c) 2012 Supin P Surendran <supinps@gmail.com>.
 * 
 * This file is part of InventoryMan.
 * 
 * InventoryMan is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * InventoryMan is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with InventoryMan.  If not, see <http ://www.gnu.org/licenses/>.
 */

package InventoryMan;

import com.itextpdf.text.*;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.*;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Supin P Surendran <supinps@gmail.com>
 */
public class LcrPrintPrep {

    public LcrPrintPrep() {
        initComponents();
    }
    /**
     * Initializing Components required for the preparation of
     * Document
     */
    private void initComponents() {
        try {
            FILE = System.getProperty("java.io.tmpdir")+System.getProperty("file.separator")+"lcr.pdf";

            big = new Font(FontFamily.TIMES_ROMAN, 20);
            normal = new Font(FontFamily.TIMES_ROMAN, 12);
            normalBold = new Font(FontFamily.TIMES_ROMAN, 12, Font.BOLD | Font.UNDERLINE);
            small = new Font(FontFamily.TIMES_ROMAN, 10);
            newLine=new Paragraph(new Phrase("\n"));
            
            document = new Document();
            docWriter = PdfWriter.getInstance(document, new FileOutputStream(FILE));
            Rectangle rc=new Rectangle(36, 54, 559, 788);
            rc.setBorder(Rectangle.LEFT|Rectangle.RIGHT|Rectangle.TOP|Rectangle.BOTTOM);
            docWriter.setBoxSize("art",rc);
            footer=new Footer();
            docWriter.setPageEvent(footer);
            document.open();
            document.setPageSize(PageSize.A4);
            document.setMargins(20, 20, 20, 20);

            addHeader();
            addTitle();
            Csl=new PdfPCell(new Phrase("Sl No.",normal));
            Cname=new PdfPCell(new Phrase("Description",normal));
            Cpcs=new PdfPCell(new Phrase("PCS",normal));
            Cbndle=new PdfPCell(new Phrase("Bundles",normal));
            Cqty=new PdfPCell(new Phrase("Quantity",normal));
            Cremarks=new PdfPCell(new Phrase("Remarks",normal));
            items = new PdfPTable(6);
            items.setWidthPercentage(100);
            try {
                items.setWidths(new float[]{9.42f, 51.17f, 21.96f, 24.34f, 26.99f, 36.25f});
            } catch (DocumentException ex) {
                Logger.getLogger(LcrPrintPrep.class.getName()).log(Level.SEVERE, null, ex);
            }
            addItems();
            items.setHeaderRows(1);
        }
        catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error Occured !");
            ex.printStackTrace();
        }
    }
    /**
     * To create the Header of the Document
     */
    private void addHeader() {
        header=new PdfPTable(2);
            header.setWidthPercentage(100);
            tin=new PdfPCell(new Phrase("TIN : 32040686092",small));
            cst=new PdfPCell(new Phrase("C.S.T : 04 06 C 115086",small));
            tin.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_LEFT);
            tin.setBorder(0);
            cst.setBorder(0);
            cst.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_RIGHT);
            header.addCell(tin);
            header.addCell(cst);
        try {
            document.add(header);
        } catch (DocumentException ex) {
            Logger.getLogger(LcrPrintPrep.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    /**
     * To create the Title of the Document
     */
    private void addTitle() {
        container=new Paragraph();
        title=new Paragraph("Kerala State Coir Corporation Ltd",big);
        title.setAlignment(Paragraph.ALIGN_CENTER);
        address=new Paragraph("P.B No 191,  Vazhichery Ward, Alappuzha\nPin Code : 688 001",normal);
        address.setAlignment(Paragraph.ALIGN_CENTER);
        INDENT=new Paragraph("Indent",normalBold);
        INDENT.setAlignment(Paragraph.ALIGN_CENTER);

        container.add(title);
        container.add(address);
        container.add(INDENT);
        try {
            document.add(container);
            document.add(newLine);
        } catch (DocumentException ex) {
            Logger.getLogger(LcrPrintPrep.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    /**
     * To add the Indent Entries to the Document
     * @param customer customer name
     * @param oNo  order number
     * @param oDate order date
     * @param dMode Despatch Mode
     * @param lNo LCR Number
     * @param lDate LCR Date
     * @param iNo indent number
     * @param iDate indent date
     */
    public void addEntry(String customer,String oNo,String oDate,String dMode,String lNo,String lDate,String iNo,String iDate) {
        entry=new PdfPTable(4);
        entry.setWidthPercentage(100);
        try {
            entry.setWidths(new float[]{28.82f, 95.00f, 22.23f,23.71f});
        } catch (DocumentException ex) {
            Logger.getLogger(LcrPrintPrep.class.getName()).log(Level.SEVERE, null, ex);
        }

        first=new PdfPCell();
        first.setBorder(PdfPCell.NO_BORDER);
        second=new PdfPCell();
        second.setBorder(PdfPCell.NO_BORDER);
        third=new PdfPCell();
        third.setBorder(PdfPCell.NO_BORDER);
        fourth=new PdfPCell();
        fourth.setBorder(PdfPCell.NO_BORDER);

        //First Row
        first.setPhrase(new Phrase("To",normal));
        second.setPhrase(new Phrase("",normal));
        third.setPhrase(new Phrase("LCR No",normal));
        fourth.setPhrase(new Phrase("lNo",normal));
        entry.addCell(first);
        entry.addCell(second);
        entry.addCell(third);
        entry.addCell(fourth);

        //Second Row
        first.setPhrase(new Phrase("",normal));
        second.setPhrase(new Phrase(customer,normal));
        third.setPhrase(new Phrase("Date",normal));
        fourth.setPhrase(new Phrase(lDate,normal));
        entry.addCell(first);
        entry.addCell(second);
        entry.addCell(third);
        entry.addCell(fourth);

        //Third Row
        first.setPhrase(new Phrase("Order No",normal));
        second.setPhrase(new Phrase(oNo,normal));
        third.setPhrase(new Phrase("IWO No",normal));
        fourth.setPhrase(new Phrase(iNo,normal));
        entry.addCell(first);
        entry.addCell(second);
        entry.addCell(third);
        entry.addCell(fourth);

        //Fourth Row
        first.setPhrase(new Phrase("Order Date",normal));
        second.setPhrase(new Phrase(oDate,normal));
        third.setPhrase(new Phrase("IWO Date",normal));
        fourth.setPhrase(new Phrase(iDate,normal));
        entry.addCell(first);
        entry.addCell(second);
        entry.addCell(third);
        entry.addCell(fourth);

        //Fifth Row
        first.setPhrase(new Phrase("Despatch Mode",normal));
        second.setPhrase(new Phrase(dMode,normal));
        third.setPhrase(new Phrase("",normal));
        fourth.setPhrase(new Phrase("",normal));
        entry.addCell(first);
        entry.addCell(second);
        entry.addCell(third);
        entry.addCell(fourth);

        try {
            document.add(entry);
            document.add(newLine);
        } catch (DocumentException ex) {
            Logger.getLogger(LcrPrintPrep.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    /**
     * Initializes items table
     */
    private void addItems() {
        items.addCell(Csl);
        items.addCell(Cname);
        items.addCell(Cpcs);
        items.addCell(Cbndle);
        items.addCell(Cqty);
        items.addCell(Cremarks);
    }
    /**
     * To add Indent Items to the Document
     * @param sl Serial No of items
     * @param name Name of the item
     * @param pcs No Pieces
     * @param bndle No Bundles
     * @param qty Quantity of the item
     * @param rmks Remarks about the item, if any
     */
    public void newItem(String sl,String name,String pcs,String bndle,String qty,String rmks) {
        Csl.setPhrase(new Phrase(sl));
        Cname.setPhrase(new Phrase(name));
        Cpcs.setPhrase(new Phrase(pcs));
        Cbndle.setPhrase(new Phrase(bndle));
        Cqty.setPhrase(new Phrase(qty));
        Cremarks.setPhrase(new Phrase(rmks));
        addItems();
    }
    public void writeItems() {
        try {
            document.add(items);
            document.add(newLine);
            document.add(newLine);
            Paragraph sig=new Paragraph(new Phrase("For Kerala State Coir Corporation Ltd.",new Font(FontFamily.TIMES_ROMAN, 12, Font.BOLD)));
            sig.setAlignment(Paragraph.ALIGN_RIGHT);
            document.add(sig);  
            document.add(newLine);
            document.add(newLine);
            addFooter();
            document.close();
        } catch (DocumentException ex) {
            Logger.getLogger(LcrPrintPrep.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    private void addFooter() {
         try {
            PdfPTable ver = new PdfPTable(3);
            ver.setWidthPercentage(100);
            PdfPCell prep=new PdfPCell(new Phrase("Prepared By"));
            PdfPCell chk=new PdfPCell(new Phrase("Checked By"));
            PdfPCell hod=new PdfPCell(new Phrase("Authorised Signatury"));
            prep.setBorder(PdfPCell.NO_BORDER);
            prep.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            chk.setBorder(PdfPCell.NO_BORDER);
            chk.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            hod.setBorder(PdfPCell.NO_BORDER);
            hod.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            ver.addCell(prep);
            ver.addCell(chk);
            ver.addCell(hod);
            document.add(ver);
        } catch (DocumentException ex) {
            
        }
    }
    public void initPrint() {
         PdfViewer pv=new PdfViewer(FILE);
    }
    //Variable Declarations
    String FILE;
    Font big;
    Font normal;
    Font normalBold;
    Font small;
    Document document;
    PdfWriter docWriter;
    Paragraph newLine;
    //Title Section
    Paragraph container;
    PdfPTable header;
    PdfPCell tin,cst;
    Paragraph title;
    Paragraph address;
    Paragraph INDENT;
    //Title Ends
    //Entry Section
    PdfPTable entry;
    PdfPCell first,second,third,fourth;
    //Entry Ends
    //Items Section
    PdfPTable items;
    PdfPCell Csl,Cname,Cpcs,Cbndle,Cqty,Cremarks;
    //Items Ends
    PdfViewer viewPdf;
    Footer footer;

    /**
     * This class contains event handler for endofpage event
     * to attach page number as footer to the page
     */
    public class Footer extends PdfPageEventHelper {
        @Override
        public void onEndPage (PdfWriter writer, Document document) {
            Rectangle rect = writer.getBoxSize("art");
            ColumnText.showTextAligned(writer.getDirectContent(),
            Element.ALIGN_CENTER, new Phrase(String.format("page : %d", writer.getCurrentPageNumber())),
            (rect.getLeft() + rect.getRight()) / 2, rect.getBottom() - 18, 0);
        }
    }
}
