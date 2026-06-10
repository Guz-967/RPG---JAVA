import java.util.Scanner;



public class PROJETO_FINAL {

    static Scanner scan = new Scanner(System.in);
    static String nome;
    static int semana = 1;
    static int countPergunta = 1;

    //STATUS - TIPO DE DIETA
    static int massaMuscular = 20;
    static int gordura = 40;
    static int determinacao = 50;
    static int energia = 100;
    static int tipoDieta = 0;//NÃO ESTÁ FAZENDO DIETA NO MOMENTO

    //OVERTRAINING - QTD MESES
    static int mesesOvertraining = 0; //Quantos meses de penalidade ainda restam
    

    public static void main(String[] args) {
        mostrarInicio();
        narrarHistoria();

        for (int mes = 1; mes <= 12; mes++) {
            exibirMes(mes);
            exibirStatus();
            for (semana = 1; semana <= 4; semana += 2) {
                exibirSemanas();
                espacamento();
                mostrarPerguntas(countPergunta);
                countPergunta++;
            }
            calcularEvento();
            fazerDieta();
            arrumarStatus();
            verificarOvertraining(mes);
            resetarEnergia();
        }

        verificarFinal();
    }


    static void pausar() {

        System.out.println("\n[Pressione Enter para continuar...]");
        
        while (true) {
            String entrada = scan.nextLine();
                  
            if (entrada.isEmpty()) {
                break;
            }
            
            System.out.println("Entrada inválida! [Pressione apenas Enter]");
        }
    }
    
    static void espacamento() {
        System.out.println();
    }

    static void narrarTexto(String texto, Object... args) {
        System.out.printf(texto, args);
        System.out.println();
        pausar();
    }

    static int validarEscolha() {
        int escolha = 0;
        do {
            while (!scan.hasNextInt()) {
                System.out.print("Escolha inválida. Tente novamente (1 - 3): ");
                scan.next();
            }
            escolha = scan.nextInt();
            scan.nextLine();
            if (escolha < 1 || escolha > 3)
                System.out.print("Digite apenas os números 1, 2 ou 3: ");
        } while (escolha < 1 || escolha > 3);
        return escolha;
    }

    static void arrumarStatus() {
        if (gordura       < 5) {
            gordura       = 5;
        }
        if (massaMuscular < 0) {
            massaMuscular = 0;
        }
        if (energia       < 0) {
            energia       = 0;
        }
        if (determinacao  < 0) {
            determinacao  = 0;
        }
    }

    //SISTEMA DE OVERTRAINING
    static void verificarOvertraining(int mes) {

        // Aplica penalidade dos meses anteriores de overtraining (se ainda houver)
        if (mesesOvertraining > 0) {
            System.out.println("+========================================+");
            System.out.println("|  !!! PENALIDADE DE OVERTRAINING ATIVA !!!  |");
            System.out.println("+========================================+");
            System.out.printf("  Seu corpo ainda está se recuperando! (%d mês(es) restante(s))\n", mesesOvertraining);
            System.out.println("  | Massa Muscular  -5  |  Determinação  -8  |");
            System.out.println("+========================================+");
            espacamento();
            massaMuscular -= 5;
            determinacao  -= 8;
            mesesOvertraining--;
            arrumarStatus();
            pausar();
        }

        // Verifica se este mês gerou novo overtraining (energia zerada)
        if (energia <= 0 && mesesOvertraining == 0 && mes > 2) {
            System.out.println("+==========================================+");
            System.out.println("|         !! OVERTRAINING !!               |");
            System.out.println("+==========================================+");
            System.out.printf("  %s forçou demais e entrou em overtraining!\n", nome);
            System.out.println("  Seu corpo não aguentou o volume de treino.");
            System.out.println("  Nos próximos 2 meses você sofrerá penalidades:");
            System.out.println("  | Massa Muscular  -5  |  Determinação  -8  |");
            System.out.println("+==========================================+");
            espacamento();
            mesesOvertraining = 2;
            pausar();
        }
    }

    static void resetarEnergia() {
        energia += 40;
        if (energia > 110) {
            energia = 110;
        }
        System.out.printf("Sua energia foi recuperada para %d.\n", energia);
        espacamento();
    }

    //INTERFACE
    static void mostrarInicio() {
        System.out.println("+==========================+");
        System.out.println("|   RUMO AO PRÓXIMO NÍVEL  |");
        System.out.println("+==========================+\n");
        System.out.println("|================================|");
        System.out.print("Insira o nome do seu personagem: ");
        validarNome();
    }
    
    static void validarNome(){
        int maxCaracter = 20;
        
        String texto;
        
        do {
            texto = scan.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("O nome não pode ficar vazio!");
            }

        } while (texto.isEmpty());

        if(texto.length() > maxCaracter){
            nome = texto.substring(0, maxCaracter);
        } else{
            nome = texto;
        }
        
