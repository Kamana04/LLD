package PaymentGateway.instrument;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardService extends InstrumentService {
    @Override
    public InstrumentDO addInstrument(InstrumentDO instrumentDO) {
        CardInstrument cardInstrument = new CardInstrument();
        cardInstrument.setInstrumentId(new Random().nextInt(100-10)+10);
        cardInstrument.setCardNumber(instrumentDO.getCardNumber());
        cardInstrument.setCvvNumber(instrumentDO.getCvvNumber());
        cardInstrument.setInstrumentType(InstrumentType.CARD);
        cardInstrument.setUserId(instrumentDO.getUserId());

        List<Instrument> instrumentList = userVsInstrument.get(cardInstrument.userId);

        if (instrumentList == null) {
            instrumentList = new ArrayList<>();
            userVsInstrument.put(cardInstrument.userId, instrumentList);
        }
        instrumentList.add(cardInstrument);
        return mapCardInstrumentToInstrumentDO(cardInstrument);
    }

    private InstrumentDO mapCardInstrumentToInstrumentDO(CardInstrument cardInstrument) {
        InstrumentDO instrumentDO = new InstrumentDO();
        instrumentDO.setCardNumber(cardInstrument.getCardNumber());
        instrumentDO.setCvvNumber(cardInstrument.getCvvNumber());
        instrumentDO.setInstrumentType(cardInstrument.getInstrumentType());
        instrumentDO.setInstrumentId(cardInstrument.getInstrumentId());
        instrumentDO.setUserId(cardInstrument.getUserId());
        return instrumentDO;
    }

    @Override
    public List<InstrumentDO> getInstrumentByUserId(int userId) {
        List<Instrument> instrumentList = userVsInstrument.get(userId);
        List<InstrumentDO> userInsrumentFetch = new ArrayList<>();

        for (Instrument instrument : instrumentList) {
            if(instrument.getInstrumentType() == InstrumentType.CARD) {
                userInsrumentFetch.add(mapCardInstrumentToInstrumentDO((CardInstrument) instrument));
            }
        }

        return userInsrumentFetch;

    }
}
