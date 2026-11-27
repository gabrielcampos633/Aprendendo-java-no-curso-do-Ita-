public class menu {
    private final static java.util.Scanner scanner = new java.util.Scanner(System.in);
    private static final PetMachine PET_MACHINE = new PetMachine();

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar o nível da máquina com shampoo");
            System.out.println("5 - Verificar o nível da máquina com água");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar a máquina");
            System.out.println("0 - Sair");

            option = Integer.parseInt(scanner.nextLine());
            switch (option) {
            case 1 -> PET_MACHINE.takeaShower();
            case 2 -> PET_MACHINE.addWater();
            case 3 -> PET_MACHINE.addShampoo();
            case 4 -> System.out.println("Nível de shampoo: " + PET_MACHINE.getShampoo());
            case 5 -> System.out.println("Nível de água: " + PET_MACHINE.getWater());
            case 6 -> System.out.println("Tem pet na máquina? " + PET_MACHINE.hasPet());
            case 7 -> {
                System.out.println("Digite o nome do pet:");
                String name = scanner.nextLine();
                pet newPet = new pet(name);
                PET_MACHINE.setPet(newPet);
            }
            case 8 -> PET_MACHINE.removePet();
            case 9 -> {
                if (PET_MACHINE.isClean()) {
                    System.out.println("A máquina já está limpa.");
                } else {
                    PET_MACHINE.setClean(true);
                    System.out.println("A máquina foi limpa.");
                }
            }
            case 0 ->
                System.out.println("Saindo...");
            default ->
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (option != 0);
    }

    public void setPetinPetMachine(pet pet) {
        System.out.println("Digite o nome do pet:");
    }

    private static class PetMachine {
        private int water;
        private int shampoo;
        private pet currentPet;
        private boolean clean = true;

        void takeaShower() {
            if (currentPet != null && water > 0 && shampoo > 0) {
                water--;
                shampoo--;
                clean = false;
            }
        }

        void addWater() { water++; }
        void addShampoo() { shampoo++; }
        int getShampoo() { return shampoo; }
        int getWater() { return water; }
        boolean hasPet() { return currentPet != null; }
        void setPet(pet newPet) { currentPet = newPet; }
        void removePet() { currentPet = null; }
        boolean isClean() { return clean; }
        void setClean(boolean clean) { this.clean = clean; }
    }
}
                