        System.out.println("|================================|");
    }
    static void exibirStatus() {
        System.out.println("+====================+");
        System.out.println("|       STATUS       |");
        System.out.println("+====================+");
        System.out.printf( "| Personagem: %s     |\n", nome);
        System.out.println("+====================+");
        System.out.printf( "| Massa Muscular: %3d |\n", massaMuscular);
        System.out.printf( "| Gordura:        %3d |\n", gordura);
        System.out.printf( "| Determinação:  %3d |\n", determinacao);
        System.out.printf( "| Energia:        %3d |\n", energia);
        if (mesesOvertraining > 0)
            System.out.printf( "| ! Overtraining: %2d mês(es) |\n", mesesOvertraining);
        System.out.println("+====================+");
        espacamento();
    }

    static void exibirMes(int mes) {
        System.out.println("---------------------");
        System.out.printf( "//  MÊS %2d de 12  //\n", mes);
        System.out.println("---------------------");
        espacamento();
    }

    static void exibirSemanas() {
        System.out.printf("| Semanas:  %d - %d |\n", semana, (semana + 1));
    }

    static void exibirGameOver() {
        System.out.println("+==============================+");
        System.out.println("|          GAME OVER           |");
        System.out.println("+==============================+");
        exibirStatus();
        espacamento();
        narrarTexto("É, você escolheu o inferno conhecido do que um céu desconhecido, deve estar se sentindo muito bem né?");
        narrarTexto("Você achou mesmo que fazendo exatamente as mesmas coisas de novo e de novo você iria evoluir?");
        narrarTexto("Achou errado, OTÁRIO.");
        narrarTexto("No tempo que você passa repetindo os mesmos exercícios, mesma carga e mesmo estímulo, o Apollo ganha cada vez mais músculos.");
        narrarTexto("'Nossa, mas também'");
        narrarTexto("E você? Sem shape e sem namorada.");
        narrarTexto("Um verdadeiro GAME OVER");
        
    }

    //HISTÓRIA
    static void narrarHistoria() {
        narrarTexto("%s acorda atrasado, corre para a escola e, no caminho, esbarra na garota por quem é apaixonado, Julia.", nome);
        narrarTexto("Ele tenta uma conversa, mas ela apenas o olha torto e se afasta. Dia péssimo.");
        narrarTexto("Na volta para casa, %s vê Apollo — o crush da garota — saindo da academia com um físico de semideus.", nome);
        narrarTexto("Algo acende por dentro. Se é isso que ela quer ver... então é isso que ele vai se tornar.");
        narrarTexto("Começa hoje. %s entra na academia pela primeira vez na vida.", nome);
    }

    static void mostrarPerguntas(int numPergunta) {
        switch (numPergunta) {
            case  1 -> pergunta1();
            case  2 -> pergunta2();
            case  3 -> pergunta3();
            case  4 -> pergunta4();
            case  5 -> pergunta5();
            case  6 -> pergunta6();
            case  7 -> pergunta7();
            case  8 -> pergunta8();
            case  9 -> pergunta9();
            case 10 -> pergunta10();
            case 11 -> pergunta11();
            case 12 -> pergunta12();
            case 13 -> pergunta13();
            case 14 -> pergunta14();
            case 15 -> pergunta15();
            case 16 -> pergunta16();
            case 17 -> pergunta17();
            case 18 -> pergunta18();
            case 19 -> pergunta19();
            case 20 -> pergunta20();
            case 21 -> pergunta21();
            case 22 -> pergunta22();
            case 23 -> pergunta23();
            case 24 -> pergunta24();
        }
    }

    //EVENTO ALEATÓRIO 
    static void calcularEvento() {
        int numAleatorio = (int)(Math.random() * 200) + 1;
        espacamento();

        if (numAleatorio <= 15) {

            System.out.println("[ EVENTO DO MÊS ]");
            System.out.println("-Evento: Lesão leve no treino!");
            System.out.printf("-%s forçou demais e sofreu uma distensão. Precisou reduzir o ritmo por alguns dias.\n", nome);

            energia       -= 20;
            massaMuscular -= 2;
            determinacao  -= 5;

            narrarTexto("[Energia -%d | Massa Muscular -%d | Determinação -%d]\n", 20, 2, 5);

        } else if (numAleatorio <= 30) {

            System.out.println("[ EVENTO DO MÊS ]");
            System.out.println("-Evento: Semana perfeita de dieta e sono!");
            System.out.printf("-%s dormiu bem, comeu direito e sentiu o corpo responder.\n", nome);

            massaMuscular += 2;
            gordura       -= 1;
            energia       += 10;

            narrarTexto("[Massa Muscular +%d | Gordura -%d | Energia +%d]\n", 2, 1, 10);

        } else if (numAleatorio <= 50) {

            System.out.println("[ EVENTO DO MÊS ]");
            System.out.println("-Evento: Semana de farra e junk food!");
            System.out.printf("-Promoção do McDonalds, festa na sexta e pizza no domingo. %s não resistiu.\n", nome);

            gordura       += 5;
            determinacao  -= 3;
            energia       -= 10;

            narrarTexto("[Gordura +%d | Determinação -%d | Energia -%d]\n", 5, 3, 10);

        } else if (numAleatorio <= 65) {

            System.out.println("[ EVENTO DO MÊS ]");
            System.out.println("-Evento: Encontro inspirador na academia!");
            System.out.printf("-Um veterano notou %s treinando e deu dicas valiosas de técnica e mentalidade.\n", nome);

            
            determinacao  += 8;
            massaMuscular += 1;

            narrarTexto("[Determinação +%d | Massa Muscular +%d\n]", 8, 1);

        } else if (numAleatorio <= 80) {

            System.out.println("[ EVENTO DO MÊS ]");
            System.out.println("-Evento: Semana corrida de provas e trabalhos!");
            System.out.printf("-%s mal conseguiu dormir. Os treinos foram curtos e sem foco.\n", nome);

            energia       -= 15;
            determinacao  -= 5;

            narrarTexto("[Energia -%d | Determinação -%d]\n", 15, 5);

        }

        arrumarStatus();
        espacamento();
    }

    //FINAIS
    static void verificarFinal() {
        espacamento();

        
        if (massaMuscular > 125 && gordura < 20 && determinacao >= 70) {
            finalOlimpo();
         } else if (gordura > 50 && determinacao < 60) {
            finalSanfona();
         } else if (massaMuscular < 78) {
            finalFrustacao();
         } else if (massaMuscular >= 78 && massaMuscular <= 125 && gordura < 35 && determinacao >= 45) {
            finalSaudavel();
         } else {
            finalPadrao();
         }
        espacamento();
        System.out.println("+==========================+");
        System.out.println("|       FIM DE JORNADA     |");
        System.out.println("+==========================+");
        exibirStatus();
    }

    static void finalOlimpo() {
        System.out.println("+====================+");
        System.out.println("|  FINAL: O OLÍMPO   |");
        System.out.println("+====================+");
        narrarTexto("Um ano atrás você entrou na academia sem saber usar uma máquina sequer.");
        narrarTexto("Apenas em busca de um shape maneiro para impressionar Julia.");
        narrarTexto("Hoje, você " + nome + " sobe no palco de um campeonato regional de fisiculturismo.");
        narrarTexto("Apollo está na plateia. Ele aplaude de pé.");
        narrarTexto("Você não treinou pra ele. Mas é bom esfregar na cara que você conseguiu.");
        narrarTexto("Agora, além de ter um dos melhores físicos da academia, seu shape conquistou Julia.");
        narrarTexto("Que se apaixonou por cada centímetro de massa que você colocou.");
        narrarTexto("Você terminou como um verdadeiro vitorioso, não por ter vencido Apollo na sua competição mental.");
        narrarTexto("Mas por ter provado para si mesmo que tudo é possível se batalhar por isso.");
    }

    static void finalSaudavel() {
        System.out.println("+====================+");
        System.out.println("| FINAL: O SAUDÁVEL  |");
        System.out.println("+====================+");
        narrarTexto("Você não virou o Ramon Dino. Mas também não é mais o mesmo grilo de antes.");
        narrarTexto(nome + " olha no espelho e, pela primeira vez, gosta do que vê.");
        narrarTexto("Corpo atlético, energia alta, sono melhor.");
        narrarTexto("E você conquistou a garota, boa mulecote.");
        narrarTexto("O shape realmente faz milagres, não é?");
    }

    static void finalSanfona() {
        System.out.println("+=========================+");
        System.out.println("| FINAL: EFEITO SANFONA  |");
        System.out.println("+=========================+");
        narrarTexto("Você ganhou músculos, sim. Mas o McDonalds nunca te abandonou.");
        narrarTexto(nome + " olha pro espelho e vê os resultados.");
        narrarTexto("Só tem um problema, eles estão debaixo dessa pochete de carne que você chama de barriga.");
        narrarTexto("O instrutor Beto suspira fundo e fala: 'Corpo se faz na cozinha, não só na academia, ainda te avisei'.");
        narrarTexto("Você treinou muito. Mas comeu o dobro.");
        narrarTexto("Passou a jornada inteira com uma fome equivalente a 5 dragões.");
        narrarTexto("Ano que vem, talvez você ouça o que o Beto tinha pra dizer sobre dieta.");
        narrarTexto("Ah, só pra te lembrar, você tomou um belo pé na bunda pela Júlia.");
        narrarTexto("Ela só tem olhos para o Apollo agora.");
        narrarTexto("Mas pensa pelo lado bom... espera, não tem lado bom, então só pensa mesmo.");
    }

    static void finalFrustacao() {
        System.out.println("+====================+");
        System.out.println("| FINAL: FRUSTRAÇÃO  |");
        System.out.println("+====================+");
        narrarTexto("Um ano inteiro passou.");
        narrarTexto("Você, " + nome + ", olha pro espelho e a diferença é... quase nenhuma.");
        narrarTexto("Faltou frequência. Faltou consistência. Faltou disciplina.");
        narrarTexto("Treinar quando você está motivado é mole. O difícil é ir quando não quer.");
        narrarTexto("Você ainda tem tempo. Mas o tempo não espera por quem fica esperando a vontade chegar.");
        narrarTexto("Você ainda olha pra Julia e Apollo conversando, e aquele sentimento de inutilidade bate forte.");
        narrarTexto("Também, um ano e não mudou nada, mas não fique assim, você ainda pode tentar de novo.");
    }

    static void finalPadrao() {
        System.out.println("+=================+");
        System.out.println("|  FINAL: PADRÃO  |");
        System.out.println("+=================+");
        narrarTexto("Você não chegou onde sonhou, mas chegou mais longe do que era antes.");
        narrarTexto("Você, " + nome + ", ainda tem um longo caminho pela frente.");
        narrarTexto("Um ano foi só o começo. A pergunta é: você continua ou vai amarelar?");
        
        int chanceGarota = (int)(Math.random() * 2) + 1;
        
        if(chanceGarota == 1){
            narrarTexto("Quase ia me esquecendo.");
            narrarTexto("Por algum milagre divino você conseguiu ficar com a Julia mesmo tendo um shape inferior ao de Apollo.");
            narrarTexto("Você pode não ter ganho a competição, mas saiu com um baita troféu.");
            narrarTexto("Agradeça muito ao seu cupido.");
        } else{
            narrarTexto("Quase ia me esquecendo.");
            narrarTexto("Sem namorinho com a Julia pra você.");
            narrarTexto("Seu shape de mero mortal não chega aos pés do shape de semideus do Apollo.");
            narrarTexto("Acho que passou da hora de você meter uma de Kratos pra cima desse cara.");
            narrarTexto("Só um conselho, não venha me culpar pelo que vai acontecer depois.");
        }
        
    }

    //MÊS 1
    static void pergunta1() {
        narrarTexto("-----PERGUNTA 1-----");
        narrarTexto("Ao entrar na academia você se sente completamente perdido e fica brisando nas coisas ao seu redor.");
        narrarTexto("Várias máquinas, conjuntos de halteres e placas pesadas espalhados pela academia, pessoas de todos os tipos corporais que você possa imaginar, um verdadeiro One Piece na vida real.");
        narrarTexto("E então ao se dirigir para a recepção você vê Apollo treinando e puxando peso num canto.");
        espacamento();
        System.out.println("""
                O instrutor da academia te dá uma ficha de treino, mas você
                se sente tentado a copiar Apollo para mostrar que você
                também é capaz de ser discípulo do Ramon Dino.
                """);
        System.out.println("E agora, o que você faz?");
        System.out.println("1 - Vou pegar a ficha do instrutor e seguir o treino que ele passou.");
        System.out.println("2 - Vou copiar o treino de Apollo, afinal, se ele consegue eu também consigo, não é? Ou vou me sujeitar a pegar peso de frango?");
        System.out.println("3 - Dou meia volta e vou pra casa. Simples assim.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Quem diria que a opção mais óbvia iria te garantir um resultado bom. O instrutor te ajudou nos exercícios e mesmo que você tenha pego a mesma quantidade que o Bob Esponja no supino ainda assim é um grande avanço!");
                massaMuscular += 5;
                energia       += 5;
                determinacao  += 5;
            }
            case 2 -> {
                narrarTexto("Você tentou replicar tudo o que Apollo fazia, mas por conta do seu físico de grilo você não pegou nem 1 terço dos pesos que ele pegava. Nesse dia você não fez as execuções dos exercícios até a falha, você falhou antes de tentar fazer uma execução correta.");
                massaMuscular += 2;
                energia       -= 55;
                determinacao  -= 5;
            }
            case 3 -> {
                narrarTexto("Você fugiu logo de cara, se sente bem com isso?");
                gordura       += 3;
                determinacao  -= 10;
            }
        }
        arrumarStatus();
    }

    static void pergunta2() {
        narrarTexto("-----PERGUNTA 2-----");
        narrarTexto("Depois dos treinos você sentiu dores em lugares que nem sabia que dava pra sentir.");
        narrarTexto("Você está sentindo como se um caminhão tivesse passado por cima de você.");
        narrarTexto("Mas mesmo nesse estado quase deplorável você ainda quer treinar.");
        narrarTexto("Você ainda está no começo e já quer desistir? Virou covarde agora?");
        espacamento();
        System.out.println("""
                Seu instrutor disse que era bom você descansar pelo menos
                duas vezes na semana para se recuperar. Até que faz sentido,
                mas aí você lembra de Apollo, que parece abrir e fechar
                a academia de tanta vez que você já o viu lá.
                """);
        System.out.println("Agora você precisa decidir: segue o conselho do instrutor ou ignora tudo?");
        System.out.println("1 - ****-se o professor, ele não sabe com quem ele está falando, vou continuar treinando do mesmo jeito.");
        System.out.println("2 - Você decide seguir o que o professor falou, mesmo que seu ego não queira.");
        System.out.println("3 - Você decide descansar uma vez na semana para testar, quem sabe não faça os 2 dias de descanso depois.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Boa gênio, foi querer pagar de Goku e tomou no **. As dores aumentaram e você não fez nenhuma progressão de carga.");
                massaMuscular -= 1;
                energia       -= 60;
                determinacao  -= 5;
            }
            case 2 -> {
                narrarTexto("Outra decisão que não teria como dar errado, o cara estudou pra isso né.");
                massaMuscular += 3;
                energia       += 20;
                determinacao  += 5;
            }
            case 3 -> {
                narrarTexto("Você ficou com muitas dores mas se recuperou um pouco, e ainda aumentou os dias de descanso.");
                massaMuscular += 2;
                energia       += 10;
            }
        }
        arrumarStatus();
    }

    //MÊS 2 
    static void pergunta3() {
        narrarTexto("-----PERGUNTA 3-----");
        narrarTexto("Você voltou na academia algumas outras vezes.");
        narrarTexto("Seguiu a ficha do instrutor, treinava quando dava vontade e via Apollo treinando de vez em quando.");
        narrarTexto("Todo dia você pensa em parar de treinar, você está há quase um mês treinando e não mudou nada.");
        narrarTexto("Sério que você abandonou sua 1 hora diária de grind no LOL por isso?");
        espacamento();
        System.out.println("Treinar está sendo muito chato, vou tirar alguns dias para descansar.");
        System.out.println("É isso mesmo que você vai fazer?");
        System.out.println("1 - Sim, e partindo daqui já vou colar no McDonalds.");
        System.out.println("2 - Com certeza, o homem não é de ferro, se até o CBUM descansa por que um mero mortal não poderia?");
        System.out.println("3 - Acho que dá pra aguentar mais alguns dias, você diz.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você sente que fez certo, afinal, quem é o trouxa que vai treinar enquanto tem promoção no MC?");
                gordura       += 5;
                determinacao  -= 8;
                energia       += 5;
            }
            case 2 -> {
                narrarTexto("Com certeza, o homem não é de ferro, se até o CBUM descansa por que um mero mortal não poderia?");
                massaMuscular += 2;
                energia       += 15;
            }
            case 3 -> {
                narrarTexto("Você continuou treinando, mudou alguma coisa? Não, mas é a intenção que conta, não é?");
                massaMuscular += 2;
                energia       -= 40;
                determinacao  += 5;
            }
        }
        arrumarStatus();
    }
    
    static void pergunta4() {
        narrarTexto("-----PERGUNTA 4-----");
        narrarTexto("Você sobreviveu ao primeiro mês e meio.");
        narrarTexto("O espelho ainda não mostra o que você quer.");
        narrarTexto("Mas o instrutor já te olha com menos cara de 'será que ele dura mais outra semana?'");
        narrarTexto("Certo dia, no corredor da escola, você vê a menina que gosta rindo de uma piada do Apollo.");
        narrarTexto("Na sua mente já vem aquela frase 'O que sobra pro beta?'.");
        narrarTexto("Em uma tentativa de esquecer o que você acabou de presenciar você decide descontar seus sentimentos na academia.");
        espacamento();
        System.out.println("""
                Durante seu treino de "peso pena" você nota que um grupo de bombados está rindo.
                A primeira coisa que vem à sua mente é que eles estão rindo de você.
                Isso misturado com o que ocorreu anteriormente faz seu pobre coraçãozinho disparar em ansiedade.
                """);
        System.out.println("Vai fazer o que para se livrar desse sufoco?");
        System.out.println("1 - Vou aumentar o peso obviamente, tenho que mostrar quem manda aqui!");
        System.out.println("2 - Ignorar e focar no músculo. Você ativa a mente blindada.");
        System.out.println("3 - As risadas ecoando na sua mente parecem sugar sua vitalidade, melhor dar uma pausinha no treino. Vai no vestiário esfriar a cabeça.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("O tiro saiu pela culatra. Você não conseguiu completar o movimento, sua postura ficou horrível e no fim eles nem estavam rindo de você. Outra bola fora.");
                energia       -= 40;
                determinacao  -= 5;
            }
            case 2 -> {
                narrarTexto("No final, você descobriu que eles estavam rindo de um vídeo no instagram. Você se sentiu focado igual ao David Goggins, 'they don't know me son!'.");
                massaMuscular += 3;
                determinacao  += 10;
            }
            case 3 -> {
                narrarTexto("Você perdeu o ritmo do treino e voltou a treinar parecendo uma senhorinha na fisioterapia. O medo venceu dessa vez.");
                massaMuscular -= 1;
                energia       -= 10;
                determinacao  -= 8;
            }
        }
        arrumarStatus();
    }

    //MÊS 3
    static void pergunta5() {
        narrarTexto("-----PERGUNTA 5-----");
        narrarTexto("Parabéns " + nome + ", agora você oficialmente já pode começar a falar que faz academia.");
        narrarTexto("Já sabe de cor onde fica cada máquina e até já sabe quem são os NPCs que frequentam a academia.");
        narrarTexto("O problema agora é outro.");
        narrarTexto("Sua motivação inicial virou pó e o que restou foi a dura realidade.");
        narrarTexto("Você se mata de treinar, mas quando olha no espelho, ainda é o mesmo cara de antes.");
        narrarTexto("E pra piorar, a imagem de Apollo vem na sua mente, parece que a cada dia ele está cada vez maior.");
        narrarTexto("Talvez já tenha passado da hora de começar a ter uma alimentação minimamente decente, né?");
        espacamento();
        System.out.println("""
                Você quer dar início na melhora da sua alimentação,
                mas ao mesmo tempo seu corpo que foi moldado
                a uma alimentação de criança mimada não quer abrir mão das besteiras.
                Você sabe que para mudar você tem que abrir mão de algumas coisas,
                mas cabe a você decidir o que fazer.
                """);
        System.out.println("Qual você escolhe?");
        System.out.println("1 - Vou começar a comer igual gente, chega dessa antiga vida.");
        System.out.println("2 - Vou começar a comer mais saudável, mas umas besteiras no final de semana não vão ser tão prejudiciais assim, não é?");
        System.out.println("3 - Deixa a dieta de lado, o que importa mesmo é o treino.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Boa moleque, assim que se fala! Agora os resultados vão vir!");
                energia       += 10;
                determinacao  += 10;
                gordura       -= 3;
                tipoDieta++;
                System.out.println("\n  +++BÔNUS LIBERADO - DIETA RAMON+++");
                System.out.println("    | Modificação nos seguintes status |");
                System.out.println("    |  - 3 gordura  + 2 massa muscular |");
                System.out.println("    |      Ocorre todo fim de mês.     |");
                System.out.println("    |     Agora não tem mais volta!    |");
                espacamento();
            }
            case 2 -> {
                narrarTexto("Bom, só tenha cuidado nos rolezinhos no final de semana.");
                energia       += 10;
                determinacao  += 10;
                gordura       += 3;
                tipoDieta+=2;
                System.out.println("\n  -+-BÔNUS LIBERADO - DIETA ROLEZINHO-+-");
                System.out.println("    | Modificação nos seguintes status  |");
                System.out.println("    | +1 gordura  +2 massa  +5 energia  |");
                System.out.println("    |       Ocorre todo fim de mês.     |");
                System.out.println("    |      Agora não tem mais volta!    |");
                espacamento();
            }
            case 3 -> {
                narrarTexto("Ainda dá pra conseguir resultados assim? Dá, mas a chance de você parecer o Toguro no final é maior.");
                energia       += 10;
                determinacao  += 5;
                gordura       += 8;
                tipoDieta+=3;
                System.out.println("\n  ---BÔNUS LIBERADO - DIETA BARRIL---");
                System.out.println("    |Modificação nos seguintes status|");
                System.out.println("    |   gordura + 3    energia -  5  |");
                System.out.println("    |      Ocorre todo fim de mês.   |");
                System.out.println("    |    Agora não tem mais volta!   |");
                espacamento(); 
            }
        }
        arrumarStatus();
    }
    
    static void fazerDieta(){
        switch (tipoDieta){
            case 1:
                System.out.println("---------------------------------------------");
                System.out.println("    +++BÔNUS DE DIETA - DIETA RAMON!+++"      );
                System.out.println("     +++MENOS GORDURA E MAIS MASSA!+++       ");
                System.out.println("|-3 gordura - + 2 massa muscular + 7 energia|");
                System.out.println("=============================================");
                espacamento();
                gordura       -= 3;
                energia     += 7;
                massaMuscular += 1;
                break;
            case 2:
                System.out.println("---------------------------------------");
                System.out.println("+-+BÔNUS DE DIETA - DIETA ROLEZINHO!+-+");
                System.out.println(" +-+MAIS MASSA E ENERGIA EXTRA!+-+  ");
                System.out.println("    +-+MAS GORDURA NÃO CAI TANTO+-+   ");
                System.out.println(" |-1 gordura  +2 massa  +5 energia|  ");
                System.out.println("=======================================");
                espacamento();
                gordura       -= 1;
                massaMuscular += 1;
                energia       += 5;
                break; 
            case 3:
                System.out.println("------------------------------------");
                System.out.println("---BÔNUS DE DIETA - DIETA BARRIL!---");
                System.out.println("  ---MAIS GORDURA E CANSAÇO---  ");
                System.out.println(" |+3 gordura - - 5 energia   | ");
                System.out.println("=====================================");
                espacamento();
                gordura  += 3;
                energia  -= 5;
                break;
        }
        arrumarStatus();
    }

    static void pergunta6() {
        narrarTexto("-----PERGUNTA 6-----");
        narrarTexto("Depois do treino, você para na frente do espelho da academia.");
        narrarTexto("A camiseta parece que está vestindo diferente, o braço parece um pouco maior, o peitoral começou a aparecer minimamente.");
        narrarTexto("Mas aí Apollo passa atrás de você, e o desgraçado parece um caminhão de músculos ambulante.");
        narrarTexto("Na mesma hora, seu mundo cai e toda a sua evolução parece desaparecer.");
        narrarTexto("Você abaixa a camiseta devagar e fica encarando seu reflexo. '3 meses pra isso?', você diz.");
        narrarTexto("Pela primeira vez desde que começou, você sente que talvez esteja criando expectativas altas demais... ou baixas demais.");
        narrarTexto("E agora sua mente começa a entrar numa guerra entre orgulho e frustração.");
        espacamento();
        System.out.println("O que você faz?");
        System.out.println("1 - Não vai ter jeito, se eu quiser alcançar ele eu vou ter que meter o louco e treinar mais pesado.");
        System.out.println("2 - Comparar meu começo com Apollo é idiotice. O cara já está em outro nível.");
        System.out.println("3 - O cara tem o shape de um deus grego, é impossível de alcançar.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Até que você aguentou os treinos, mas sua energia foi por água abaixo.");
                massaMuscular += 6;
                energia       -= 50;
                determinacao  += 10;
            }
            case 2 -> {
                narrarTexto("Pela primeira vez você percebe que estava ignorando toda sua evolução só porque comparava seu corpo com o de outra pessoa. Você saiu da academia menos ansioso e mais focado no próprio progresso.");
                massaMuscular += 6;
                energia       += 10;
                determinacao  += 12;
                gordura       -= 2;
            }
            case 3 -> {
                narrarTexto("A dúvida ficava martelando na sua cabeça os treinos. Você ainda levantou os pesos, ainda fez as séries, mas sem aquela fome absurda de evolução que tinha antes.");
                massaMuscular += 3;
                energia       -= 15;
                determinacao  -= 15;
            }
        }
        arrumarStatus();
    }

    //MÊS 4 
    static void pergunta7() {
        narrarTexto("-----PERGUNTA 7-----");
        narrarTexto("Quatro meses atrás você mal conseguia fazer uma série de agachamento sem segurar no corrimão.");
        narrarTexto("Hoje você desce dois lances de escada carregando as compras e não sente nada.");
        narrarTexto("Não é o shape dos sonhos. Mas é diferente do que era.");
        narrarTexto("O problema é que você está exatamente no meio do caminho.");
        narrarTexto("Longe demais do começo para desistir, mas longe demais do fim para comemorar. E esse é o lugar mais perigoso de todos.");
        espacamento();
        System.out.println("O que você faz?");
        System.out.println("1 - Costas — vou meter um treinhão, vou ficar com elas no estilo casco de tartaruga.");
        System.out.println("2 - Peito — supino pesado, quero ver o peito crescer.");
        System.out.println("3 - Perna — preciso aumentar o tamanho desses cambitos.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você parte para o puxador e o remador. O professor corrige sua postura duas vezes.");
                narrarTexto("No final, você sente as costas bombadas e os ombros pesados do jeito certo.");
                massaMuscular += 6;
                energia       -= 30;
                determinacao  += 5;

                if (determinacao >= 70) {
                    espacamento();
                    System.out.println("Hoje você está no pique para treinar. Deseja fazer abdômen também?");
                    System.out.println("1 - Fazer abdominais também.");
                    System.out.println("2 - Ir embora, foi suficiente.");
                    int subEscolha = validarEscolha();
                    if (subEscolha == 1) {
                        narrarTexto("Aê sim! Agora essa pança vai ficar quadrada igual tanque de lavar roupa!");
                        determinacao  += 10;
                        gordura       -= 5;
                        energia       -= 40;
                    } else {
                        narrarTexto("Você foi embora. Descanso também é parte do treino.");
                        energia += 10;
                    }
                }
            }
            case 2 -> {
                narrarTexto("Supino reto, supino inclinado, crucifixo. Você começa bem, mas na terceira série trava o peso na metade.");
                narrarTexto("Um cara do lado te ajuda sem você pedir. Constrangedor, mas você termina.");
                massaMuscular += 5;
                energia       -= 30;

                espacamento();
                System.out.println("Ao final do treino você sente uma fagulha de energia. Deseja treinar outro músculo?");
                System.out.println("1 - Com certeza, quanto mais resultados melhor!!");
                System.out.println("2 - Melhor ir para casa.");
                int subEscolha = validarEscolha();
                if (subEscolha == 1) {
                    narrarTexto("TÁ MALUCO — você faz mais 3 exercícios para costas e dois para braços. Ultrapassou seus limites.");
                    massaMuscular += 2;
                    energia       -= 50;
                } else {
                    narrarTexto("Você foi pra casa na hora certa.");
                }
            }
            case 3 -> {
                narrarTexto("Agachamento, leg press, cadeira extensora. Você subestimou. Na segunda série do agachamento suas pernas tremem. Na saída da academia você desce a escada de lado, como um caranguejo.");
                massaMuscular += 7;
                gordura       -= 5;
                energia       -= 40;
            }
        }
        arrumarStatus();
    }

    static void pergunta8() {
        narrarTexto("-----PERGUNTA 8-----");
        narrarTexto("Aniversário da Ju hoje à noite! Churrasco, bolo, open bar. Você vem né? 5 mensagens não lidas.");
        espacamento();
        System.out.println("O que você responde?");
        System.out.println("1 - Claro, nunca perderia uma festa dessa!!");
        System.out.println("2 - Hoje não mano, to focado na academia!");
        System.out.println("3 - Não perderia essa festa por nada irmão!! Porém vou maneirar na bebida e comida.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("São 2h da manhã. Você comeu muito, bebeu um pouco. O treino é às 7h. O alarme toca.");
                espacamento();
                System.out.println("O que você faz?");
                System.out.println("1 - Levanta e vai mesmo assim.");
                System.out.println("2 - Dorme mais um pouco, vai à tarde.");
                System.out.println("3 - Desliga o alarme. 'Amanhã eu compenso.'");
                int subEscolha = validarEscolha();
                switch (subEscolha) {
                    case 1 -> {
                        narrarTexto("Respeito total. Corpo exausto, mente de aço.");
                        determinacao += 10;
                        gordura      -= 5;
                        energia      -= 50;
                    }
                    case 2 -> {
                        narrarTexto("Você foi, mas o treino foi no modo sonâmbulo.");
                        gordura      -= 2;
                        determinacao += 5;
                        energia      -= 20;
                    }
                    case 3 -> {
                        narrarTexto("O alarme foi desligado. A culpa ficou ligada.");
                        determinacao -= 10;
                        gordura      += 3;
                    }
                }
            }
            case 2 -> {
                narrarTexto("Você ficou em casa, comeu direito, foi dormir cedo. Bom garoto.");
                massaMuscular += 5;
                energia       += 10;
                determinacao  += 10;
                gordura       -= 5;
            }
            case 3 -> {
                narrarTexto("Você chega à festa e no começo tudo flui bem até que... 'Ei mano vem fazer seu copão aqui'");
                espacamento();
                System.out.println("O que você faz?");
                System.out.println("1 - Aceita o copão e resolve dar uma noite de folga para esse papo de dieta.");
                System.out.println("2 - Recusa e pega uma água no lugar.");
                System.out.println("3 - Recusa o copão mas desconta a frustração em comidas na festa.");
                int subEscolha = validarEscolha();
                switch (subEscolha) {
                    case 1 -> {
                        narrarTexto("Uma noite de folga? Não tinha desculpa melhor não? Patético.");
                        energia       -= 10;
                        determinacao  -= 5;
                        gordura       += 5;
                    }
                    case 2 -> {
                        narrarTexto("Água na mão, foco na mente. Admirável.");
                        determinacao  += 5;
                    }
                    case 3 -> {
                        narrarTexto("Nessa não tem como discordar, simplesmente a melhor parte da festa.");
                        gordura       += 10;
                        determinacao  -= 5;
                    }
                }
            }
        }
        arrumarStatus();
    }

    //MÊS 5
    static void pergunta9() {
        narrarTexto("-----PERGUNTA 9-----");
        narrarTexto("Cinco meses se passaram.");
        narrarTexto("Você olha para a primeira foto que tirou no espelho lá atrás e compara com hoje. A diferença é real.");
        narrarTexto("Mas nos últimos 20 dias, parece que o corpo travou. A balança não mexe. O espelho parece o mesmo.");
        narrarTexto("Você está fazendo tudo certo... ou será que não?");
        System.out.println("O instrutor Beto te chama antes do treino. Ele olha sua planilha, franze a testa e fala:");
        narrarTexto("""
                    'Você entrou em platô. É normal. O corpo se adaptou.
                    A partir de agora, o que funcionava antes não funciona mais.
                    Precisa mudar alguma coisa — ou a dieta, ou o treino, ou os dois.
                    A escolha é sua.'
                    """);
        espacamento();
        System.out.println("O professor disse para mudar. Mas mudar o que exatamente? Você chega na academia e precisa decidir.");
        System.out.println("1 - Aumentar a carga em todos os exercícios.");
        System.out.println("2 - Trocar os exercícios por variações novas.");
        System.out.println("3 - Manter o mesmo treino — talvez o platô passe sozinho.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você adiciona peso no supino, no agachamento, em tudo. Na terceira série do agachamento você falha. O ego dói mais que os músculos.");
                massaMuscular += 5;
                energia       -= 50;
                determinacao  += 5;
                gordura       -= 1;
            }
            case 2 -> {
                narrarTexto("Supino vira supino com pegada fechada. Agachamento vira búlgaro. Seu corpo entra em choque — do bom. Você sente músculos que nunca sentiu antes.");
                massaMuscular += 5;
                energia       -= 35;
                determinacao  += 5;
                gordura       -= 2;
            }
            case 3 -> {
                narrarTexto("Você chega na academia na segunda-feira igual sempre. Mesma hora, mesma mochila, mesmo fone.");
                narrarTexto("Mesmos exercícios. Mesmas cargas. Mesma ordem. Supino 60kg. Agachamento 80kg. Puxador 70kg. Igual semana passada.");
                narrarTexto("Você termina o treino, bebe água na fonte e olha pro espelho de passagem. Igual.");
                narrarTexto("Ao se olhar no espelho você não vê nada. A frustração bate na porta. O professor não está hoje.");
                narrarTexto("Ao sair da academia você olha para o céu e se pergunta se virá mesmo no próximo dia.");
                massaMuscular += 1;
                determinacao  -= 10;
                arrumarStatus();
                exibirGameOver();
                System.out.println("GAME OVER — A consistência exige mudança. Quem não evolui, estagna.");
                System.exit(0);
            }
        }
        arrumarStatus();
    }

    static void pergunta10() {
        narrarTexto("-----PERGUNTA 10-----");
        narrarTexto("");
        narrarTexto("O professor Beto te chama para uma reavaliação física — peso, medidas, percentual de gordura. Você vai descobrir se o mês valeu ou não.");
        narrarTexto("Antes de entrar na sala, você para no banheiro e se olha no espelho. E pela primeira vez em semanas... você vê algo diferente. Não é o shape dos sonhos ainda. Mas é progresso.");
        espacamento();
        System.out.println("Como você vai entrar na avaliação?");
        System.out.println("1 - Entrar na avaliação confiante — o número vai confirmar.");
        System.out.println("2 - Entrar na avaliação com medo do resultado mas com sentimento de aceitação.");
        System.out.println("3 - Fazer a avaliação e usar o resultado como combustível, seja ele qual for.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você entra de cabeça erguida. Beto lê os números. Houve evolução — pequena, mas real. 'O platô quebrou', ele diz.");
                massaMuscular += 5;
                energia       += 10;
                determinacao  += 15;
                gordura       -= 5;
            }
            case 2 -> {
                narrarTexto("Os números saem. Você melhorou menos do que esperava. Mas Beto mostra a evolução dos 5 meses no papel. Você não tinha visto antes.");
                massaMuscular += 5;
                determinacao  += 5;
                gordura       -= 5;
            }
            case 3 -> {
                narrarTexto("Bom ou ruim, você anota tudo no caderno. Data, peso, medidas. 'Isso aqui é meu ponto de partida para o próximo mês', você pensa.");
                massaMuscular += 5;
                energia       += 5;
                determinacao  += 10;
            }
        }
        arrumarStatus();
    }

    //MÊS 6
    static void pergunta11() {
        narrarTexto("-----PERGUNTA 11-----");
        narrarTexto("Seis meses. Você para na frente do espelho do vestiário e faz algo que não fazia desde o começo: olha de verdade.");
        narrarTexto("Não é aquela olhada rápida de quem procura defeito. É uma olhada demorada. De quem está tentando reconhecer.");
        narrarTexto("Os ombros estão diferentes. A cintura está diferente.");
        narrarTexto("Até a forma como você se posiciona na frente do espelho mudou — você não encolhe mais.");
        narrarTexto("Seis meses atrás você entrou pela primeira vez nessa academia com um moletom largo de propósito.");
        narrarTexto("Hoje você esqueceu de se preocupar com isso. Agora sua atenção está em outra coisa.");
        narrarTexto("Na sua alimentação.");
        narrarTexto("Você começou a comer mais saudável, que obviamente é uma coisa boa.");
        narrarTexto("Mas junto a isso veio uma sensação estranha...");
        espacamento();
        System.out.println("Todo dia, frango com batata-doce. Batata-doce com frango. Você abre o pote na hora do almoço e dá vontade de jogar pela janela.");
        System.out.println("Você não aguenta mais comer isso, mas sente que se mudar pode ser pior.");
        System.out.println("Afinal, não é isso que todo marombeiro come pra ficar gigante?");
        System.out.println("O que você faz?");
        System.out.println("1 - Passar uma hora no YouTube aprendendo receitas saudáveis e gostosas.");
        System.out.println("2 - Contratar um nutricionista para ajustar a dieta.");
        System.out.println("3 - Ignorar o enjoo e continuar comendo a mesma coisa.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você passa uma hora no YouTube aprendendo receitas. Frango ao curry, omelete recheado, panqueca de aveia. Comer bem voltou a ter graça.");
                massaMuscular += 5;
                energia       += 10;
                determinacao  += 5;
            }
            case 2 -> {
                narrarTexto("Custa R$150 mas vale. Ele descobre que você estava comendo proteína de menos para o seu peso atual. Ajuste feito.");
                massaMuscular += 5;
                energia       += 10;
            }
            case 3 -> {
                narrarTexto("Você engole o frango sem graça, olhando pro teto. Funciona por dois dias. No terceiro você pede delivery às 23h.");
                gordura       += 10;
                energia       += 5;
            }
        }
        arrumarStatus();
    }

    static void pergunta12() {
        narrarTexto("-----PERGUNTA 12-----");
        narrarTexto("Uma prima que você não vê há anos te manda mensagem: 'Vou ficar na sua cidade por 4 dias. Rola de me mostrar os lugares?'");
        narrarTexto("Você sente aquele conflito familiar: compromisso com a família versus compromisso com você mesmo.");
        espacamento();
        System.out.println("1 - Receber a prima e encaixar os treinos de manhã cedo.");
        System.out.println("2 - Ser honesto com a prima sobre sua rotina.");
        System.out.println("3 - Cancelar os treinos da semana para ficar com ela.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("5h30 da manhã. Você treina antes de todo mundo acordar. É brutal, mas funciona. Sua prima nem percebe.");
                massaMuscular += 5;
                energia       -= 50;
                determinacao  += 10;
            }
            case 2 -> {
                narrarTexto("Você explica. Ela surpreende: 'Que ótimo! Me leva junto?' Vocês treinam juntos dois dias. Ela quase morre no agachamento.");
                massaMuscular += 5;
                energia       += 10;
                determinacao  += 10;
                gordura       -= 5;
            }
            case 3 -> {
                narrarTexto("Quatro dias sem academia. A prima vai embora e você fica com aquela culpa conhecida no estômago.");
                massaMuscular -= 2;
                energia       += 5;
                determinacao  += 1;
                gordura       += 5;
            }
        }
        arrumarStatus();
    }

    //MÊS 7 
    static void pergunta13() {
        narrarTexto("-----PERGUNTA 13-----");
        narrarTexto("Você sobreviveu às tentações dos meses 4 a 6. Aquelas festas cheias de calorias ficaram para trás.");
        narrarTexto("Ao se olhar no espelho hoje, você percebeu que as veias do antebraço começaram a aparecer.");
        narrarTexto("Chegando na escola, você não é mais apenas o 'menino que levou um fora', mas sim 'o cara que está ficando forte'.");
        espacamento();
        System.out.println("Um influenciador fitness da cidade anunciou um desafio de 15 dias de treino funcional intenso no parque.");
        System.out.println("Como você vai encarar?");
        System.out.println("1 - Inscrever-se no desafio e dar o seu máximo todos os dias.");
        System.out.println("2 - Treinar sozinho na academia como de costume para não passar vergonha em público.");
        System.out.println("3 - Ignorar o desafio e usar o tempo para dormir mais.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Seu fôlego melhorou e o abdômen começou a desenhar!");
                massaMuscular += 8;
                energia       -= 60;
                determinacao  += 8;
            }
            case 2 -> {
                narrarTexto("Progresso constante, mas sem grandes novidades.");
                massaMuscular += 2;
                energia       -= 15;
                gordura       -= 2;
                determinacao  -= 6;
            }
            case 3 -> {
                narrarTexto("Você recuperou energias, mas sente que estagnou.");
                energia       += 40;
                massaMuscular -= 1;
                determinacao  -= 5;
            }
        }
        arrumarStatus();
    }

    static void pergunta14() {
        narrarTexto("-----PERGUNTA 14-----");
        narrarTexto("O desafio das semanas anteriores deixou seu corpo dolorido, mas sua postura mudou. Você anda mais ereto e com a cabeça erguida.");
        narrarTexto("O burburinho nos corredores da escola sobre sua mudança física chegou aos ouvidos de pessoas que antes nem sabiam seu nome.");
        narrarTexto("O passado e o presente estão prestes a se cruzar no corredor principal.");
        espacamento();
        System.out.println("A menina que te deu o 'fora' no início do ano passou por você no corredor e, pela primeira vez, sustentou o olhar e sorriu.");
        System.out.println("O que você faz?");
        System.out.println("1 - Usar a adrenalina desse momento para dobrar a carga nos treinos de perna.");
        System.out.println("2 - Tentar puxar assunto com ela e acabar perdendo o horário do treino de braço.");
        System.out.println("3 - Fingir que não a viu e focar estritamente na sua dieta de marmitas.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("O foco agora é você, não ela. Suas pernas estão sólidas como rocha!");
                massaMuscular += 6;
                energia       -= 60;
                determinacao  += 2;
            }
            case 2 -> {
                narrarTexto("A conversa foi boa, mas o shape pagou o preço.");
                determinacao  += 6;
                energia       -= 10;
            }
            case 3 -> {
                narrarTexto("Disciplina é seu novo nome. A gordura corporal continua caindo.");
                gordura       -= 3;
                massaMuscular += 3;
                determinacao  += 4;
                energia -= 10;
            }
        }
        arrumarStatus();
    }

    //MÊS 8
    static void pergunta15() {
        narrarTexto("-----PERGUNTA 15-----");
        narrarTexto("Você entra no oitavo mês com uma nova aura. O impacto visual é inegável: suas camisetas antigas estão apertadas nos ombros.");
        narrarTexto("O cansaço que sentia foi substituído por uma sede de superação. A meta de 'melhorar a aparência' está se tornando 'ser um atleta'.");
        espacamento();
        System.out.println("Você economizou uma grana. Uma loja de suplementos está com promoção de Whey Protein isolado e Pré-treino.");
        System.out.println("Como investe?");
        System.out.println("1 - Comprar o combo completo e seguir um protocolo de atleta profissional.");
        System.out.println("2 - Comprar apenas o básico e continuar focando em comida real (frango e ovo).");
        System.out.println("3 - Gastar o dinheiro em um novo par de tênis e faltar alguns treinos para passear.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Sua recuperação muscular está incrível! Você acorda pronto para outra.");
                massaMuscular += 7;
                energia       -= 70;
                gordura       -= 3;
            }
            case 2 -> {
                narrarTexto("Resultados sólidos e consistentes sem depender de pós mágicos.");
                massaMuscular += 5;
                gordura       -= 3;
                energia       -= 30;
            }
            case 3 -> {
                narrarTexto("Estiloso, porém menos eficiente no ganho de massa.");
                determinacao  += 5;
                energia       += 20;
            }
        }
        arrumarStatus();
    }

    static void pergunta16() {
        narrarTexto("-----PERGUNTA 16-----");
        narrarTexto("A adrenalina das competições escolares deixou seu metabolismo nas alturas. Você está mais seco e definido do que nunca.");
        narrarTexto("No caminho diário para o treino, novos obstáculos surgem na forma de aromas irresistíveis de comida processada.");
        espacamento();
        System.out.println("O instrutor da academia te convida para ajudar a treinar os novatos, dizendo que você é um exemplo de evolução.");
        System.out.println("1 - Aceitar e treinar junto com eles, mostrando como se faz.");
        System.out.println("2 - Recusar educadamente para não perder o foco e o tempo de descanso entre as séries.");
        System.out.println("3 - Ficar tímido com o convite e treinar com menos peso para não constranger os novatos.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Ensinar te motivou a ser ainda mais técnico nos exercícios.");
                massaMuscular += 4;
                determinacao  += 15;
                energia       -= 50;
            }
            case 2 -> {
                narrarTexto("Seu treino foi impecável e o tempo foi otimizado ao máximo.");
                massaMuscular += 6;
                energia       -= 25;
                gordura       -= 2;
            }
            case 3 -> {
                narrarTexto("Inseguranças antigas voltaram. O treino não rendeu nada.");
                determinacao  -= 10;
                energia       -= 10;
            }
        }
        arrumarStatus();
    }

    //MÊS 9 
    static void pergunta17() {
        narrarTexto("-----PERGUNTA 17-----");
        narrarTexto("Setembro chegou. A transformação é o assunto da escola.");
        narrarTexto("Aquela sensação de 'rejeição' do Mês 1 agora parece uma história de outra pessoa.");
        narrarTexto("Você está a um passo da Reta Final e precisa decidir se vai consolidar esse físico ou se vai relaxar agora que já 'venceu'.");
        espacamento();
        System.out.println("Chegou o intercolegial. Você foi escalado para o time de vôlei/basquete por estar em ótima forma. O gasto calórico será altíssimo.");
        System.out.println("1 - Jogar todas as partidas e ainda treinar na academia à noite.");
        System.out.println("2 - Focar apenas no campeonato e dar uma pausa na musculação.");
        System.out.println("3 - Recusar o time para não 'catabolizar' e manter o plano de ganho de massa.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você está exausto, mas o seu condicionamento físico é de elite!");
                gordura       -= 4;
                massaMuscular -= 4;
                energia       -= 80;
            }
            case 2 -> {
                narrarTexto("Você se tornou o herói do time, mas sentiu que os músculos murcharam um pouco.");
                determinacao  += 6;
                massaMuscular -= 2;
                energia       -= 30;
            }
            case 3 -> {
                narrarTexto("Seu corpo está gigante, mas seus amigos acharam você um pouco antissocial.");
                massaMuscular += 6;
                gordura       += 2;
                determinacao  -= 5;
            }
        }
        arrumarStatus();
    }

    static void pergunta18() {
        narrarTexto("-----PERGUNTA 18-----");
        narrarTexto("A adrenalina das competições escolares deixou seu metabolismo nas alturas. Você está mais seco e definido do que nunca.");
        narrarTexto("No caminho diário para o treino, novos obstáculos surgem na forma de aromas irresistíveis de comida processada, testando se sua mente é tão forte quanto seus bíceps.");
        espacamento();
        System.out.println("Uma famosa rede de Fast-Food abriu na frente da academia e o cheiro de fritura é uma tentação diária após o treino.");
        System.out.println("1 - Passar direto e ir para casa comer sua batata-doce e frango.");
        System.out.println("2 - Comer um lanche 'leve' apenas uma vez por semana como recompensa.");
        System.out.println("3 - Chutar o balde e comer o combo completo todos os dias, afinal você gastou muita energia e precisa reabastecê-la.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("A vitória sobre a vontade de comer porcaria é a mais difícil. Você venceu!");
                gordura       -= 6;
                determinacao  += 15;
                massaMuscular += 2;
            }
            case 2 -> {
                narrarTexto("O equilíbrio te manteve feliz, mas a definição deu uma leve embaçada.");
                energia       += 20;
                gordura       += 4;
                massaMuscular += 1;
            }
            case 3 -> {
                narrarTexto("A gordura subiu rápido e o desânimo bateu ao tentar vestir a calça.");
                gordura       += 12;
                determinacao  -= 15;
                energia       += 30;
            }
        }
        arrumarStatus();
    }

    //MÊS 10
    static void pergunta19() {
        narrarTexto("-----PERGUNTA 19-----");
        narrarTexto("Outubro chega e, pela primeira vez, você sente o peso de tudo que construiu. Seu corpo mudou — isso é fato.");
        narrarTexto("Mas sua mente começa a ficar cansada. O entusiasmo virou rotina… e rotina exige disciplina. Agora não tem mais novidade. Só consistência.");
        espacamento();
        System.out.println("Você percebe que seus resultados diminuíram. Seu corpo não responde mais como antes. O instrutor diz: 'Agora é detalhe.'");
        System.out.println("O que você faz?");
        System.out.println("1 - Intensificar tudo (treino pesado + dieta restrita).");
        System.out.println("2 - Ajustar pequenos detalhes e manter consistência.");
        System.out.println("3 - Manter exatamente o que já vinha fazendo.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Os resultados aparecem rápido, mas o cansaço físico e mental aumenta bastante.");
                massaMuscular += 7;
                gordura       -= 6;
                energia       -= 70;
                determinacao  -= 5;
            }
            case 2 -> {
                narrarTexto("Você melhora a execução e dieta. Evolução mais lenta, porém constante.");
                massaMuscular += 5;
                gordura       -= 4;
                energia       -= 25;
                determinacao  += 5;
            }
            case 3 -> {
                narrarTexto("Você confia no processo, mas sente que poderia estar evoluindo mais.");
                massaMuscular += 3;
                energia       -= 15;
                determinacao  += 2;
            }
        }
        arrumarStatus();
    }

    static void pergunta20() {
        narrarTexto("-----PERGUNTA 20-----");
        narrarTexto("Você começa a sentir um cansaço constante. Não é só físico… é mental. Treinar já não dá o mesmo prazer de antes.");
        espacamento();
        System.out.println("O que você faz com esse burnout?");
        System.out.println("1 - Ignorar o cansaço e continuar no máximo.");
        System.out.println("2 - Diminuir intensidade por alguns dias.");
        System.out.println("3 - Tirar alguns dias de descanso completo.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você segue firme, mas cada treino exige mais esforço mental que físico.");
                massaMuscular += 6;
                energia       -= 60;
                determinacao  -= 8;
            }
            case 2 -> {
                narrarTexto("Você respeita seu corpo e reduz o ritmo. A recuperação vem… mas bate a dúvida.");
                energia       += 20;
                massaMuscular += 2;
                determinacao  += 2;
            }
            case 3 -> {
                narrarTexto("Você se afasta da rotina. No começo parece ótimo… depois vem a sensação de culpa.");
                energia       += 40;
                massaMuscular -= 2;
                determinacao  -= 10;
            }
        }
        arrumarStatus();
    }

    //MÊS 11 
    static void pergunta21() {
        narrarTexto("-----PERGUNTA 21-----");
        narrarTexto("Novembro chega. Falta pouco. As pessoas já te veem diferente — elogios aparecem, olhares mudam.");
        narrarTexto("Mas junto com isso… vem a pressão. Agora você não quer só melhorar. Você não quer perder tudo isso.");
        espacamento();
        System.out.println("Seus amigos organizam uma viagem de fim de semana. Comida livre, descanso e zero rotina. Mas isso pode afetar sua reta final.");
        System.out.println("1 - Ir e aproveitar sem se preocupar.");
        System.out.println("2 - Ir, mas tentar manter controle.");
        System.out.println("3 - Recusar e manter o plano.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você se permite viver o momento. Risadas, comida e descanso… mas longe do foco.");
                energia       += 30;
                gordura       += 8;
                determinacao  -= 8;
            }
            case 2 -> {
                narrarTexto("Você tenta equilibrar. Aproveita… mas com limites.");
                energia       += 10;
                gordura       += 4;
                determinacao  += 2;
            }
            case 3 -> {
                narrarTexto("Você mantém o foco total, mas se sente um pouco isolado.");
                massaMuscular += 6;
                gordura       -= 3;
                determinacao  += 8;
                energia       -= 20;
            }
        }
        arrumarStatus();
    }

    static void pergunta22() {
        narrarTexto("-----PERGUNTA 22-----");
        narrarTexto("Seu corpo começa a dar sinais de desgaste. Pequenas dores aparecem com frequência.");
        espacamento();
        System.out.println("O que você faz?");
        System.out.println("1 - Ignorar e continuar treinando pesado.");
        System.out.println("2 - Reduzir carga e focar na execução.");
        System.out.println("3 - Priorizar recuperação total.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você evolui, mas o corpo cobra o preço do esforço constante.");
                massaMuscular += 7;
                energia       -= 70;
                determinacao  -= 10;
            }
            case 2 -> {
                narrarTexto("Você treina com inteligência e mantém um bom progresso.");
                massaMuscular += 4;
                energia       -= 20;
                determinacao  += 5;
            }
            case 3 -> {
                narrarTexto("Você se recupera bem, mas o progresso desacelera.");
                energia       += 30;
                massaMuscular += 1;
                determinacao  += 2;
            }
        }
        arrumarStatus();
    }

    //MÊS 12 
    static void pergunta23() {
        narrarTexto("-----PERGUNTA 23-----");
        narrarTexto("Dezembro chegou. O fim do ciclo está próximo. Aquela rejeição do início já não define mais nada.");
        narrarTexto("Agora é só você… e o resultado de todas as suas escolhas.");
        espacamento();
        System.out.println("Último mês. Você sabe que qualquer decisão agora pode definir seu resultado final.");
        System.out.println("1 - Dar tudo de si até o limite.");
        System.out.println("2 - Manter consistência até o fim.");
        System.out.println("3 - Diminuir o ritmo e preservar energia.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você entra no modo final, mas o desgaste é extremo.");
                massaMuscular += 7;
                gordura       -= 4;
                energia       -= 75;
                determinacao  -= 5;
            }
            case 2 -> {
                narrarTexto("Você segue firme, garantindo um bom resultado.");
                massaMuscular += 5;
                gordura       -= 4;
                energia       -= 25;
                determinacao  += 5;
            }
            case 3 -> {
                narrarTexto("Você evita desgaste, mas evolui pouco no final.");
                energia       += 30;
                massaMuscular += 1;
                gordura       += 2;
                determinacao  -= 2;
            }
        }
        arrumarStatus();
    }

    static void pergunta24() {
    narrarTexto("-----PERGUNTA 24-----");
        narrarTexto("Dezembro chegou.");
        narrarTexto("O ano está acabando, e junto com ele termina também a jornada que começou por causa de uma simples rejeição.");
        narrarTexto("Mas agora... aquilo parece pequeno.");
        narrarTexto("Ao passar pelos corredores da escola, as pessoas olham diferente para você.");
        narrarTexto("Alguns comentam sobre sua mudança física.");
        narrarTexto("Outros perguntam como você conseguiu manter a disciplina por tanto tempo.");
        narrarTexto("Só que, pela primeira vez, isso já não importa tanto.");
        narrarTexto("O espelho mostra músculos maiores, postura diferente e um corpo mais forte.");
        narrarTexto("Mas a maior mudança aconteceu na sua mente.");
        narrarTexto("Você aprendeu a dizer \"não\", a continuar mesmo cansado e a lidar com dias ruins sem desistir.");
        narrarTexto("Agora falta pouco.");
        narrarTexto("Último mês. Últimos treinos. Últimas escolhas.");
        espacamento();
        System.out.println("Chegou o Natal.");
        System.out.println("Depois de um ano inteiro de esforço, disciplina e recaídas, a ceia finalmente começa.");
        System.out.println("A mesa está cheia. Sobremesas, comidas favoritas e aquela sensação confortável de fim de ano.");
        System.out.println("Pela primeira vez em muito tempo, você percebe que a decisão não é mais sobre impressionar alguém.");
        System.out.println("É sobre quem você se tornou durante essa jornada.");
        espacamento();
        System.out.println("Mas então, o que você faz?");
        System.out.println("1 - Aproveitar sem restrições.");
        System.out.println("2 - Manter o controle total.");
        System.out.println("3 - Equilibrar e aproveitar com moderação.");
        espacamento();
        System.out.println("-----Digite sua Escolha: -----");
        int escolha = validarEscolha();

        switch (escolha) {
            case 1 -> {
                narrarTexto("Você relaxa totalmente e aproveita o momento.");
                energia       += 20;
                gordura       += 8;
                determinacao  -= 5;
            }
            case 2 -> {
                narrarTexto("Você mantém a disciplina mesmo em um dia difícil.");
                gordura       -= 3;
                determinacao  += 8;
                energia       -= 10;
            }
            case 3 -> {
                narrarTexto("Você encontra um meio termo entre disciplina e prazer.");
                energia       += 10;
                gordura       += 3;
                determinacao  += 2;
            }
        }
        arrumarStatus();
    }
}

