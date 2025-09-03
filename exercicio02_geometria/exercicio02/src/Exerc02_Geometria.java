package exerc02_geometria;

import dimensao.bidimensional.TrianguloRetangulo;

public class Exerc02_Geometria {

    public static void main(String[] args) {
        TrianguloRetangulo tr1 = new TrianguloRetangulo();

        tr1.setCateto1(14.5);
        tr1.setCateto2(48.1);
        tr1.setHipotenusa(51.2);
        tr1.setAlturaHipotenusa(12.3);

        double areaTr1;

        areaTr1 = tr1.calcArea();
        
        System.out.println("Área do triângulo tr1: " + areaTr1);

        double perimetroTr1;
        
        perimetroTr1 = tr1.calcPerimetro();
        
        System.out.println("Perímetro do triângulo tr1: " + perimetroTr1);

        TrianguloRetangulo tr2 = new TrianguloRetangulo(-10, 5, 7, 3);
        
        System.out.println("Área do triângulo tr2: " + tr2.calcArea());
        System.out.println("Perímetro do triângulo tr2: " + tr2.calcPerimetro());        
    }
}

