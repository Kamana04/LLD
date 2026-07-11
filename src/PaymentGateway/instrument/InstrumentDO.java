package PaymentGateway.instrument;

public class InstrumentDO {

    int instrumentId;
    int userId;
    InstrumentType instrumentType;
    String accountNumber;
    String ifscCode;
    String cardNumber;
    String cvvNumber;

    public InstrumentDO() {
    }

    public InstrumentDO(int instrumentId, int userId, InstrumentType instrumentType,
                        String accountNumber, String ifscCode, String cardNumber, String cvvNumber) {
        this.instrumentId = instrumentId;
        this.userId = userId;
        this.instrumentType = instrumentType;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.cardNumber = cardNumber;
        this.cvvNumber = cvvNumber;
    }

    public InstrumentType getInstrumentType() {
        return instrumentType;
    }

    public void setInstrumentType(InstrumentType instrumentType) {
        this.instrumentType = instrumentType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getInstrumentId() {
        return instrumentId;
    }

    public void setInstrumentId(int instrumentId) {
        this.instrumentId = instrumentId;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCvvNumber() {
        return cvvNumber;
    }

    public void setCvvNumber(String cvvNumber) {
        this.cvvNumber = cvvNumber;
    }

    @Override
    public String toString() {
        return "InstrumentDO{" +
                "instrumentId=" + instrumentId +
                ", userId=" + userId +
                ", instrumentType=" + instrumentType +
                ", accountNumber='" + accountNumber + '\'' +
                ", ifscCode='" + ifscCode + '\'' +
                ", cardNumber='" + cardNumber + '\'' +
                ", cvvNumber='" + cvvNumber + '\'' +
                '}';
    }
}
