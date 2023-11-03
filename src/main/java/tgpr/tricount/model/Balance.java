package tgpr.tricount.model;



public class Balance {

    User participant;

    private Double payment;

    private Double expense;

    public User getParticipant() {
        return participant;
    }

    public User setParticipant(User participant) {
        this.participant = participant;
        return participant;
    }

    public Balance(User participant) {
        this.participant = participant;
    }


    public Double getPayment() {
        return payment;
    }

    public void setPayment(Double payment) {
        this.payment = payment;
    }

    public Double getExpense() {
        return expense;
    }

    public void setExpense(Double expense) {
        this.expense = expense;
    }

    public Double value(){

        Double value;

        if (expense == null && payment == null) {
            value = null;
        } else if (expense == null) {
            value = payment;
        } else if (payment == null) {
            value = -expense;
        } else {
            value = payment - expense;
        }

        return value;
    }

    public Double pourcentage (){
        Double pourcentage ;

        if (value()==null) {
            pourcentage  = null;
        } else {
            if (getExpense()==0)
                pourcentage = 0.0;
            else
                pourcentage = value()/getExpense();
        }
        return pourcentage ;
    }

}


