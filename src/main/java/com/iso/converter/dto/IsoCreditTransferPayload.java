package com.iso.converter.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlText;

import java.math.BigDecimal;
import java.util.List;

@JacksonXmlRootElement(localName = "FIToFICstmrCdtTrf")
public class IsoCreditTransferPayload {

    @JacksonXmlProperty(localName = "GrpHdr")
    private GroupHeader groupHeader;

    @JacksonXmlProperty(localName = "CdtTrfTxInf")
    @JacksonXmlElementWrapper(useWrapping = false)
    private List<CreditTransferTransactionInformation> creditTransferTransactionInformation;

    public IsoCreditTransferPayload() {}

    public GroupHeader getGroupHeader() {
        return groupHeader;
    }

    public void setGroupHeader(GroupHeader groupHeader) {
        this.groupHeader = groupHeader;
    }

    public List<CreditTransferTransactionInformation> getCreditTransferTransactionInformation() {
        return creditTransferTransactionInformation;
    }

    public void setCreditTransferTransactionInformation(List<CreditTransferTransactionInformation> creditTransferTransactionInformation) {
        this.creditTransferTransactionInformation = creditTransferTransactionInformation;
    }

    public static class GroupHeader {
        @JacksonXmlProperty(localName = "MsgId")
        private String messageId;

        @JacksonXmlProperty(localName = "CreDtTm")
        private String creationDateTime;

        @JacksonXmlProperty(localName = "NbOfTxs")
        private String numberOfTransactions;

        @JacksonXmlProperty(localName = "CtrlSum")
        private BigDecimal controlSum;

        @JacksonXmlProperty(localName = "TtlIntrBkSttlmAmt")
        private InstructedAmount totalInterbankSettlementAmount;

        @JacksonXmlProperty(localName = "IntrBkSttlmDt")
        private String interbankSettlementDate;

        @JacksonXmlProperty(localName = "SttlmInf")
        private SettlementInformation settlementInformation;

        @JacksonXmlProperty(localName = "InstgAgt")
        private Agent instructingAgent;

        @JacksonXmlProperty(localName = "InstdAgt")
        private Agent instructedAgent;

        public GroupHeader() {}

        public String getMessageId() { return messageId; }
        public void setMessageId(String messageId) { this.messageId = messageId; }

        public String getCreationDateTime() { return creationDateTime; }
        public void setCreationDateTime(String creationDateTime) { this.creationDateTime = creationDateTime; }

        public String getNumberOfTransactions() { return numberOfTransactions; }
        public void setNumberOfTransactions(String numberOfTransactions) { this.numberOfTransactions = numberOfTransactions; }

        public BigDecimal getControlSum() { return controlSum; }
        public void setControlSum(BigDecimal controlSum) { this.controlSum = controlSum; }

        public InstructedAmount getTotalInterbankSettlementAmount() { return totalInterbankSettlementAmount; }
        public void setTotalInterbankSettlementAmount(InstructedAmount totalInterbankSettlementAmount) { this.totalInterbankSettlementAmount = totalInterbankSettlementAmount; }

        public String getInterbankSettlementDate() { return interbankSettlementDate; }
        public void setInterbankSettlementDate(String interbankSettlementDate) { this.interbankSettlementDate = interbankSettlementDate; }

        public SettlementInformation getSettlementInformation() { return settlementInformation; }
        public void setSettlementInformation(SettlementInformation settlementInformation) { this.settlementInformation = settlementInformation; }

        public Agent getInstructingAgent() { return instructingAgent; }
        public void setInstructingAgent(Agent instructingAgent) { this.instructingAgent = instructingAgent; }

        public Agent getInstructedAgent() { return instructedAgent; }
        public void setInstructedAgent(Agent instructedAgent) { this.instructedAgent = instructedAgent; }
    }


    public static class CreditTransferTransactionInformation {
        @JacksonXmlProperty(localName = "PmtId")
        private PaymentIdentification paymentIdentification;

        @JacksonXmlProperty(localName = "PmtTpInf")
        private PaymentTypeInformation paymentTypeInformation;

        @JacksonXmlProperty(localName = "IntrBkSttlmAmt")
        private InstructedAmount interbankSettlementAmount;

        @JacksonXmlProperty(localName = "IntrBkSttlmDt")
        private String interbankSettlementDate;

        @JacksonXmlProperty(localName = "SttlmTmIndctn")
        private SettlementTimeIndication settlementTimeIndication;

        @JacksonXmlProperty(localName = "SttlmTmReq")
        private SettlementTimeRequest settlementTimeRequest;

        @JacksonXmlProperty(localName = "InstdAmt")
        private InstructedAmount instructedAmount;

        @JacksonXmlProperty(localName = "ChrgBr")
        private String chargeBearer;

        @JacksonXmlProperty(localName = "ChrgsInf")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<ChargesInformation> chargesInformation;

        @JacksonXmlProperty(localName = "InstgAgt")
        private Agent instructingAgent;

        @JacksonXmlProperty(localName = "InstdAgt")
        private Agent instructedAgent;

        @JacksonXmlProperty(localName = "IntrmyAgt1")
        private Agent intermediaryAgent1;

        @JacksonXmlProperty(localName = "IntrmyAgt2")
        private Agent intermediaryAgent2;

