package aula05;

public class Cirurgiao extends Medico {

    public Cirurgiao(boolean trabalhaNoHospital) {
        super(trabalhaNoHospital);
    }

    @Override
    public void tratarPaciente() {
        System.out.println("Tratando paciente com cirurgia...");
    }

    public void fazerIncisao() {
        System.out.println("Fazendo incisão...");
    }
}