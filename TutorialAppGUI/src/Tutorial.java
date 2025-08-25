public class Tutorial{
    private String title, presenter, link;
    private int duration, nrLikes;

    Tutorial(String title, String presenter, int duration, int nrLikes, String link){
        this.presenter = presenter;
        this.title = title;
        this.link = link;
        this.nrLikes = nrLikes;
        this.duration = duration;
    }

    public String getTitle(){
        return this.title;
    }

    public String getPresenter(){
        return this.presenter;
    }

    public String getLink(){
        return this.link;
    }

    public int getDuration(){
        return this.duration;
    }

    public int getNrLikes(){
        return this.nrLikes;
    }

    public String toString(){
        return title + " " + presenter + " " + duration + " " + nrLikes + " " + link;
    }

    public String toFileString(){
        return title + "," + presenter + "," + duration + "," + nrLikes + "," + link;
    }

    public void likeTutorial(){
        this.nrLikes++;
    }
}