        @JacksonXmlProperty(localName = "IntrmyAgt3")
        private Agent intermediaryAgent3;

        @JacksonXmlProperty(localName = "Dbtr")
        private Party debtor;

        @JacksonXmlProperty(localName = "DbtrAcct")
        private Account debtorAccount;

        @JacksonXmlProperty(localName = "DbtrAgt")
        private Agent debtorAgent;

        @JacksonXmlProperty(localName = "CdtrAgt")
        private Agent creditorAgent;

        @JacksonXmlProperty(localName = "Cdtr")
        private Party creditor;

        @JacksonXmlProperty(localName = "CdtrAcct")
        private Account creditorAccount;

        @JacksonXmlProperty(localName = "InstrForCdtrAgt")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<InstructionForCreditorAgent> instructionForCreditorAgent;

        @JacksonXmlProperty(localName = "InstrForNxtAgt")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<InstructionForNextAgent> instructionForNextAgent;

        @JacksonXmlProperty(localName = "Purp")
        private Purpose purpose;

        @JacksonXmlProperty(localName = "RgltryRptg")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<RegulatoryReporting> regulatoryReporting;

        @JacksonXmlProperty(localName = "RmtInf")
        private RemittanceInformation remittanceInformation;

        public CreditTransferTransactionInformation() {}

        public PaymentIdentification getPaymentIdentification() { return paymentIdentification; }
        public void setPaymentIdentification(PaymentIdentification paymentIdentification) { this.paymentIdentification = paymentIdentification; }

        public PaymentTypeInformation getPaymentTypeInformation() { return paymentTypeInformation; }
        public void setPaymentTypeInformation(PaymentTypeInformation paymentTypeInformation) { this.paymentTypeInformation = paymentTypeInformation; }

        public InstructedAmount getInterbankSettlementAmount() { return interbankSettlementAmount; }
        public void setInterbankSettlementAmount(InstructedAmount interbankSettlementAmount) { this.interbankSettlementAmount = interbankSettlementAmount; }

        public String getInterbankSettlementDate() { return interbankSettlementDate; }
        public void setInterbankSettlementDate(String interbankSettlementDate) { this.interbankSettlementDate = interbankSettlementDate; }

        public SettlementTimeIndication getSettlementTimeIndication() { return settlementTimeIndication; }
        public void setSettlementTimeIndication(SettlementTimeIndication settlementTimeIndication) { this.settlementTimeIndication = settlementTimeIndication; }

        public SettlementTimeRequest getSettlementTimeRequest() { return settlementTimeRequest; }
        public void setSettlementTimeRequest(SettlementTimeRequest settlementTimeRequest) { this.settlementTimeRequest = settlementTimeRequest; }

        public InstructedAmount getInstructedAmount() { return instructedAmount; }
        public void setInstructedAmount(InstructedAmount instructedAmount) { this.instructedAmount = instructedAmount; }

        public String getChargeBearer() { return chargeBearer; }
        public void setChargeBearer(String chargeBearer) { this.chargeBearer = chargeBearer; }

        public List<ChargesInformation> getChargesInformation() { return chargesInformation; }
        public void setChargesInformation(List<ChargesInformation> chargesInformation) { this.chargesInformation = chargesInformation; }

        public Agent getInstructingAgent() { return instructingAgent; }
        public void setInstructingAgent(Agent instructingAgent) { this.instructingAgent = instructingAgent; }

        public Agent getInstructedAgent() { return instructedAgent; }
        public void setInstructedAgent(Agent instructedAgent) { this.instructedAgent = instructedAgent; }

        public Agent getIntermediaryAgent1() { return intermediaryAgent1; }
        public void setIntermediaryAgent1(Agent intermediaryAgent1) { this.intermediaryAgent1 = intermediaryAgent1; }

        public Agent getIntermediaryAgent2() { return intermediaryAgent2; }
        public void setIntermediaryAgent2(Agent intermediaryAgent2) { this.intermediaryAgent2 = intermediaryAgent2; }

        public Agent getIntermediaryAgent3() { return intermediaryAgent3; }
        public void setIntermediaryAgent3(Agent intermediaryAgent3) { this.intermediaryAgent3 = intermediaryAgent3; }

        public Party getDebtor() { return debtor; }
        public void setDebtor(Party debtor) { this.debtor = debtor; }

        public Account getDebtorAccount() { return debtorAccount; }
        public void setDebtorAccount(Account debtorAccount) { this.debtorAccount = debtorAccount; }

        public Agent getDebtorAgent() { return debtorAgent; }
        public void setDebtorAgent(Agent debtorAgent) { this.debtorAgent = debtorAgent; }

        public Agent getCreditorAgent() { return creditorAgent; }
        public void setCreditorAgent(Agent creditorAgent) { this.creditorAgent = creditorAgent; }

        public Party getCreditor() { return creditor; }
        public void setCreditor(Party creditor) { this.creditor = creditor; }

        public Account getCreditorAccount() { return creditorAccount; }
        public void setCreditorAccount(Account creditorAccount) { this.creditorAccount = creditorAccount; }

        public List<InstructionForCreditorAgent> getInstructionForCreditorAgent() { return instructionForCreditorAgent; }
        public void setInstructionForCreditorAgent(List<InstructionForCreditorAgent> instructionForCreditorAgent) { this.instructionForCreditorAgent = instructionForCreditorAgent; }

