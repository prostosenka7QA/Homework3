public class Admin extends User {

    // @Override — кажемо що пишемо свою версію методу батька
    @Override
    public String getRole() {
        return "Admin";
    }
}