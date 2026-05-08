/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;
import Model.Carro;
/**
 *
 * @author Admin
 */
public class TesteCarro {
    public static void main(String[] args){
        Carro c1 = new Carro();
        
        c1.setModelo("BYD Seal");
        c1.setPlaca("GHJ1F45");
        c1.setValor(299990.90);
        
        c1.mostrarInfo();
    }
}
