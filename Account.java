package com.example.demo;

public class Account {

    int accNo;
    String holderName;
    Bank bank;

    public Account() {}

    

    public Account(int accNo, String holderName, Bank bank) {
        this.accNo = accNo;
        this.holderName = holderName;
        this.bank = bank;
    }




    public void setAccNo(int accNo) {
        this.accNo = accNo;
    }

    
    public int getAccNo() {
        return accNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    @Override
    public String toString() {
        return "Account [accNo=" + accNo +
               ", holderName=" + holderName +
               ", bank=" + bank + "]";
    }
}


class Bank {

    private String bankName;

    public Bank() {}

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    @Override
    public String toString() {
        return "Bank [bankName=" + bankName + "]";
    }
}