package PaymentGateway.instrument;

public class InstrumentServiceFactory {

    public InstrumentService getInstrument(InstrumentType instrumentType) {
        if (instrumentType == InstrumentType.BANK) {
            return new BankService();
        }
        else if (instrumentType == InstrumentType.CARD) {
            return new CardService();
        }
        return null;
    }
}
