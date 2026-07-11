package PaymentGateway.instrument;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BankService extends InstrumentService{


    @Override
    public InstrumentDO addInstrument(InstrumentDO instrumentDO) {
        //bank specific logic here
        BankInstrument bankInstrument = new BankInstrument();
        bankInstrument.setInstrumentId(new Random().nextInt(100-10)+10);
        bankInstrument.setAccountNumber(instrumentDO.getAccountNumber());
        bankInstrument.setIfscCode(instrumentDO.getIfscCode());
        bankInstrument.setInstrumentType(InstrumentType.BANK);
        bankInstrument.setUserId(instrumentDO.getUserId());

        List<Instrument> instrumentList = userVsInstrument.get(bankInstrument.userId);

        //first time user adding instrument
        if (instrumentList == null) {
            instrumentList = new ArrayList<>();
            userVsInstrument.put(bankInstrument.userId, instrumentList);
        }
        instrumentList.add(bankInstrument);
        return mapBankInstrumentToInstrumentDO(bankInstrument);

    }

    private InstrumentDO mapBankInstrumentToInstrumentDO(BankInstrument bankInstrument) {
        InstrumentDO instrumentDO = new InstrumentDO();
        instrumentDO.setAccountNumber(bankInstrument.getAccountNumber());
        instrumentDO.setIfscCode(bankInstrument.getIfscCode());
        instrumentDO.setInstrumentType(bankInstrument.getInstrumentType());
        instrumentDO.setInstrumentId(bankInstrument.getInstrumentId());
        instrumentDO.setUserId(bankInstrument.getUserId());
        return instrumentDO;


    }

    @Override
    public List<InstrumentDO> getInstrumentByUserId(int userId) {
        List<Instrument> instrumentList = userVsInstrument.get(userId);
        List<InstrumentDO> userInsrumentFetch = new ArrayList<>();
        for (Instrument instrument : instrumentList) {
            if (instrument.getInstrumentType() == InstrumentType.BANK) {
                userInsrumentFetch.add(mapBankInstrumentToInstrumentDO((BankInstrument) instrument));
            }
        }
        return userInsrumentFetch;
    }
}
