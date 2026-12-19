public class LenhBatDen implements Command {
    private Den den;

    public LenhBatDen(Den den) {
        this.den = den;
    }

    @Override
    public void execute() {
        den.bat();
    }
}