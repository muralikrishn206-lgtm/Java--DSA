interface camera {
    void click();
}
interface music{
    void play();

}
class mobile implements camera ,music{
    public void click(){
        System.out.println("clickin photo");

    }
    public void play(){

        System.out.println(" playing music");
    }
}
