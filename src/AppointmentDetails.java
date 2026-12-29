public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    AppointmentDetails(String date, String time, String room) {
        this.date = checked(date);
        this.time = checked(time);
        this.room = checked(room);
    }

    private String checked(String value) {
        return value == null || value.isBlank() ? "Not assigned" : value.strip();
    }

    @Override
    public String toString() {
        return date + " at " + time + ", room " + room;
    }
}