        public List<InstructionForNextAgent> getInstructionForNextAgent() { return instructionForNextAgent; }
        public void setInstructionForNextAgent(List<InstructionForNextAgent> instructionForNextAgent) { this.instructionForNextAgent = instructionForNextAgent; }

        public Purpose getPurpose() { return purpose; }
        public void setPurpose(Purpose purpose) { this.purpose = purpose; }

        public List<RegulatoryReporting> getRegulatoryReporting() { return regulatoryReporting; }
        public void setRegulatoryReporting(List<RegulatoryReporting> regulatoryReporting) { this.regulatoryReporting = regulatoryReporting; }

        public RemittanceInformation getRemittanceInformation() { return remittanceInformation; }
        public void setRemittanceInformation(RemittanceInformation remittanceInformation) { this.remittanceInformation = remittanceInformation; }
    }


    public static class PaymentIdentification {
        @JacksonXmlProperty(localName = "InstrId")
        private String instructionIdentification;

        @JacksonXmlProperty(localName = "EndToEndId")
        private String endToEndIdentification;

        @JacksonXmlProperty(localName = "TxId")
        private String transactionIdentification;

        @JacksonXmlProperty(localName = "UETR")
        private String uetr;

        public PaymentIdentification() {}

        public String getInstructionIdentification() { return instructionIdentification; }
        public void setInstructionIdentification(String instructionIdentification) { this.instructionIdentification = instructionIdentification; }

        public String getEndToEndIdentification() { return endToEndIdentification; }
        public void setEndToEndIdentification(String endToEndIdentification) { this.endToEndIdentification = endToEndIdentification; }

        public String getTransactionIdentification() { return transactionIdentification; }
        public void setTransactionIdentification(String transactionIdentification) { this.transactionIdentification = transactionIdentification; }

        public String getUetr() { return uetr; }
        public void setUetr(String uetr) { this.uetr = uetr; }
    }

    public static class InstructedAmount {
        @JacksonXmlProperty(isAttribute = true, localName = "Ccy")
        private String currency;

        @JacksonXmlText
        private String value;

