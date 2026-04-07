package com.mycompany.exercicio59;
/**
 *
 * @author SILVANACOLLING
 */
public class Frigobar {
    private String nome;
    private int temperatura;
    
    public Frigobar(String nome, int temperatura) throws TemperaturaInvalidaException{
        this.nome=nome;
        this.setTemperatura(temperatura);
    }
    public void setTemperatura(int temperatura) throws TemperaturaInvalidaException{
        if (temperatura < -5 || temperatura > 10 ){ // ===> && é o E lógico ===> || é o "OU" logico
            
            throw new TemperaturaInvalidaException("Temperatura tem que estar entre -5 e 10 graus.");
        }
        this.temperatura = temperatura;
    }
    public String getNome(){
        return nome;
    }
    
    public int getTemperatura(){
        return temperatura;
    }
    
}