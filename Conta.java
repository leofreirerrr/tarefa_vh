package br.ufpa.tdd;
import java.util.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Conta {
    private int saldo;
    private  ArrayList<String> extrato = new ArrayList<String>();

    public Conta() {
        saldo = 0;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public ArrayList<String> getExtrato() {
        return extrato;
    }

    public void depositar(int valor){
        saldo+=valor;
        String mensagem = "Depósito de ";
        mensagem += Integer.toString(valor);
        LancExtrato(mensagem);
    }

    public void LancExtrato(String mensg){
        extrato.add(mensg);
    }

    public void saque(int valor){
        saldo-=valor;
        String mensagem = "Saque de ";
        mensagem += Integer.toString(valor);
        LancExtrato(mensagem);
    }



}