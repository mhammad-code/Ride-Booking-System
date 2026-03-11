package rideshare;

public class Vehicle {
    private String type;
    private String licenseNo;

    public Vehicle(String type, String licenseNo){
        this.type = type;
        this.licenseNo = licenseNo;
    }

    public String getType(){
        return type;
    }

    public String getLicenseNo(){
        return licenseNo;
    }
}
