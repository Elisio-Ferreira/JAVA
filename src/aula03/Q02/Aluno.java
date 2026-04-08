package aula03.Q02;

class Aluno {
    String nome;
    double n1;
    double n2;

    double calcularMedia() {
        return (n1 + n2) / 2;
    }

    String verificarSituacao() {
        double media = calcularMedia();

        if (media >= 70) {
            return "APROVADO";
        } else if (media < 40) {
            return "REPROVADO";
        } else {
            return "FINAL";
        }
    }
}
