package PaymentGateway.instrument;

import java.util.List;

public class InstrumentController {

    InstrumentServiceFactory instrumentServiceFactory;

    public InstrumentController() {
        this.instrumentServiceFactory = new InstrumentServiceFactory();
    }

    public InstrumentDO addInstrument(InstrumentDO instrumentDO) {
        InstrumentService instrumentController = instrumentServiceFactory.getInstrument(instrumentDO.getInstrumentType());
        return instrumentController.addInstrument(instrumentDO);
    }

    public List<InstrumentDO> getAllInstruments(int userId) {
        InstrumentService bankInstrumentController = instrumentServiceFactory.getInstrument(InstrumentType.BANK);
        InstrumentService cardInstrumentController = instrumentServiceFactory.getInstrument(InstrumentType.CARD);

        List<InstrumentDO> instrumentByUserId = bankInstrumentController.getInstrumentByUserId(userId);
        instrumentByUserId.addAll(cardInstrumentController.getInstrumentByUserId(userId));
        return instrumentByUserId;
    }

    public InstrumentDO getInstrumentById(int userId, int instrumentId) {
        List<InstrumentDO> allInstruments = getAllInstruments(userId);

        for (InstrumentDO instrumentDO : allInstruments) {
            if (instrumentDO.getInstrumentId() == instrumentId) {
                return instrumentDO;
            }
        }
        return null;
    }
}
