public class morph extends template {
    String what = "an organism?";
    String edible = "probably?";
    @Override
    boolean isValid(){
        return true;
    }
    String whatWasThat(){
        return "It made a strange noise";
    }
    private String huh = "Classified";
    String gethuh(){
        return this.huh;
    }
    void sethuh(String value){
        this.huh = value;
    }
}
