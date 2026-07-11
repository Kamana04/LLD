package PaymentGateway;

import PaymentGateway.User.UserController;
import PaymentGateway.User.UserDO;
import PaymentGateway.instrument.InstrumentController;
import PaymentGateway.instrument.InstrumentDO;
import PaymentGateway.instrument.InstrumentType;
import PaymentGateway.transaction.Transaction;
import PaymentGateway.transaction.TransactionController;
import PaymentGateway.transaction.TransactionDO;

import java.util.List;

public class PaymentGateway {
    public static void main(String[] args) {
        System.out.println("\nLLD Code - Payment Gateway\n");

        UserController userController = new UserController();
        InstrumentController instrumentController = new InstrumentController();
        TransactionController transactionController = new TransactionController();

        //ADD User 1
        UserDO userDO1 = new UserDO();
        userDO1.setName("Kamana");
        userDO1.setMail("kamana@me.com");
        UserDO userDetails1 = userController.addUser(userDO1);

        //ADD User 2
        UserDO userDO2 = new UserDO();
        userDO2.setName("Bob");
        userDO2.setMail("Bob@me.com");
        UserDO userDetails2 = userController.addUser(userDO2);

        //ADD Bank to USER 1
        InstrumentDO bankInstrument = new InstrumentDO();
        bankInstrument.setAccountNumber("1234567890");
        bankInstrument.setIfscCode("1234567890");
        bankInstrument.setInstrumentType(InstrumentType.BANK);
        bankInstrument.setUserId(userDetails1.getId());
        bankInstrument.setIfscCode("BA123456");
        InstrumentDO bankInstrumentDetails = instrumentController.addInstrument(bankInstrument);
        System.out.println("Bank Instrument created for User1: " + bankInstrumentDetails.getInstrumentId());

        //ADD Card to User 2
        InstrumentDO cardInstrument = new InstrumentDO();
        cardInstrument.setCardNumber("1234567890");
        cardInstrument.setCvvNumber("1234");
        cardInstrument.setInstrumentType(InstrumentType.CARD);
        cardInstrument.setUserId(userDetails2.getId());
        InstrumentDO cardInstrumentDetails = instrumentController.addInstrument(cardInstrument);
        System.out.println("Card Instrument created for User2: " + cardInstrumentDetails.getInstrumentId());

        //Make Payment
        TransactionDO transactionDO = new TransactionDO();
        transactionDO.setAmount(500);
        transactionDO.setTransactionId(101);
        transactionDO.setSenderUserId(userDetails1.getId());
        transactionDO.setReceiverUserId(userDetails2.getId());
        transactionDO.setDebitInstrumentId(bankInstrumentDetails.getInstrumentId());
        transactionDO.setCreditInstrumentId(cardInstrumentDetails.getInstrumentId());
        transactionController.makePayment(transactionDO);

        // Get all instruments of USER1
        List<InstrumentDO> user1Instruments = instrumentController.getAllInstruments(userDetails1.getId());
        for (InstrumentDO instrumentDO : user1Instruments) {
            System.out.println("\nUser1 Name: " + userDetails1.getName() +
                    "; UserID: " + instrumentDO.getUserId() +
                    "; InstrumentID: " + instrumentDO.getInstrumentId() +
                    "; InstrumentType: " + instrumentDO.getInstrumentType().name());
        }

        // Get all instruments of USER2
        List<InstrumentDO> user2Instruments = instrumentController.getAllInstruments(userDetails2.getId());
        for (InstrumentDO instrumentDO : user2Instruments) {
            System.out.println("\nUser2 Name: " + userDetails2.getName() +
                    "; UserID: " + instrumentDO.getUserId() +
                    "; InstrumentID: " + instrumentDO.getInstrumentId() +
                    "; InstrumentType: " + instrumentDO.getInstrumentType().name());
        }
        
        //Get transaction history of user 1
        List<Transaction> user1TransactionHistory = transactionController.getTransactionHistory(userDetails1.getId());
        for (Transaction txn : user1TransactionHistory) {
            System.out.println("\nUser1 txnID: " + txn.getTransactionId() +
                    "; Amount: " + txn.getAmount() +
                    "; Sender: " + txn.getSenderUserId() +
                    "; Receiver: " + txn.getReceiverUserId());
        }

        //Get transaction history of user 2
        List<Transaction> user2TransactionHistory = transactionController.getTransactionHistory(userDetails2.getId());
        for (Transaction txn : user2TransactionHistory) {
            System.out.println("\nUser2 txnID: " + txn.getTransactionId() +
                    "; Amount: " + txn.getAmount() +
                    "; Receiver: " + txn.getSenderUserId());
        }



    }

}
