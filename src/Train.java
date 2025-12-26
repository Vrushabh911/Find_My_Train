public class Train {
    private  String id;
    private  String TrainName;
    private  String type;

    public Train(String id, String trainName, String type) {
        this.id = id;
        TrainName = trainName;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Train{" +
                "id='" + id + '\'' +
                ", TrainName='" + TrainName + '\'' +
                ", type='" + type + '\'' +
                '}';
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTrainName() {
        return TrainName;
    }

    public void setTrainName(String trainName) {
        TrainName = trainName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
