import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.security.InvalidParameterException;
import java.util.*;

public class Services {
    private List<Tutorial> Repo;
    private List<Action> stack;
    int index, stackSize;

    Services(){
        this.Repo = new ArrayList<Tutorial>();
        this.stack = new ArrayList<Action>();
        this.index = -1;
        this.stackSize = 0;
    }

    public List<Tutorial> getList(){
        return this.Repo;
    }

    public boolean search(String link){
        for(Tutorial T : this.Repo)
        if(T.getLink().equals(link))return true;

        return false;
    }

    public void add(Tutorial T, boolean toStack){
        if(this.search(T.getLink()))throw new InvalidParameterException("The link already exists !");
        this.Repo.add(T);

        if(toStack)
        {
            this.index++;
            this.stack.add(this.index, new AddAction(this, T));
            this.stackSize = this.index+1;
        }
    }

    public void remove(String link, boolean toStack){
        if(!this.search(link))throw new InvalidParameterException("The link doesn't exist !");
        
        boolean was_removed = false; 
        Tutorial T = new Tutorial("", "", 0, 0, "");

        for(int i=0;i<this.Repo.size() && !was_removed;i++)
        if(this.Repo.get(i).getLink().equals(link))
        {
            T = this.Repo.get(i);
            this.Repo.remove(i);
            was_removed = true;
        }

        if(toStack)
        {
            this.index++;
            this.stack.add(this.index, new RemoveAction(this, T));
            this.stackSize = this.index+1;
        }
    }

    public void Update(String link, Tutorial newT, boolean toStack){
        if(!this.search(link))throw new InvalidParameterException("The given old link doesn't exist !");
        if(!link.equals(newT.getLink()) && this.search(newT.getLink()))throw new InvalidParameterException("The given new link already exists !");

        Tutorial oldT = new Tutorial("", "", 0, 0, "");
        for(Tutorial T: this.Repo)
        if(T.getLink().equals(link))oldT = T;

        if(toStack)
        {
            this.index++;
            this.stack.add(this.index, new UpdateAction(this, oldT, newT));
            this.stackSize = this.index+1;
        }

        this.remove(link, false);
        this.add(newT, false);
    }

    public void LoadFromFile(){
        File dataFile = new File("Data.txt");

        try{
            Scanner fileScanner = new Scanner(dataFile);

            while(fileScanner.hasNextLine()){
                String LineOfText = fileScanner.nextLine();
                String[] array = LineOfText.split("[,]");
                this.add(new Tutorial(array[0], array[1], Integer.parseInt(array[2]), Integer.parseInt(array[3]), array[4]), false);
            }

            fileScanner.close();
        }
        catch (Exception e){
            System.out.println("The input file wasn't found !");
        }
    }

    public void SaveToFile(){
        BufferedWriter out = null;

        try{
            FileWriter fstream = new FileWriter("Data.txt", false); //true tells to append data.
            out = new BufferedWriter(fstream);

            for(Tutorial T: this.Repo)
            out.write(T.toFileString() + "\n");

            out.close();
        }
        catch (Exception e){
            System.out.println("The input file wasn't found !");
        }
    }

    public List<Tutorial> getTutorialsForPresenter(String presenter){
        List<Tutorial> output = new ArrayList<Tutorial>();
        
        for(Tutorial T: this.Repo)
        if(T.getPresenter().equals(presenter))output.add(T);

        return output;
    }

    public void LikeVideo(String link){
        for(int i=0;i<this.Repo.size();i++)
        if(this.Repo.get(i).getLink().equals(link))
        {
            this.Repo.get(i).likeTutorial();
            break;
        }
    }

    public void Undo(){
        if(this.index == -1)throw new InvalidParameterException("An Undo is impossible !");

        this.stack.get(this.index).Undo();
        this.index--;
    }

    public void Redo(){
        if(this.index == this.stackSize - 1)throw new InvalidParameterException("An Redo is impossible !");
        
        this.index++;
        this.stack.get(this.index).Redo();
    }

    public void EmptyList(){
        this.Repo.clear();
    }
}
