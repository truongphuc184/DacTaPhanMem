public class LenhBatQuat implements Command {
    private Quat quat;

    public LenhBatQuat(Quat quat) {
        this.quat = quat;
    }

    @Override
    public void execute() {
        quat.bat();
    }
}