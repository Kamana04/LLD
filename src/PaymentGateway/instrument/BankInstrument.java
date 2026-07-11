package PaymentGateway.instrument;

public class BankInstrument extends Instrument{

    String accountNumber;
    String ifscCode;

    public BankInstrument() {
    }

    public BankInstrument(int instrumentId, int userId, InstrumentType instrumentType, String accountNumber, String ifscCode) {
        super(instrumentId, userId, instrumentType);
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }
}
