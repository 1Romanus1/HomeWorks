public class Main {
    public static void main(String[] args) {
        //Задача N1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
//Задача N2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        //Задача N3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        //Задача N4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
        // Задача N5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);
        //Задача N6
        var boxer1 = 78.2;
        var boxer2 = 82.7;
        var allBoxers = boxer1 + boxer2;
        System.out.println(allBoxers);
        var differenceBoxers = boxer2 - boxer1;
        System.out.println(differenceBoxers);
        //Задача N7
        var remainingWeightBoxers = boxer2 % boxer1;
        System.out.println(remainingWeightBoxers);
        // Задача N8
        var workHour = 640;
        var hour = 8;
        var allWorkers = 640 / 8;
        System.out.println("Всего работников в компании " + allWorkers + " человек");
        var newWorkers = 94;
        var totalWorkers = allWorkers + newWorkers;
        var totalWorkersHour = workHour / totalWorkers;
        System.out.println("Если в компании работает " + totalWorkers + " человек, то всего " + totalWorkersHour + " часов работы может быть поделено между сотрудниками");


    }
}
