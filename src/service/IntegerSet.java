package service;

public class IntegerSet {

    private boolean[] conjunto;

    public IntegerSet() {
        this.conjunto = new boolean[100];
    }

    public void insertElement(int... inteiro) {
        for(int n : inteiro)
            if(validarInteiro(n))
                this.conjunto[n] = true;
    }

    public void deleteElement(int... inteiro) {
        for(int n = 0; n < inteiro.length; n++)
            if(validarInteiro(n))
                conjunto[inteiro[n]] = false;
    }

    public IntegerSet union(IntegerSet outro) {
        IntegerSet resultado = new IntegerSet();
        for (int i = 0; i < 99; i++) {
            resultado.conjunto[i] = this.conjunto[i] || outro.conjunto[i];
        }
        return resultado;
    }

    public IntegerSet intersection(IntegerSet outro) {
        IntegerSet resultado = new IntegerSet();
        for (int i = 0; i < 99; i++) {
            resultado.conjunto[i] = this.conjunto[i] && outro.conjunto[i];
        }
        return resultado;
    }

    public boolean isEqualTo(IntegerSet outro) {
        for (int i = 0; i <= 99; i++) {
            if (this.conjunto[i] != outro.conjunto[i])
                return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("( ");
        boolean vazio = true;
        for (int i = 0; i < 99; i++) {
            if (this.conjunto[i]) {
                sb.append(i).append(" ");
                vazio = false;
            }
        }
        return vazio ? "---" : sb.append(")").toString();
    }

    private boolean validarInteiro(int i){
        if(i < 0 || i > 100){
            return false;
        }
        return true;
    }
}
