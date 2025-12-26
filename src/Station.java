import java.util.ArrayList;
import java.util.List;

public class Station {
    private String StationId;
    private  String stationName;
    List<Platform> platformList;

    public Station(String stationId, String stationName) {
        StationId = stationId;
        this.stationName = stationName;
        this.platformList=new ArrayList<>();
    }

    public String getStationId() {
        return StationId;
    }

    public void setStationId(String stationId) {
        StationId = stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public List<Platform> getPlatformList() {
        return platformList;
    }

    public void setPlatformList(List<Platform> platformList) {
        this.platformList = platformList;
    }

    @Override
    public String toString() {
        return "Station{" +
                "StationId='" + StationId + '\'' +
                ", stationName='" + stationName + '\'' +
                ", platformList=" + platformList +
                '}';
    }
}
