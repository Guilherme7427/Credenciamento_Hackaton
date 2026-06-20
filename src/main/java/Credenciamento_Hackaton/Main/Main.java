package Credenciamento_Hackaton.Main;

import Credenciamento_Hackaton.Categorias.Desenvolvedor;
import Credenciamento_Hackaton.Categorias.Designer;
import Credenciamento_Hackaton.Participante.Participante;

import java.io.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== CREDENCIAMENTO DE HACKATON");
        String patchBruto = "src/main/java/Credenciamento_Hackaton/inscricoes_brutas.txt";
        List<Participante> participantes = new ArrayList<>();
        List<String> erros = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(patchBruto))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] dados = line.split(";");
                Integer idade = null;
                try {
                    idade = Integer.parseInt(dados[2]);
                } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                    erros.add(line);
                }
                try {
                    if (dados[0].equalsIgnoreCase("DEV")) {
                        participantes.add(new Desenvolvedor(dados[1], idade, dados[3], dados[4]));
                    } else if (dados[0].equalsIgnoreCase("DESIGN")) {
                        participantes.add(new Designer(dados[1], idade, dados[3], dados[4]));
                    } else {
                        erros.add(line);
                    }
                } catch (Exception e) {
                    erros.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Pasta não encntrada ou não foi criada!" + e.getMessage());
        }
        System.out.println("Digite o diretorio onde você quer os 2 arquivos: ");
        String path = sc.nextLine();

        String patchAprovado = path +"\\aprovados_hackathon.txt";
        String patchReprovado = path +"\\pendencias_inscricao.txt";
        try (BufferedWriter bwE = new BufferedWriter(new FileWriter(patchReprovado))){
            for (String erro : erros){
                bwE.write(erro);
                bwE.newLine();
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        try (BufferedWriter bwA = new BufferedWriter(new FileWriter(patchAprovado))) {
            for (Participante participante : participantes) {
                bwA.write(participante.toString());
                bwA.newLine();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
