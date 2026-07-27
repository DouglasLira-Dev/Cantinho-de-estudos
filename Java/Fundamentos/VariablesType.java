public class VariablesType {
    public static void main (String[] args){
        // declarando x , y como Inteiro.
        int x;
        int y;
        
        // numero com casas decimais
        float N;
        float N1;
        N = 5.98f;
        N1 = 15.88f;
        System.out.println(N1 - N);

        // caracteres
        char letra;
        char letra1;
        letra = 'D';
        letra1 = 'G';
        System.out.println(letra + letra1);
        

        // atribuindo valores nas variáveis.
        y = 15;
        x = 10;

        // realizando a multiplicação e imprimindo o valor no console.
        System.out.println(x * y);
    }

    public boolean verificarTempo() {
        boolean time = true;
        
        return time; // Já retorna true diretamente
    }
    
    public void somarVar() {
        int x = 10;
        int y = 15;
        int z = 55;
        // realiza a soma + a multiplicação.
        System.out.println(x + y * z); //1375
    }
}