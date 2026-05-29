public class Computer {
    private final String cpu;
    private final int ram;
    private final int storage;
    private final String gpu;
    private final boolean ssd;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.ssd = builder.ssd;
    }

    @Override
    public String toString() {
        String storageType = ssd ? "SSD" : "HDD";
        String gpuInfo = (gpu != null) ? "'" + gpu + "'" : "встроенная";
        return "Computer{CPU='" + cpu + "', RAM=" + ram + "GB, Storage=" + storage + "GB " + storageType + ", GPU=" + gpuInfo + "}";
    }

    public static class Builder {
        private String cpu;
        private int ram;
        private int storage = 256;
        private String gpu = null;
        private boolean ssd = true;

        public Builder(String cpu, int ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        public Builder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder ssd(boolean ssd) {
            this.ssd = ssd;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }

    public static void main(String[] args) {
        Computer gamingPC = new Computer.Builder("Core i9", 32)
            .storage(2000)
            .gpu("RTX 4080")
            .ssd(true)
            .build();

        Computer officePC = new Computer.Builder("Core i5", 16)
            .build();

        System.out.println(gamingPC);
        System.out.println(officePC);
    }
}
