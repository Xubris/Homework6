public class Main {
    public static void main (String[] args) {
        //Задание1
        for (int i=1; i<=10; i=i+1){
            System.out.println(i);
        }
        //Задание№2
        for (int d=10; d>=1; d--){
            System.out.println(d);
        }
        //Задание№3
        for (int r=0; r<=17; r=r+2){
            System.out.println(r);
        }
        //Задание№4
        for (int w=10; w>=-10; w--){
            System.out.println(w);
        }
        //Задание№5
        for (int year=1904; year<=2096; year=year+4){
            System.out.println(year+" год являеться високосным.");
        }
        //Задание№6
        for (int as=7; as<=98; as=as+7){
            System.out.println(as);
        }
        //Задание№7
        for (int wer=1; wer<=512; wer=wer*2){
            System.out.println(wer);
        }
        //Задание№8
        int solar=29000;
        int total=0;
        for (int y=0; y<=12; y++){
            total=total+solar;
            System.out.println("Месяц "+y+" итого "+total);
        }
        //Задание№9
        int solarr=29000;
        int tottal=0;
        for (int qw=0; qw<=12; qw++){
            tottal=tottal+ tottal/100;
            tottal=tottal+solarr;
            System.out.println("Месяц "+qw+" сумма накопленная равна "+tottal+" рублей.");
        }
        //Задание№10
        for (int fr=1; fr<=10; fr++){
            System.out.println("2"+"*"+fr+"="+fr*2);
        }
    }
}