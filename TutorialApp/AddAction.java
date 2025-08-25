public class AddAction extends Action{
    private Services serv;
    private Tutorial T;
    
    public AddAction(Services serv, Tutorial T){
        this.serv = serv;
        this.T = T;
    }
    
    @Override
    public void Undo(){
        this.serv.remove(T.getLink(), false);
    }

    @Override
    public void Redo(){
        this.serv.add(T, false);
    }
}