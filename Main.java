
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("UNIFAN - Centro Universitário Alfredo Nasser\n" +
                "Professor: Brenno Pimenta\n" +
                "Aluno: Juao Otávio Gonçalves de Almeida\n" +
                "Turma ESN2A\n\n" +
                "Quiz de Curiosidades e\n" +
                "Informações sobre One Piece\n\n");

        ArrayList<Questao> listaQuestoes = new ArrayList<>();

        Questao q1 = new Questao();
        Questao q2 = new Questao();
        Questao q3 = new Questao();
        Questao q4 = new Questao();
        Questao q5 = new Questao();
        Questao q6 = new Questao();
        Questao q7 = new Questao();
        Questao q8 = new Questao();
        Questao q9 = new Questao();
        Questao q10 = new Questao();
        Questao q11 = new Questao();
        Questao q12 = new Questao();
        Questao q13 = new Questao();
        Questao q14 = new Questao();
        Questao q15 = new Questao();

        listaQuestoes.add(q1);
        listaQuestoes.add(q2);
        listaQuestoes.add(q3);
        listaQuestoes.add(q4);
        listaQuestoes.add(q5);
        listaQuestoes.add(q6);
        listaQuestoes.add(q7);
        listaQuestoes.add(q8);
        listaQuestoes.add(q9);
        listaQuestoes.add(q10);
        listaQuestoes.add(q11);
        listaQuestoes.add(q12);
        listaQuestoes.add(q13);
        listaQuestoes.add(q14);
        listaQuestoes.add(q15);

        // QUESTÕES FÁCEIS

        q1.pergunta = "Q1) Qual é o nome do protagonista de One Piece?";
        q1.opcaoA = "A) Roronoa Zoro";
        q1.opcaoB = "B) Monkey D. Luffy";
        q1.opcaoC = "C) Sanji";
        q1.opcaoD = "D) Trafalgar Law";
        q1.opcaoE = "E) Portgas D. Ace";
        q1.correta = "B";

        q2.pergunta = "Q2) Qual é o sonho de Roronoa Zoro?";
        q2.opcaoA = "A) Encontrar o One Piece";
        q2.opcaoB = "B) Ser o homem mais rico do mundo";
        q2.opcaoC = "C) Tornar-se o maior espadachim do mundo";
        q2.opcaoD = "D) Encontrar All Blue";
        q2.opcaoE = "E) Tornar-se um almirante";
        q2.correta = "C";

        q3.pergunta = "Q3) Qual é o nome do navio dos Chapéus de Palha após o Going Merry?";
        q3.opcaoA = "A) Red Force";
        q3.opcaoB = "B) Polar Tang";
        q3.opcaoC = "C) Moby Dick";
        q3.opcaoD = "D) Thousand Sunny";
        q3.opcaoE = "E) Oro Jackson";
        q3.correta = "D";

        q4.pergunta = "Q4) Qual personagem é conhecido como o cozinheiro dos Chapéus de Palha?";
        q4.opcaoA = "A) Usopp";
        q4.opcaoB = "B) Franky";
        q4.opcaoC = "C) Brook";
        q4.opcaoD = "D) Jinbe";
        q4.opcaoE = "E) Sanji";
        q4.correta = "E";

        q5.pergunta = "Q5) Qual é o nome da navegadora dos Chapéus de Palha?";
        q5.opcaoA = "A) Nami";
        q5.opcaoB = "B) Robin";
        q5.opcaoC = "C) Vivi";
        q5.opcaoD = "D) Perona";
        q5.opcaoE = "E) Boa Hancock";
        q5.correta = "A";


        // QUESTÕES DE DIFICULDADE MÉDIA

        q6.pergunta = "Q6) Qual era o nome da fruta utilizada por Ace?";
        q6.opcaoA = "A) Mera Mera no Mi";
        q6.opcaoB = "B) Goro Goro no Mi";
        q6.opcaoC = "C) Magu Magu no Mi";
        q6.opcaoD = "D) Hie Hie no Mi";
        q6.opcaoE = "E) Pika Pika no Mi";
        q6.correta = "A";

        q7.pergunta = "Q7) Qual é o nome da ilha onde fica o laboratório de Vegapunk?";
        q7.opcaoA = "A) Dressrosa";
        q7.opcaoB = "B) Egghead";
        q7.opcaoC = "C) Whole Cake";
        q7.opcaoD = "D) Punk Hazard";
        q7.opcaoE = "E) Zou";
        q7.correta = "B";

        q8.pergunta = "Q8) Quem foi o primeiro membro a entrar na tripulação de Luffy?";
        q8.opcaoA = "A) Nami";
        q8.opcaoB = "B) Usopp";
        q8.opcaoC = "C) Sanji";
        q8.opcaoD = "D) Zoro";
        q8.opcaoE = "E) Chopper";
        q8.correta = "D";

        q9.pergunta = "Q9) Qual é o nome da organização criminosa liderada por Crocodile em Alabasta?";
        q9.opcaoA = "A) CP9";
        q9.opcaoB = "B) Baroque Works";
        q9.opcaoC = "C) Donquixote Family";
        q9.opcaoD = "D) Germa 66";
        q9.opcaoE = "E) Cross Guild";
        q9.correta = "B";

        q10.pergunta = "Q10) Quem foi o responsável por ensinar Luffy a utilizar o Haki durante o treinamento de dois anos?";
        q10.opcaoA = "A) Shanks";
        q10.opcaoB = "B) Silvers Rayleigh";
        q10.opcaoC = "C) Dracule Mihawk";
        q10.opcaoD = "D) Garp";
        q10.opcaoE = "E) Sengoku";
        q10.correta = "B";


        // QUESTÕES DIFÍCEIS

        q11.pergunta = "Q11) Qual era o nome do navio utilizado pelos Piratas de Roger?";
        q11.opcaoA = "A) Moby Dick";
        q11.opcaoB = "B) Oro Jackson";
        q11.opcaoC = "C) Red Force";
        q11.opcaoD = "D) Polar Tang";
        q11.opcaoE = "E) Victoria Punk";
        q11.correta = "B";

        q12.pergunta = "Q12) Qual era o nome do antigo reino cuja existência está relacionada ao Século Perdido?";
        q12.opcaoA = "A) Reino de Alabasta";
        q12.opcaoB = "B) Reino de Goa";
        q12.opcaoC = "C) Reino Antigo";
        q12.opcaoD = "D) Reino de Germa";
        q12.opcaoE = "E) Reino de Dressrosa";
        q12.correta = "C";

        q13.pergunta = "Q13) Qual é o nome da arma ancestral associada à ilha dos homens-peixe?";
        q13.opcaoA = "A) Uranus";
        q13.opcaoB = "B) Pluton";
        q13.opcaoC = "C) Poseidon";
        q13.opcaoD = "D) Mother Flame";
        q13.opcaoE = "E) Ancient Kingdom";
        q13.correta = "C";

        q14.pergunta = "Q14) Qual era o nome da tripulação de Rocks D. Xebec?";
        q14.opcaoA = "A) Piratas do Sol";
        q14.opcaoB = "B) Piratas do Roger";
        q14.opcaoC = "C) Piratas das Feras";
        q14.opcaoD = "D) Piratas Rocks";
        q14.opcaoE = "E) Piratas do Barba Branca";
        q14.correta = "D";

        q15.pergunta = "Q15) Qual é o nome do cientista que criou os Poneglyphs, segundo a história de One Piece?";
        q15.opcaoA = "A) Vegapunk";
        q15.opcaoB = "B) Clover";
        q15.opcaoC = "C) Tom";
        q15.opcaoD = "D) Kozuki Sukiyaki";
        q15.opcaoE = "E) Os ancestrais do clã Kozuki";
        q15.correta = "E";


        // EXECUÇÃO DO QUIZ

        int acertos = 0;

        for (Questao q : listaQuestoes) {
            q.escrevaQuestao();

            String resposta = q.leiaResposta();

            if (q.isCorreta(resposta)) {
                acertos++;
            }
        }

        int quant = listaQuestoes.size();
        double porcentagem = ((double) acertos / quant) * 100;

        System.out.println("----------------------------------------------------------");

        System.out.println("\n---- Resultado Final ----");
        System.out.println("Você acertou " + acertos + " de " + quant + " questões.");
        System.out.printf("A sua porcentagem de acertos é: %.2f%%\n", porcentagem);

        if (porcentagem == 100) {
            System.out.println("Incrível! Você conhece One Piece de verdade!");
        } else if (porcentagem >= 65) {
            System.out.println("Parabéns! Você é um grande conhecedor de One Piece!");
        } else if (porcentagem >= 10) {
            System.out.println("Você consegue! Continue acompanhando essa aventura!");
        } else {
            System.out.println("Parece que você ainda precisa assistir mais One Piece!");
        }

        System.out.println("----------------------------------------------------------");
        System.out.println("Obrigado por participar deste quiz! ツ");
    }
}
