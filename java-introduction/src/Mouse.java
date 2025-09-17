public class Mouse {

    private boolean isLeftHanded;

    public Mouse(boolean isLeftHanded) {
        this.isLeftHanded = isLeftHanded;
    }

    public void clickLeft() {
        if (this.isLeftHanded == true){
            System.out.println("Has hecho click secundario");
        }else {
            System.out.println("Has hecho click principal");
        }
    }

    public void clickRightButton(){
        if (this.isLeftHanded == true){
            System.out.println("Has hecho click principal");
        }else {
            System.out.println("Has hecho click secundario");
        }
    }

}
