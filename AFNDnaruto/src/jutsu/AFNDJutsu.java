package jutsu;

import java.util.*;

public class AFNDJutsu {

    private Map<String, Map<String, List<String>>> transicoes;
    private Map<String, String> estadosFinais;
    private String estadoInicial;

    public AFNDJutsu() {
        transicoes = new HashMap<>();
        estadosFinais = new HashMap<>();
        estadoInicial = "q0";

        configurarAutomato();
    }

    private void adicionarTransicao(String origem, String simbolo, String destino) {
        transicoes.putIfAbsent(origem, new HashMap<>());
        transicoes.get(origem).putIfAbsent(simbolo, new ArrayList<>());
        transicoes.get(origem).get(simbolo).add(destino);
    }

    private void configurarAutomato() {
        adicionarTransicao("q0", "Tigre", "q1");
        adicionarTransicao("q1", "Cobra", "q2");
        adicionarTransicao("q2", "Carneiro", "q3");
        adicionarTransicao("q3", "Macaco", "q4");
        adicionarTransicao("q4", "Javali", "q5");
        adicionarTransicao("q5", "Cavalo", "q6");
        adicionarTransicao("q6", "Tigre", "q7");
        estadosFinais.put("q7", "Katon: Goukakyuu no Jutsu");

        adicionarTransicao("q0", "Cobra", "q8");
        adicionarTransicao("q8", "Carneiro", "q9");
        adicionarTransicao("q9", "Cavalo", "q10");
        estadosFinais.put("q10", "Fuuton: Daitoppa");

        adicionarTransicao("q0", "Macaco", "q11");
        adicionarTransicao("q11", "Rato", "q12");
        adicionarTransicao("q12", "Dragao", "q13");
        adicionarTransicao("q13", "Cobra", "q14");
        adicionarTransicao("q14", "Carneiro", "q15");
        estadosFinais.put("q15", "Suiton: Suiryudan");

        adicionarTransicao("q0", "Cobra", "q16");
        adicionarTransicao("q16", "Tigre", "q17");
        adicionarTransicao("q17", "Cavalo", "q18");
        estadosFinais.put("q18", "Doton: Doryuheki");

        adicionarTransicao("q0", "Coelho", "q19");
        adicionarTransicao("q19", "Cavalo", "q20");
        adicionarTransicao("q20", "Macaco", "q21");
        estadosFinais.put("q21", "Raiton: Raikyuu");

        adicionarTransicao("q0", "Tigre", "q22");
        adicionarTransicao("q22", "Cobra", "q23");
        adicionarTransicao("q23", "Carneiro", "q24");
        adicionarTransicao("q24", "Cavalo", "q25");
        estadosFinais.put("q25", "Mokuton: Jukai Koutan");

        adicionarTransicao("q0", "Cobra", "q26");
        adicionarTransicao("q26", "Dragao", "q27");
        adicionarTransicao("q27", "Cavalo", "q28");
        estadosFinais.put("q28", "Hyouton: Sensatsu Suishou");

        adicionarTransicao("q0", "Carneiro", "q29");
        adicionarTransicao("q29", "Dragao", "q30");
        adicionarTransicao("q30", "Tigre", "q31");
        estadosFinais.put("q31", "Shoton: Kesshou no Yari");

        adicionarTransicao("q0", "Javali", "q32");
        adicionarTransicao("q32", "Cao", "q33");
        adicionarTransicao("q33", "Galo", "q34");
        adicionarTransicao("q34", "Macaco", "q35");
        adicionarTransicao("q35", "Carneiro", "q36");
        estadosFinais.put("q36", "Kuchiyose no Jutsu");

        adicionarTransicao("q0", "Macaco", "q37");
        adicionarTransicao("q37", "Cavalo", "q38");
        adicionarTransicao("q38", "Tigre", "q39");
        estadosFinais.put("q39", "Rasengan");
    }

    public List<String> reconhecer(List<String> sequencia) {

        Set<String> estadosAtuais = new HashSet<>();
        estadosAtuais.add(estadoInicial);

        for (String simbolo : sequencia) {

            Set<String> novosEstados = new HashSet<>();

            for (String estado : estadosAtuais) {
                if (transicoes.containsKey(estado) &&
                    transicoes.get(estado).containsKey(simbolo)) {

                    novosEstados.addAll(
                        transicoes.get(estado).get(simbolo)
                    );
                }
            }

            estadosAtuais = novosEstados;

            if (estadosAtuais.isEmpty()) {
                return Arrays.asList("Jutsu desconhecido");
            }
        }

        List<String> resultados = new ArrayList<>();

        for (String estado : estadosAtuais) {
            if (estadosFinais.containsKey(estado)) {
                resultados.add(estadosFinais.get(estado));
            }
        }

        if (resultados.isEmpty()) {
            resultados.add("Jutsu desconhecido");
        }

        return resultados;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AFNDJutsu afnd = new AFNDJutsu();

        System.out.println("Digite os selos separados por espaço:");
        System.out.println("Ex: Tigre Cobra Carneiro Macaco Javali Cavalo Tigre");

        String linha = sc.nextLine();
        List<String> entrada = Arrays.asList(linha.split(" "));

        List<String> resultados = afnd.reconhecer(entrada);

        System.out.println("\nResultado:");
        for (String r : resultados) {
            System.out.println("- " + r);
        }

        sc.close();
    }
}