import easyaccept.EasyAccept;

public class Main {
    public static void main(String[] args) {

        String facade = "facade.Facade";

        String[] milestone1Testes = {
                "Milestone 01/us1_1.txt",
                "Milestone 01/us1_2.txt",
                "Milestone 01/us2_1.txt",
                "Milestone 01/us2_2.txt",
                "Milestone 01/us3_1.txt",
                "Milestone 01/us3_2.txt",
                "Milestone 01/us4_1.txt",
                "Milestone 01/us4_2.txt"
        };
        
        for (String teste : milestone1Testes) {
            System.out.println("Executando: " + teste);
            EasyAccept.main(new String[]{facade, teste});
        }

    }
}