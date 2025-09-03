public class cheese extends morph{
    public cheese() {
        this.what = "It's cheese. what else to know?";
        this.edible = "Likely so";
        System.out.println(whatWasThat());
    }
    public static void main(String[] args) {
        cheese uhh = new cheese();
        System.out.println("What's this? " + uhh.what);
        System.out.println("Is it edible? " + uhh.edible);
        System.out.println("Wait, huh? " + uhh.whatWasThat());
    }
}
