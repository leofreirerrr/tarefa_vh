package br.ufpa.tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    @Test
    void novaContaIniciaComSaldo0() {
        Conta acc = new Conta();
        assertEquals(0, acc.getSaldo());
    }

    @Test
    void novaContacomExtrato0(){
        Conta conta1 = new Conta();
        assertEquals(0, conta1.getExtrato().size());
    }

    @Test
    void depositosaldo(){
        Conta conta2 = new Conta();
        conta2.depositar(10);
        assertEquals(10, conta2.getSaldo());
    }

    @Test
    void depositoCriaLancCorreto(){
        Conta conta3 = new Conta();
        conta3.depositar(10);
        assertEquals(1, conta3.getExtrato().size());
    }

    @Test
    void saqueAlteraValor(){
        Conta conta4 = new Conta();
        conta4.depositar(10);
        conta4.saque(5);
        assertEquals(5, conta4.getSaldo());
    }

    @Test
    void saqueCriaLancCorreto(){
        Conta conta5 = new Conta();
        conta5.depositar(10);
        conta5.saque(5);
        assertEquals(2, conta5.getExtrato().size());
    }

    void depositoCom0LancExcecao(){
        Conta conta6 = new Conta();
        assertThrows()
    }

}