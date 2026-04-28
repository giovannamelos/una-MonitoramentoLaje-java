public class MonitoramentoLaje {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Definição de limites técnicos (em kN/m²)
        double cargaProjeto = 15.0;
        double limiteSegurança = cargaProjeto * 0.8; // 80% da carga máxima


        System.out.println("--- Sistema SafeBuild; Monitoramento de Carga ---");
        System.out.println("Digite a leitura atual do sensor (kN/m²");
        double cargaAtual = scanner.nextDouble();

        // Algoritimo de Tomada de Decisão
        if (cargaAtual < limiteSegurança) {
            System.out.println("Status: VERDE");
            System.out.println("Decisão: Operação normal. Carga dentro dos parâmetros de segurança.");
        } else if (cargaAtual >= limiteSegurança && cargaAtual <= cargaProjeto) {
            System.out.println("Status: AMARELO (ALERTA)");
            System.out.println("Decisão: Reduzir velocidade de concretagem e evacuar pessoal não essencial.");

        } else {
            // Caso a carga ultrapasse o limite de projeto 
            System.out.println("Status: VERMELHO (CRÍTICO");
            System.out.println("Decisão: INTERROMPER IMEDIATAMENTE: Risco de colapso das escoras.");

            // Verificação adicional de segurança extrema 
            if (cargaAtual > (cargaProjeto * 1.2)) {
                System.out.println("ALERTA ADICIONAL: Possível falha catastrófica iminente. Evacuar área total.")

            }
            
        }

        }

        
    