        public InstructedAmount() {}

        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }

        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
    }


    public static class Agent {
        @JacksonXmlProperty(localName = "FinInstnId")
        private FinancialInstitutionIdentification financialInstitutionIdentification;

        @JacksonXmlProperty(localName = "BrnchId")
        private BranchIdentification branchIdentification;

        public Agent() {}

        public FinancialInstitutionIdentification getFinancialInstitutionIdentification() { return financialInstitutionIdentification; }
        public void setFinancialInstitutionIdentification(FinancialInstitutionIdentification financialInstitutionIdentification) { this.financialInstitutionIdentification = financialInstitutionIdentification; }

        public BranchIdentification getBranchIdentification() { return branchIdentification; }
        public void setBranchIdentification(BranchIdentification branchIdentification) { this.branchIdentification = branchIdentification; }
    }

    public static class FinancialInstitutionIdentification {
        @JacksonXmlProperty(localName = "BICFI")
        private String bic;

        @JacksonXmlProperty(localName = "ClrSysMmbId")
        private ClearingSystemMemberIdentification clearingSystemMemberIdentification;

        @JacksonXmlProperty(localName = "LEI")
        private String lei;

        @JacksonXmlProperty(localName = "Nm")
        private String name;

        @JacksonXmlProperty(localName = "PstlAdr")
        private PostalAddress postalAddress;

        @JacksonXmlProperty(localName = "Othr")
        private GenericIdentification other;

        public FinancialInstitutionIdentification() {}

        public String getBic() { return bic; }
        public void setBic(String bic) { this.bic = bic; }

        public ClearingSystemMemberIdentification getClearingSystemMemberIdentification() { return clearingSystemMemberIdentification; }
        public void setClearingSystemMemberIdentification(ClearingSystemMemberIdentification clearingSystemMemberIdentification) { this.clearingSystemMemberIdentification = clearingSystemMemberIdentification; }

        public String getLei() { return lei; }
        public void setLei(String lei) { this.lei = lei; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public PostalAddress getPostalAddress() { return postalAddress; }
        public void setPostalAddress(PostalAddress postalAddress) { this.postalAddress = postalAddress; }

        public GenericIdentification getOther() { return other; }
        public void setOther(GenericIdentification other) { this.other = other; }
    }


    public static class Party {
        @JacksonXmlProperty(localName = "Nm")
        private String name;

        @JacksonXmlProperty(localName = "PstlAdr")
        private PostalAddress postalAddress;

        @JacksonXmlProperty(localName = "Id")
        private PartyIdentification identification;

        @JacksonXmlProperty(localName = "CtryOfRes")
        private String countryOfResidence;

        @JacksonXmlProperty(localName = "CtctDtls")
        private ContactDetails contactDetails;

        public Party() {}

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public PostalAddress getPostalAddress() { return postalAddress; }
        public void setPostalAddress(PostalAddress postalAddress) { this.postalAddress = postalAddress; }

        public PartyIdentification getIdentification() { return identification; }
        public void setIdentification(PartyIdentification identification) { this.identification = identification; }

        public String getCountryOfResidence() { return countryOfResidence; }
        public void setCountryOfResidence(String countryOfResidence) { this.countryOfResidence = countryOfResidence; }

        public ContactDetails getContactDetails() { return contactDetails; }
        public void setContactDetails(ContactDetails contactDetails) { this.contactDetails = contactDetails; }
    }

    public static class Account {
        @JacksonXmlProperty(localName = "Id")
        private AccountIdentification identification;

        @JacksonXmlProperty(localName = "Tp")
        private AccountType type;

        @JacksonXmlProperty(localName = "Ccy")
        private String currency;

        @JacksonXmlProperty(localName = "Nm")
        private String name;

        @JacksonXmlProperty(localName = "Prxy")
        private ProxyAccountIdentification proxy;

        public Account() {}

        public AccountIdentification getIdentification() { return identification; }
        public void setIdentification(AccountIdentification identification) { this.identification = identification; }

        public AccountType getType() { return type; }
        public void setType(AccountType type) { this.type = type; }

        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public ProxyAccountIdentification getProxy() { return proxy; }
        public void setProxy(ProxyAccountIdentification proxy) { this.proxy = proxy; }
    }


    public static class AccountIdentification {
        @JacksonXmlProperty(localName = "IBAN")
        private String iban;

        @JacksonXmlProperty(localName = "Othr")
        private GenericAccountIdentification other;

        public AccountIdentification() {}

        public String getIban() { return iban; }
        public void setIban(String iban) { this.iban = iban; }

        public GenericAccountIdentification getOther() { return other; }
        public void setOther(GenericAccountIdentification other) { this.other = other; }
    }

    public static class GenericAccountIdentification {
        @JacksonXmlProperty(localName = "Id")
        private String identification;

        @JacksonXmlProperty(localName = "SchmeNm")
        private SchemeName schemeName;

        @JacksonXmlProperty(localName = "Issr")
        private String issuer;

        public GenericAccountIdentification() {}

        public String getIdentification() { return identification; }
        public void setIdentification(String identification) { this.identification = identification; }

        public SchemeName getSchemeName() { return schemeName; }
        public void setSchemeName(SchemeName schemeName) { this.schemeName = schemeName; }

        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
    }

    public static class RemittanceInformation {
        @JacksonXmlProperty(localName = "Ustrd")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<String> unstructured;

        @JacksonXmlProperty(localName = "Strd")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<StructuredRemittanceInformation> structured;

        public RemittanceInformation() {}

        public List<String> getUnstructured() { return unstructured; }
        public void setUnstructured(List<String> unstructured) { this.unstructured = unstructured; }

        public List<StructuredRemittanceInformation> getStructured() { return structured; }
        public void setStructured(List<StructuredRemittanceInformation> structured) { this.structured = structured; }
    }


    public static class PostalAddress {
        @JacksonXmlProperty(localName = "AdrTp")
        private String addressType;

        @JacksonXmlProperty(localName = "Dept")
        private String department;

        @JacksonXmlProperty(localName = "SubDept")
        private String subDepartment;

        @JacksonXmlProperty(localName = "StrtNm")
        private String streetName;

        @JacksonXmlProperty(localName = "BldgNb")
        private String buildingNumber;

        @JacksonXmlProperty(localName = "PstCd")
        private String postCode;

        @JacksonXmlProperty(localName = "TwnNm")
        private String townName;

        @JacksonXmlProperty(localName = "CtrySubDvsn")
        private String countrySubDivision;

        @JacksonXmlProperty(localName = "Ctry")
        private String country;

        @JacksonXmlProperty(localName = "AdrLine")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<String> addressLine;

        public PostalAddress() {}

        public String getAddressType() { return addressType; }
        public void setAddressType(String addressType) { this.addressType = addressType; }

        public String getDepartment() { return department; }
        public void setDepartment(String department) { this.department = department; }

        public String getSubDepartment() { return subDepartment; }
        public void setSubDepartment(String subDepartment) { this.subDepartment = subDepartment; }

        public String getStreetName() { return streetName; }
        public void setStreetName(String streetName) { this.streetName = streetName; }

        public String getBuildingNumber() { return buildingNumber; }
        public void setBuildingNumber(String buildingNumber) { this.buildingNumber = buildingNumber; }

        public String getPostCode() { return postCode; }
        public void setPostCode(String postCode) { this.postCode = postCode; }

        public String getTownName() { return townName; }
        public void setTownName(String townName) { this.townName = townName; }

        public String getCountrySubDivision() { return countrySubDivision; }
        public void setCountrySubDivision(String countrySubDivision) { this.countrySubDivision = countrySubDivision; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public List<String> getAddressLine() { return addressLine; }
        public void setAddressLine(List<String> addressLine) { this.addressLine = addressLine; }
    }


    public static class SettlementInformation {
        @JacksonXmlProperty(localName = "SttlmMtd")
        private String settlementMethod;

        @JacksonXmlProperty(localName = "SttlmAcct")
        private Account settlementAccount;

        @JacksonXmlProperty(localName = "ClrSys")
        private ClearingSystemIdentification clearingSystem;

        public SettlementInformation() {}

        public String getSettlementMethod() { return settlementMethod; }
        public void setSettlementMethod(String settlementMethod) { this.settlementMethod = settlementMethod; }

        public Account getSettlementAccount() { return settlementAccount; }
        public void setSettlementAccount(Account settlementAccount) { this.settlementAccount = settlementAccount; }

        public ClearingSystemIdentification getClearingSystem() { return clearingSystem; }
        public void setClearingSystem(ClearingSystemIdentification clearingSystem) { this.clearingSystem = clearingSystem; }
    }

    public static class PaymentTypeInformation {
        @JacksonXmlProperty(localName = "InstrPrty")
        private String instructionPriority;

        @JacksonXmlProperty(localName = "ClrChanl")
        private String clearingChannel;

        @JacksonXmlProperty(localName = "SvcLvl")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<ServiceLevel> serviceLevel;

        @JacksonXmlProperty(localName = "LclInstrm")
        private LocalInstrument localInstrument;

        @JacksonXmlProperty(localName = "CtgyPurp")
        private CategoryPurpose categoryPurpose;

        public PaymentTypeInformation() {}

        public String getInstructionPriority() { return instructionPriority; }
        public void setInstructionPriority(String instructionPriority) { this.instructionPriority = instructionPriority; }

        public String getClearingChannel() { return clearingChannel; }
        public void setClearingChannel(String clearingChannel) { this.clearingChannel = clearingChannel; }

        public List<ServiceLevel> getServiceLevel() { return serviceLevel; }
        public void setServiceLevel(List<ServiceLevel> serviceLevel) { this.serviceLevel = serviceLevel; }

        public LocalInstrument getLocalInstrument() { return localInstrument; }
        public void setLocalInstrument(LocalInstrument localInstrument) { this.localInstrument = localInstrument; }

        public CategoryPurpose getCategoryPurpose() { return categoryPurpose; }
        public void setCategoryPurpose(CategoryPurpose categoryPurpose) { this.categoryPurpose = categoryPurpose; }
    }


    public static class ChargesInformation {
        @JacksonXmlProperty(localName = "Amt")
        private InstructedAmount amount;

        @JacksonXmlProperty(localName = "Agt")
        private Agent agent;

        @JacksonXmlProperty(localName = "Tp")
        private ChargeType type;

        public ChargesInformation() {}

        public InstructedAmount getAmount() { return amount; }
        public void setAmount(InstructedAmount amount) { this.amount = amount; }

        public Agent getAgent() { return agent; }
        public void setAgent(Agent agent) { this.agent = agent; }

        public ChargeType getType() { return type; }
        public void setType(ChargeType type) { this.type = type; }
    }

    public static class Purpose {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public Purpose() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class RegulatoryReporting {
        @JacksonXmlProperty(localName = "DbtCdtRptgInd")
        private String debitCreditReportingIndicator;

        @JacksonXmlProperty(localName = "Authrty")
        private RegulatoryAuthority authority;

        @JacksonXmlProperty(localName = "Dtls")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<StructuredRegulatoryReporting> details;

        public RegulatoryReporting() {}

        public String getDebitCreditReportingIndicator() { return debitCreditReportingIndicator; }
        public void setDebitCreditReportingIndicator(String debitCreditReportingIndicator) { this.debitCreditReportingIndicator = debitCreditReportingIndicator; }

        public RegulatoryAuthority getAuthority() { return authority; }
        public void setAuthority(RegulatoryAuthority authority) { this.authority = authority; }

        public List<StructuredRegulatoryReporting> getDetails() { return details; }
        public void setDetails(List<StructuredRegulatoryReporting> details) { this.details = details; }
    }


    public static class GenericIdentification {
        @JacksonXmlProperty(localName = "Id")
        private String identification;

        @JacksonXmlProperty(localName = "SchmeNm")
        private SchemeName schemeName;

        @JacksonXmlProperty(localName = "Issr")
        private String issuer;

        public GenericIdentification() {}

        public String getIdentification() { return identification; }
        public void setIdentification(String identification) { this.identification = identification; }

        public SchemeName getSchemeName() { return schemeName; }
        public void setSchemeName(SchemeName schemeName) { this.schemeName = schemeName; }

        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
    }

    public static class SchemeName {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public SchemeName() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class ClearingSystemMemberIdentification {
        @JacksonXmlProperty(localName = "ClrSysId")
        private ClearingSystemIdentification clearingSystemIdentification;

        @JacksonXmlProperty(localName = "MmbId")
        private String memberIdentification;

        public ClearingSystemMemberIdentification() {}

        public ClearingSystemIdentification getClearingSystemIdentification() { return clearingSystemIdentification; }
        public void setClearingSystemIdentification(ClearingSystemIdentification clearingSystemIdentification) { this.clearingSystemIdentification = clearingSystemIdentification; }

        public String getMemberIdentification() { return memberIdentification; }
        public void setMemberIdentification(String memberIdentification) { this.memberIdentification = memberIdentification; }
    }


    public static class ClearingSystemIdentification {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public ClearingSystemIdentification() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class BranchIdentification {
        @JacksonXmlProperty(localName = "Id")
        private String identification;

        @JacksonXmlProperty(localName = "LEI")
        private String lei;

        @JacksonXmlProperty(localName = "Nm")
        private String name;

        @JacksonXmlProperty(localName = "PstlAdr")
        private PostalAddress postalAddress;

        public BranchIdentification() {}

        public String getIdentification() { return identification; }
        public void setIdentification(String identification) { this.identification = identification; }

        public String getLei() { return lei; }
        public void setLei(String lei) { this.lei = lei; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public PostalAddress getPostalAddress() { return postalAddress; }
        public void setPostalAddress(PostalAddress postalAddress) { this.postalAddress = postalAddress; }
    }

    public static class PartyIdentification {
        @JacksonXmlProperty(localName = "OrgId")
        private OrganisationIdentification organisationIdentification;

        @JacksonXmlProperty(localName = "PrvtId")
        private PersonIdentification personIdentification;

        public PartyIdentification() {}

        public OrganisationIdentification getOrganisationIdentification() { return organisationIdentification; }
        public void setOrganisationIdentification(OrganisationIdentification organisationIdentification) { this.organisationIdentification = organisationIdentification; }

        public PersonIdentification getPersonIdentification() { return personIdentification; }
        public void setPersonIdentification(PersonIdentification personIdentification) { this.personIdentification = personIdentification; }
    }


    public static class OrganisationIdentification {
        @JacksonXmlProperty(localName = "AnyBIC")
        private String anyBic;

        @JacksonXmlProperty(localName = "LEI")
        private String lei;

        @JacksonXmlProperty(localName = "Othr")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<GenericOrganisationIdentification> other;

        public OrganisationIdentification() {}

        public String getAnyBic() { return anyBic; }
        public void setAnyBic(String anyBic) { this.anyBic = anyBic; }

        public String getLei() { return lei; }
        public void setLei(String lei) { this.lei = lei; }

        public List<GenericOrganisationIdentification> getOther() { return other; }
        public void setOther(List<GenericOrganisationIdentification> other) { this.other = other; }
    }

    public static class PersonIdentification {
        @JacksonXmlProperty(localName = "DtAndPlcOfBirth")
        private DateAndPlaceOfBirth dateAndPlaceOfBirth;

        @JacksonXmlProperty(localName = "Othr")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<GenericPersonIdentification> other;

        public PersonIdentification() {}

        public DateAndPlaceOfBirth getDateAndPlaceOfBirth() { return dateAndPlaceOfBirth; }
        public void setDateAndPlaceOfBirth(DateAndPlaceOfBirth dateAndPlaceOfBirth) { this.dateAndPlaceOfBirth = dateAndPlaceOfBirth; }

        public List<GenericPersonIdentification> getOther() { return other; }
        public void setOther(List<GenericPersonIdentification> other) { this.other = other; }
    }

    public static class ContactDetails {
        @JacksonXmlProperty(localName = "NmPrfx")
        private String namePrefix;

        @JacksonXmlProperty(localName = "Nm")
        private String name;

        @JacksonXmlProperty(localName = "PhneNb")
        private String phoneNumber;

        @JacksonXmlProperty(localName = "MobNb")
        private String mobileNumber;

        @JacksonXmlProperty(localName = "FaxNb")
        private String faxNumber;

        @JacksonXmlProperty(localName = "EmailAdr")
        private String emailAddress;

        @JacksonXmlProperty(localName = "Othr")
        private String other;

        public ContactDetails() {}

        public String getNamePrefix() { return namePrefix; }
        public void setNamePrefix(String namePrefix) { this.namePrefix = namePrefix; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

        public String getMobileNumber() { return mobileNumber; }
        public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

        public String getFaxNumber() { return faxNumber; }
        public void setFaxNumber(String faxNumber) { this.faxNumber = faxNumber; }

        public String getEmailAddress() { return emailAddress; }
        public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

        public String getOther() { return other; }
        public void setOther(String other) { this.other = other; }
    }


    public static class AccountType {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public AccountType() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class ProxyAccountIdentification {
        @JacksonXmlProperty(localName = "Tp")
        private ProxyAccountType type;

        @JacksonXmlProperty(localName = "Id")
        private String identification;

        public ProxyAccountIdentification() {}

        public ProxyAccountType getType() { return type; }
        public void setType(ProxyAccountType type) { this.type = type; }

        public String getIdentification() { return identification; }
        public void setIdentification(String identification) { this.identification = identification; }
    }

    public static class ProxyAccountType {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public ProxyAccountType() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class SettlementTimeIndication {
        @JacksonXmlProperty(localName = "DbtDtTm")
        private String debitDateTime;

        @JacksonXmlProperty(localName = "CdtDtTm")
        private String creditDateTime;

        public SettlementTimeIndication() {}

        public String getDebitDateTime() { return debitDateTime; }
        public void setDebitDateTime(String debitDateTime) { this.debitDateTime = debitDateTime; }

        public String getCreditDateTime() { return creditDateTime; }
        public void setCreditDateTime(String creditDateTime) { this.creditDateTime = creditDateTime; }
    }

    public static class SettlementTimeRequest {
        @JacksonXmlProperty(localName = "CLSTm")
        private String clsTime;

        @JacksonXmlProperty(localName = "TillTm")
        private String tillTime;

        @JacksonXmlProperty(localName = "FrTm")
        private String fromTime;

        @JacksonXmlProperty(localName = "RjctTm")
        private String rejectTime;

        public SettlementTimeRequest() {}

        public String getClsTime() { return clsTime; }
        public void setClsTime(String clsTime) { this.clsTime = clsTime; }

        public String getTillTime() { return tillTime; }
        public void setTillTime(String tillTime) { this.tillTime = tillTime; }

        public String getFromTime() { return fromTime; }
        public void setFromTime(String fromTime) { this.fromTime = fromTime; }

        public String getRejectTime() { return rejectTime; }
        public void setRejectTime(String rejectTime) { this.rejectTime = rejectTime; }
    }


    public static class InstructionForCreditorAgent {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "InstrInf")
        private String instructionInformation;

        public InstructionForCreditorAgent() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getInstructionInformation() { return instructionInformation; }
        public void setInstructionInformation(String instructionInformation) { this.instructionInformation = instructionInformation; }
    }

    public static class InstructionForNextAgent {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "InstrInf")
        private String instructionInformation;

        public InstructionForNextAgent() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getInstructionInformation() { return instructionInformation; }
        public void setInstructionInformation(String instructionInformation) { this.instructionInformation = instructionInformation; }
    }

    public static class ServiceLevel {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public ServiceLevel() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class LocalInstrument {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public LocalInstrument() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class CategoryPurpose {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public CategoryPurpose() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }


    public static class ChargeType {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public ChargeType() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class RegulatoryAuthority {
        @JacksonXmlProperty(localName = "Nm")
        private String name;

        @JacksonXmlProperty(localName = "Ctry")
        private String country;

        public RegulatoryAuthority() {}

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }

    public static class StructuredRegulatoryReporting {
        @JacksonXmlProperty(localName = "Tp")
        private String type;

        @JacksonXmlProperty(localName = "Dt")
        private String date;

        @JacksonXmlProperty(localName = "Ctry")
        private String country;

        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Amt")
        private InstructedAmount amount;

        @JacksonXmlProperty(localName = "Inf")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<String> information;

        public StructuredRegulatoryReporting() {}

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public InstructedAmount getAmount() { return amount; }
        public void setAmount(InstructedAmount amount) { this.amount = amount; }

        public List<String> getInformation() { return information; }
        public void setInformation(List<String> information) { this.information = information; }
    }


    public static class StructuredRemittanceInformation {
        @JacksonXmlProperty(localName = "RfrdDocInf")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<ReferredDocumentInformation> referredDocumentInformation;

        @JacksonXmlProperty(localName = "RfrdDocAmt")
        private RemittanceAmount referredDocumentAmount;

        @JacksonXmlProperty(localName = "CdtrRefInf")
        private CreditorReferenceInformation creditorReferenceInformation;

        @JacksonXmlProperty(localName = "Invcr")
        private Party invoicer;

        @JacksonXmlProperty(localName = "Invcee")
        private Party invoicee;

        @JacksonXmlProperty(localName = "AddtlRmtInf")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<String> additionalRemittanceInformation;

        public StructuredRemittanceInformation() {}

        public List<ReferredDocumentInformation> getReferredDocumentInformation() { return referredDocumentInformation; }
        public void setReferredDocumentInformation(List<ReferredDocumentInformation> referredDocumentInformation) { this.referredDocumentInformation = referredDocumentInformation; }

        public RemittanceAmount getReferredDocumentAmount() { return referredDocumentAmount; }
        public void setReferredDocumentAmount(RemittanceAmount referredDocumentAmount) { this.referredDocumentAmount = referredDocumentAmount; }

        public CreditorReferenceInformation getCreditorReferenceInformation() { return creditorReferenceInformation; }
        public void setCreditorReferenceInformation(CreditorReferenceInformation creditorReferenceInformation) { this.creditorReferenceInformation = creditorReferenceInformation; }

        public Party getInvoicer() { return invoicer; }
        public void setInvoicer(Party invoicer) { this.invoicer = invoicer; }

        public Party getInvoicee() { return invoicee; }
        public void setInvoicee(Party invoicee) { this.invoicee = invoicee; }

        public List<String> getAdditionalRemittanceInformation() { return additionalRemittanceInformation; }
        public void setAdditionalRemittanceInformation(List<String> additionalRemittanceInformation) { this.additionalRemittanceInformation = additionalRemittanceInformation; }
    }

    public static class ReferredDocumentInformation {
        @JacksonXmlProperty(localName = "Tp")
        private DocumentType type;

        @JacksonXmlProperty(localName = "Nb")
        private String number;

        @JacksonXmlProperty(localName = "RltdDt")
        private String relatedDate;

        public ReferredDocumentInformation() {}

        public DocumentType getType() { return type; }
        public void setType(DocumentType type) { this.type = type; }

        public String getNumber() { return number; }
        public void setNumber(String number) { this.number = number; }

        public String getRelatedDate() { return relatedDate; }
        public void setRelatedDate(String relatedDate) { this.relatedDate = relatedDate; }
    }


    public static class RemittanceAmount {
        @JacksonXmlProperty(localName = "DuePyblAmt")
        private InstructedAmount duePayableAmount;

        @JacksonXmlProperty(localName = "DscntApldAmt")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<InstructedAmount> discountAppliedAmount;

        @JacksonXmlProperty(localName = "CdtNoteAmt")
        private InstructedAmount creditNoteAmount;

        @JacksonXmlProperty(localName = "TaxAmt")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<InstructedAmount> taxAmount;

        @JacksonXmlProperty(localName = "RmtdAmt")
        private InstructedAmount remittedAmount;

        public RemittanceAmount() {}

        public InstructedAmount getDuePayableAmount() { return duePayableAmount; }
        public void setDuePayableAmount(InstructedAmount duePayableAmount) { this.duePayableAmount = duePayableAmount; }

        public List<InstructedAmount> getDiscountAppliedAmount() { return discountAppliedAmount; }
        public void setDiscountAppliedAmount(List<InstructedAmount> discountAppliedAmount) { this.discountAppliedAmount = discountAppliedAmount; }

        public InstructedAmount getCreditNoteAmount() { return creditNoteAmount; }
        public void setCreditNoteAmount(InstructedAmount creditNoteAmount) { this.creditNoteAmount = creditNoteAmount; }

        public List<InstructedAmount> getTaxAmount() { return taxAmount; }
        public void setTaxAmount(List<InstructedAmount> taxAmount) { this.taxAmount = taxAmount; }

        public InstructedAmount getRemittedAmount() { return remittedAmount; }
        public void setRemittedAmount(InstructedAmount remittedAmount) { this.remittedAmount = remittedAmount; }
    }

    public static class CreditorReferenceInformation {
        @JacksonXmlProperty(localName = "Tp")
        private CreditorReferenceType type;

        @JacksonXmlProperty(localName = "Ref")
        private String reference;

        public CreditorReferenceInformation() {}

        public CreditorReferenceType getType() { return type; }
        public void setType(CreditorReferenceType type) { this.type = type; }

        public String getReference() { return reference; }
        public void setReference(String reference) { this.reference = reference; }
    }

    public static class CreditorReferenceType {
        @JacksonXmlProperty(localName = "CdOrPrtry")
        private CodeOrProprietary codeOrProprietary;

        @JacksonXmlProperty(localName = "Issr")
        private String issuer;

        public CreditorReferenceType() {}

        public CodeOrProprietary getCodeOrProprietary() { return codeOrProprietary; }
        public void setCodeOrProprietary(CodeOrProprietary codeOrProprietary) { this.codeOrProprietary = codeOrProprietary; }

        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
    }


    public static class DocumentType {
        @JacksonXmlProperty(localName = "CdOrPrtry")
        private CodeOrProprietary codeOrProprietary;

        @JacksonXmlProperty(localName = "Issr")
        private String issuer;

        public DocumentType() {}

        public CodeOrProprietary getCodeOrProprietary() { return codeOrProprietary; }
        public void setCodeOrProprietary(CodeOrProprietary codeOrProprietary) { this.codeOrProprietary = codeOrProprietary; }

        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
    }

    public static class CodeOrProprietary {
        @JacksonXmlProperty(localName = "Cd")
        private String code;

        @JacksonXmlProperty(localName = "Prtry")
        private String proprietary;

        public CodeOrProprietary() {}

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getProprietary() { return proprietary; }
        public void setProprietary(String proprietary) { this.proprietary = proprietary; }
    }

    public static class GenericOrganisationIdentification {
        @JacksonXmlProperty(localName = "Id")
        private String identification;

        @JacksonXmlProperty(localName = "SchmeNm")
        private SchemeName schemeName;

        @JacksonXmlProperty(localName = "Issr")
        private String issuer;

        public GenericOrganisationIdentification() {}

        public String getIdentification() { return identification; }
        public void setIdentification(String identification) { this.identification = identification; }

        public SchemeName getSchemeName() { return schemeName; }
        public void setSchemeName(SchemeName schemeName) { this.schemeName = schemeName; }

        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
    }

    public static class GenericPersonIdentification {
        @JacksonXmlProperty(localName = "Id")
        private String identification;

        @JacksonXmlProperty(localName = "SchmeNm")
        private SchemeName schemeName;

        @JacksonXmlProperty(localName = "Issr")
        private String issuer;

        public GenericPersonIdentification() {}

        public String getIdentification() { return identification; }
        public void setIdentification(String identification) { this.identification = identification; }

        public SchemeName getSchemeName() { return schemeName; }
        public void setSchemeName(SchemeName schemeName) { this.schemeName = schemeName; }

        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
    }

    public static class DateAndPlaceOfBirth {
        @JacksonXmlProperty(localName = "BirthDt")
        private String birthDate;

        @JacksonXmlProperty(localName = "PrvcOfBirth")
        private String provinceOfBirth;

        @JacksonXmlProperty(localName = "CityOfBirth")
        private String cityOfBirth;

        @JacksonXmlProperty(localName = "CtryOfBirth")
        private String countryOfBirth;

        public DateAndPlaceOfBirth() {}

        public String getBirthDate() { return birthDate; }
        public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

        public String getProvinceOfBirth() { return provinceOfBirth; }
        public void setProvinceOfBirth(String provinceOfBirth) { this.provinceOfBirth = provinceOfBirth; }

        public String getCityOfBirth() { return cityOfBirth; }
        public void setCityOfBirth(String cityOfBirth) { this.cityOfBirth = cityOfBirth; }

        public String getCountryOfBirth() { return countryOfBirth; }
        public void setCountryOfBirth(String countryOfBirth) { this.countryOfBirth = countryOfBirth; }
    }
}
