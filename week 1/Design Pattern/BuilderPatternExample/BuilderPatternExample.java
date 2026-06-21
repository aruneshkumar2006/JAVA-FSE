class Computer {
    private String CPU;
    private String RAM;
    private String storage;

    private Computer(ComputerBuilder builder){
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
        this.storage = builder.storage;
    }

static class ComputerBuilder{

    private String CPU;
    private String RAM;
    private String storage;

    public ComputerBuilder SetCPU(String CPU){
        this.CPU = CPU;
        return this;
    }

    public ComputerBuilder SetRAM(String RAM){
        this.RAM = RAM;
        return this;
    }
    public ComputerBuilder SetStorage(String storage){
        this.storage = storage;
        return this;
    }

    public Computer build(){
        return new Computer(this);
    }
}
void display(){
    System.out.println(CPU);
    System.out.println("Computrr....");
    }
}
public class BuilderPatternExample{
    public static void main(String[] args){
        Computer computer = new Computer.ComputerBuilder()
                 .SetCPU("intel i7")
                 .SetRAM("16 GB")
                 .SetStorage("256 GB")
                 .build();
                 computer.display();
    }
}
