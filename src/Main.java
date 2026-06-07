//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);
        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);
        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);
        var boxer1 = 78.2;
        var boxer2 = 82.7;
        var sumBoxers = boxer1 + boxer2;
        System.out.println("Общая масса боксёров равна " + sumBoxers + " кг");
        var differenceBoxers = boxer2 - boxer1;
        System.out.println("Разница между массами бойцов равна " + differenceBoxers + " кг");
        var remainderBoxers = boxer2 % boxer1;
        System.out.println("Остаток от деления между двумя весами: " + remainderBoxers);
        var time = 640;
        var perDay = 8;
        var numberPeople = 640 / 8;
        System.out.println("Всего работников в компании — " + numberPeople + " человек");
        numberPeople = numberPeople + 94;
        time = numberPeople * perDay;
        System.out.println("Если в компании работает " + numberPeople + " человека, то всего " + time + " часов работы может быть поделено между сотрудниками");
    }
}