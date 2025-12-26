import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindMyTrainApp {
    public static void main(String[] args) {

        TrainSystem system= new TrainSystem();
        //Created Station

        Station station1= new Station("MH35","Gondia");
        Station station2= new Station( "MH31", "Nagpur");

        // Create Train
        Train t1= new Train("3030","Maharashtra","Express");
        Train t2= new Train( " 4040", "Vidharbh ","Superfast Express");

        //create Platform
        Platform p1= new Platform(1);
        Platform p2 =new Platform(2 );


        p1.setTrain(t1);
        p2.setTrain(t2);


        List<Platform>platformList= new ArrayList<>();
        platformList.add(p1);
        platformList.add(p2);
        station1.setPlatformList(platformList);
       system.addStation(station1);
       system.addStation(station2);
       system.addTrain(t1);
       system.addTrain(t2);



        //Create Schedule
         Schedule s1=  new Schedule(t1,station1,"8.00 am","8.10",p1);
         Schedule s2= new Schedule(t1,station2,"10.40 am","11.10am",p2);



         //Add the Schedule
        system.addSchedule(s1);
        system.addSchedule(s2);

        Scanner sc=new Scanner(System.in);

        System.out.println("enter the  start  station  name");
        String start= sc.nextLine();

        System.out.println("enter the  End  station  name");
        String end= sc.nextLine();

        List<Schedule>scheduleList= system.findMytrain(start,end);
        System.out.println("the train between station "+start+" and "+end +" is :");
        System.out.println(scheduleList);


    }
}
