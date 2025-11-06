import java.util.Scanner;

class No {
    char valor;
    No proximo;

    public No(char valor) {
        this.valor = valor;
        this.proximo = null;
    }
}


class Pilha {
    private No topo;

    public Pilha() {
        topo = null;
    }

    // Empilha um elemento
    public void push(char valor) {
        No novo = new No(valor);
        novo.proximo = topo;
        topo = novo;
    }

    // Desempilha um elemento
    public char pop() {
        if (estaVazia()) {
            return '\0';
        }
        char valor = topo.valor;
        topo = topo.proximo;
        return valor;
    }

    
    public boolean estaVazia() {
        return topo == null;
    }

    
    public char peek() {
        if (estaVazia()) {
            return '\0';
        }
        return topo.valor;
    }
}

public class VerificaExpressao {
    // Função que verifica se a expressão está balanceada
    public static boolean verificaExpressao(String expressao) {
        Pilha pilha = new Pilha();

        for (int i = 0; i < expressao.length(); i++) {
            char c = expressao.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pilha.push(c);
            }
            
            else if (c == ')' || c == ']' || c == '}') {
                if (pilha.estaVazia()) return false;

                char topo = pilha.pop();

                if ((c == ')' && topo != '(') ||
                    (c == ']' && topo != '[') ||
                    (c == '}' && topo != '{')) {
                    return false;
                }
            }
        }

        
        return pilha.estaVazia();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Verificador de Expressões ===");
        System.out.print("Digite a expressão: ");
        String expressao = scanner.nextLine();

        if (verificaExpressao(expressao)) {
            System.out.println("✅ Expressão CORRETA!");
        } else {
            System.out.println("❌ Expressão INCORRETA!");
        }

        scanner.close();
    }
}
