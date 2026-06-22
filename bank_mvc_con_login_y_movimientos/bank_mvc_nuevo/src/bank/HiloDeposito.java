package bank;

public class HiloDeposito extends Thread {

    private ModeloCuentas modelo;

    public HiloDeposito(ModeloCuentas modelo) {
        this.modelo = modelo;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Deposito realizado #" + i);
        }
    }
}
