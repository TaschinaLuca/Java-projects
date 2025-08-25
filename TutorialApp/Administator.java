import java.util.Scanner;

public class Administator {
    private static void PrintMenu(){
        System.out.println("Menu:");
        System.out.println("1. add a new tutorial");
        System.out.println("2. delete a tutorial");
        System.out.println("3. update a tutorial");
        System.out.println("4. show all tutorials");
        System.out.println("5. undo");
        System.out.println("6. redo");
        System.out.println("7. stop the program");
    }
    
    public static void AdminMain(Scanner scanner){
        Services serv = new Services();
        serv.LoadFromFile();

        while(true)
        {
            PrintMenu();
            int operation = scanner.nextInt();
            scanner.nextLine();
            
            if(operation == 1){
                System.out.println("Format: title, presenter, duration, nr likes, link");
                String LineOfText;
                String[] array;

                LineOfText = scanner.nextLine();
                array = LineOfText.split("[ ]");

                try{
                    serv.add(new Tutorial(array[0], array[1], Integer.parseInt(array[2]), Integer.parseInt(array[3]), array[4]), true);
                }                
                catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(operation == 2){
                System.out.println("Format: link");
                String link = scanner.nextLine();

                try{
                    serv.remove(link, true);
                }
                catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(operation == 3){
                System.out.println("Format: old link, new name, new presenter, new duration, new nr of likes, new link");
                String LineOfText = scanner.nextLine();
                String[] array = LineOfText.split("[ ]");

                try{
                    serv.Update(array[0], new Tutorial(array[1], array[2], Integer.parseInt(array[3]), Integer.parseInt(array[4]), array[5]), true);
                }
                catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(operation == 4){
                for(Tutorial T: serv.getList())
                System.out.println(T.toString());
            }
            else if(operation == 5){
                try{
                    serv.Undo();
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(operation == 6){
                try{
                    serv.Redo();
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(operation == 7){
                serv.SaveToFile();
                break;
            }
            else System.out.println("Invalid operation !");
        }
    }
}
