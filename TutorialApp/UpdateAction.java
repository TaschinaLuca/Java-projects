public class UpdateAction extends Action{
    private Services serv;
    private Tutorial oldT, newT;
    
    public UpdateAction(Services serv, Tutorial oldT, Tutorial newT){
        this.serv = serv;
        this.oldT = oldT;
        this.newT = newT;
    }
    
    @Override
    public void Undo(){
        this.serv.Update(newT.getLink(), oldT, false);
    } 

    @Override
    public void Redo(){
        this.serv.Update(oldT.getLink(), newT, false);
    }
}
