import java.text.Normalizer;

public class VerificadorPalindromo {

    public static boolean ehPalindromo(String entrada) {
        if (entrada == null) {
            return false;
        }

        // Remove acentos (ex: "ô" vira "o") e converte para minúsculo
        String normalizada = Normalizer.normalize(entrada, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase();

        // Mantém apenas letras e números (remove espaços, barras de datas e pontuações)
        String limpa = normalizada.replaceAll("[^a-z0-9]", "");

        if (limpa.isEmpty()) {
            return false;
        }

        Deque deque = new Deque();
        for (int i = 0; i < limpa.length(); i++) {
            deque.inserirFim(limpa.charAt(i));
        }

        // Compara as duas extremidades simultaneamente até sobrar 0 ou 1 caractere
        while (deque.getTamanho() > 1) {
            char primeiro = deque.removerInicio();
            char ultimo = deque.removerFim();

            if (primeiro != ultimo) {
                return false;
            }
        }

        return true;
    }
}