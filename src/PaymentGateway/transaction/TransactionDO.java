package PaymentGateway.transaction;

public class TransactionDO {

    int transactionId;
    int amount;
    int senderUserId;
    int receiverUserId;
    int debitInstrumentId;
    int creditInstrumentId;
    TrsansactionStatus transactionStatus;

    public TransactionDO() {
    }

    public TransactionDO(int transactionId, int amount, int senderUserId, int receiverUserId, int debitInstrumentId,
                         int creditInstrumentId, TrsansactionStatus transactionStatus) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.senderUserId = senderUserId;
        this.receiverUserId = receiverUserId;
        this.debitInstrumentId = debitInstrumentId;
        this.creditInstrumentId = creditInstrumentId;
        this.transactionStatus = transactionStatus;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getSenderUserId() {
        return senderUserId;
    }

    public void setSenderUserId(int senderUserId) {
        this.senderUserId = senderUserId;
    }

    public int getReceiverUserId() {
        return receiverUserId;
    }

    public void setReceiverUserId(int receiverUserId) {
        this.receiverUserId = receiverUserId;
    }

    public int getDebitInstrumentId() {
        return debitInstrumentId;
    }

    public void setDebitInstrumentId(int debitInstrumentId) {
        this.debitInstrumentId = debitInstrumentId;
    }

    public int getCreditInstrumentId() {
        return creditInstrumentId;
    }

    public void setCreditInstrumentId(int creditInstrumentId) {
        this.creditInstrumentId = creditInstrumentId;
    }

    public TrsansactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TrsansactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    @Override
    public String toString() {
        return "TransactionDO{" +
                "transactionId=" + transactionId +
                ", amount=" + amount +
                ", senderUserId=" + senderUserId +
                ", receiverUserId=" + receiverUserId +
                ", debitInstrumentId=" + debitInstrumentId +
                ", creditInstrumentId=" + creditInstrumentId +
                ", transactionStatus=" + transactionStatus +
                '}';
    }
}
