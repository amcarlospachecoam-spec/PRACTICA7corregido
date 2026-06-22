package bank;

public class HiloRetiro extends Thread {

    private ModeloCuentas modelo;

    public HiloRetiro(ModeloCuentas modelo) {
        this.modelo = modelo;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Retiro realizado #" + i);
        }
    }
}
