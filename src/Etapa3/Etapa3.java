package Etapa3;

public class Etapa3 {
    public boolean checkBrackets(Stack<Character> s1) {
        if (s1 == null) {
            return false;
        }

        StaticStack<Character> ordemOriginal = new StaticStack<>(Math.max(1, s1.numElements()));
        while (!s1.isEmpty()) {
            ordemOriginal.push(s1.pop());
        }

        StaticStack<Character> abertos = new StaticStack<>(Math.max(1, ordemOriginal.numElements()));
        boolean agrupamentoValido = true;

        while (!ordemOriginal.isEmpty()) {
            Character caractere = ordemOriginal.pop();
            s1.push(caractere);

            if (caractere == null) {
                continue;
            }

            if (caractere == '(') {
                abertos.push(caractere);
            } else if (caractere == ')') {
                if (abertos.isEmpty()) {
                    agrupamentoValido = false;
                } else {
                    abertos.pop();
                }
            }
        }

        return agrupamentoValido && abertos.isEmpty();
    }
}
