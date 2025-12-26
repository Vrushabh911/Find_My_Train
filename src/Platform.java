public class Platform {
    private  int platformID;
    private Train train;

    public Platform(int platformID) {
        this.platformID = platformID;
    }

    @Override
    public String toString() {
        return "Station{" +
                "platformID=" + platformID +
                ", train=" + train +
                '}';
    }

    public int getPlatformID() {
        return platformID;
    }

    public void setPlatformID(int platformID) {
        this.platformID = platformID;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}
