import java.util.*;

public class TrainSystem {

    private Map<String ,Station> station =new HashMap<>();
    private Map<String, Train> train =new HashMap<>();
    private List<Schedule> schedule =new ArrayList<>();

    public  void  addStation(Station station){
        this.station.put(station.getStationId(),station);
    }
    public void addTrain(Train train){
        this.train.put(train.getId(),train);
    }
    public  void  addSchedule(Schedule schedule){
        this.schedule.add(schedule);
    }
    public List<Schedule> findMytrain(String startStation, String endStaion){
        List <Schedule> res= new ArrayList<>();
        for( Schedule schedule1:schedule){
            if(Objects.equals(schedule1.getStation().getStationName(), startStation) || Objects.equals(schedule1.getStation().getStationName(), endStaion)){
                res.add(schedule1);
            }
        }
        return  res;
    }
}
