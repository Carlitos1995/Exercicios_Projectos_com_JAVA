/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fc.webservices;

/**
 *
 * @author Pastorado de Bereia
 */
public class Salario {
    private double INSS;
    private double salarioLiquido;
    private double salarioBruto;
    private double salarioHora;

    public double getINSS(){
        return INSS;
    }

    public void setINSS(double percentagem){
        this.INSS = percentagem*getSalarioBruto();
    }

    public double getSalarioLiquido(){
        return salarioLiquido;
    }

    public void setSalarioLiquido(){
        this.salarioLiquido = getSalarioBruto()-getINSS();
    }

    public double getSalarioBruto(){
        return salarioBruto;
    }

    public void setSalarioBruto(double horas){
        this.salarioBruto = horas*getSalarioHora();
    }

    public double getSalarioHora(){
        return salarioHora;
    }

    public void setSalarioHora(double salarioHora){
        this.salarioHora = salarioHora;
    }
    
    public double getSalario(int horas){
    
    
    setSalarioHora(200);
    setSalarioBruto(horas);
    setINSS(0.1);
    setSalarioLiquido();
    return getSalarioLiquido();


    } 
}
