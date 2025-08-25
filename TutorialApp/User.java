import java.util.*;

public class User {
    public static void PrintMenu(){
        System.out.println("Menu:");
        System.out.println("1. Search a tutorial by presenter");
        System.out.println("2. Stop application");
    }
    
    public static void UserMain(Scanner scanner){
        Services serv = new Services();
        serv.LoadFromFile();

        while(true){
            PrintMenu();
            int operation = scanner.nextInt();
            scanner.nextLine();

            if(operation == 1)
            {
                System.out.println("Format: name");
                String presenter = scanner.nextLine();
                List<Tutorial> list = serv.getTutorialsForPresenter(presenter);
                
                if(list.size() == 0)System.out.println("The given presenter does not exist !");
                else
                {
                    int index = 1;
                    for(Tutorial T: list)
                    {
                        System.out.println(index + ". " + T.toString());
                        index++;
                    }

                    System.out.println("Menu: ");
                    System.out.println("1. Like a given video, format: index");
                    System.out.println("2. Open the link for a given video, format: index");
                    System.out.println("3. Skip this part");

                    operation = scanner.nextInt();
                    if(operation == 1){
                        index = scanner.nextInt();

                        if(index > list.size() || index <= 0)System.out.println("The index is out of bounds !");
                        else
                        {
                            index--;
                            serv.LikeVideo(list.get(index).getLink());
                        }
                    }
                    else if(operation == 2){
                        index = scanner.nextInt();

                        if(index > list.size() || index <= 0)System.out.println("The index is out of bounds !");
                        else
                        {
                            index--;
                            Runtime rt = Runtime.getRuntime();
                            String url = serv.getList().get(index).getLink();
                            try{
                                rt.exec("rundll32 url.dll,FileProtocolHandler " + url);
                            }
                            catch (Exception e){
                                System.out.println("The url can't be opened !");
                            }
                        }
                    }
                    else if(operation != 3)System.out.println("Not a valid option !");
                }
            }
            else if(operation == 2)break;
            else System.out.println("Not a valid option !");
        }
        serv.SaveToFile();
    }
}
