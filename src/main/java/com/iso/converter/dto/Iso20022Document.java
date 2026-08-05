package com.iso.converter.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;


 // Wrapper class for ISO 20022 Document root element
 //Handles the <Document> wrapper that contains FIToFICstmrCdtTrf
 
@JacksonXmlRootElement(localName = "Document", namespace = "urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08")
public class Iso20022Document {

    @JacksonXmlProperty(localName = "FIToFICstmrCdtTrf")
    private IsoCreditTransferPayload fiToFICustomerCreditTransfer;

    public Iso20022Document() {}

    public IsoCreditTransferPayload getFiToFICustomerCreditTransfer() {
        return fiToFICustomerCreditTransfer;
    }

    public void setFiToFICustomerCreditTransfer(IsoCreditTransferPayload fiToFICustomerCreditTransfer) {
        this.fiToFICustomerCreditTransfer = fiToFICustomerCreditTransfer;
    }
}
