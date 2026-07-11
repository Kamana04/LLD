package PaymentGateway.transaction;

import PaymentGateway.instrument.InstrumentController;
import PaymentGateway.instrument.InstrumentDO;

import java.util.*;

public class TransactionService {
    public static Map<Integer, List<Transaction>> userVsTransactionList = new HashMap<>();
    InstrumentController instrumentController;
    Processor processor;

    public TransactionService() {
        this.instrumentController = new InstrumentController();
        this.processor = new Processor();
    }

    public List<Transaction> getTransactionHistory(int userId) {
        return userVsTransactionList.get(userId);
    }

    public TransactionDO makePayment(TransactionDO transactionDO) {
        //validate details

        //load sender instrument details which need to be passed to processor
        InstrumentDO senderInstrumentById = instrumentController.getInstrumentById(transactionDO.getSenderUserId(),
                transactionDO.getDebitInstrumentId());

        //load receiver instrument details which need to be passed to processor
        InstrumentDO receiverInstrumentById = instrumentController.getInstrumentById(transactionDO.getReceiverUserId(),
                transactionDO.getCreditInstrumentId());

        //pass details to processor
        processor.processPayment(senderInstrumentById,receiverInstrumentById);

        //based on processor response, we will set the status. for now har coding it to SUCCESS
        Transaction transaction = new Transaction();
        transaction.setTransactionId(new Random().nextInt(100-10)+10);
        transaction.setAmount(transactionDO.getAmount());
        transaction.setSenderUserId(transactionDO.getSenderUserId());
        transaction.setReceiverUserId(transactionDO.getReceiverUserId());
        transaction.setDebitInstrumentId(transactionDO.getDebitInstrumentId());
        transaction.setCreditInstrumentId(transactionDO.getCreditInstrumentId());
        transaction.setTransactionStatus(TrsansactionStatus.SUCCESS);

        //history
        List<Transaction> senderTxnsList  = userVsTransactionList.get(transactionDO.getSenderUserId());
        if (senderTxnsList == null) {
            senderTxnsList = new ArrayList<>();
            userVsTransactionList.put(transactionDO.getSenderUserId(), senderTxnsList);
        }
        senderTxnsList.add(transaction);

        List<Transaction> receiverTxnsList = userVsTransactionList.get(transactionDO.getReceiverUserId());
        if (receiverTxnsList == null) {
            receiverTxnsList = new ArrayList<>();
            userVsTransactionList.put(transactionDO.getReceiverUserId(), receiverTxnsList);
        }
        receiverTxnsList.add(transaction);

        transactionDO.setTransactionId(transaction.getTransactionId());
        transactionDO.setTransactionStatus(transaction.getTransactionStatus());
        return transactionDO;


    }
}
