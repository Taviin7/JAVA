
import javax.swing.JOptionPane;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 * Classe criada para desmonstrar o principio da herança entre classes
 *
 * @author Otavio Lago
 * @since Classe criada em 11/09/2025
 */
public class Veiculo {

    String marca;
    String modelo;
    String cor;

    //Construtor responsável por criar um objeto na memória
    public Veiculo(String marca, String modelo, String cor) {
        //EM VERDE ATRIBUTO DA CLASSE e em preto paramêtro
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
    }

    //Método comum para exibir os dados de Veículo. Void pois vai printar os dados
    public void exibirDadosVeiculo() {
        System.out.println("\nMarca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
    }

    //Construtor para entrada de dados com GUI
    public Veiculo() {
        this.marca = JOptionPane.showInputDialog("Marca: ");
        this.modelo = JOptionPane.showInputDialog("Modelo: ");
        this.cor = JOptionPane.showInputDialog("Cor: ");
    }

    //Método para exibir os dados por GUI
    public void exibirDadosVeiculoGUI() {
        String msg = "Marca: " + marca;
        msg = msg + "\nModelo: " + modelo
                + "\nCor: " + cor;
        JOptionPane.showMessageDialog(null, msg, "Dados do Veículo", -1);
    }

    @Override
    public String toString() {
        return "Modelo: " + modelo + ", Marca: " + marca + ", Cor: " + cor;
    }
}//fim da classe
