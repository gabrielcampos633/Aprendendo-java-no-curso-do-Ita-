public class petmachine {
    private boolean clean; 

    private int water; 

    private int shampoo; 

    private pet pet;

    public void takeaShower() {
        if (this.pet == null) {
            System.out.println("Não há nenhum pet para dar banho.");
            return;
        }
        this.water -= 10; 
        this.shampoo -= 2; 
        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " foi limpo.");
    }

     public void addShampoo(){
        if (shampoo == 10) {
            System.out.println("O reservatório de shampoo está cheio.");
            return; 
        }
        shampoo += 2; 
        }
    public void addWater(){
        if (water == 30) {
            System.out.println("O reservatório de água está cheio.");
            return;
        }
        water += 2; 
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }
    public boolean hasPet(){
        return pet != null;
    }
    public void setPet(pet pet) {
        if (this.clean) {
            System.out.println("A máquina está suja. Limpe a máquina antes de adicionar um novo pet.");
            return;
        }
        if (hasPet()) {
            System.out.println("Já existe um pet na máquina. Remova o pet atual antes de adicionar outro.");
            return;
        }
        this.pet = pet;
    }
    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.println("O pet está limpo? " + this.clean);
        this.pet = null;
        }
    public void washMachine() {
        this.water -= 10; 
        this.shampoo -= 2;
        this.clean = true; 
        System.out.println("A máquina está limpa.");

        
    }
    }
