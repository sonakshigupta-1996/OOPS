 class Animal {
    public void animalSound(){
        System.out.println("The animal makes a sound");
    }
}
class cat extends Animal{
    @Override
    public void animalSound() {
        System.out.println("The cat says : Meow");
    }
}
class dog extends Animal{
    @Override
    public void animalSound() {
        System.out.println("The dog is barking");
    }
}
class main{
    public static void main(String[] args){
        Animal a = new Animal();
        Animal c = new cat();
        Animal d = new dog();
        a.animalSound();
        c.animalSound();
        d.animalSound();
    }
}