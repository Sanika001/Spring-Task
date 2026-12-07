package Task4Dependency;

public class address
{
    private String houseNumber;
    private String street;
    private String city;
    private String state;
    private int pinCode;

    public address(String houseNumber, String street,
                   String city, String state, int pinCode)
    {
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }

    public String getHouseNumber()
    {
        return houseNumber;
    }

    public String getStreet()
    {
        return street;
    }

    public String getCity()
    {
        return city;
    }

    public String getState()
    {
        return state;
    }

    public int getPinCode()
    {
        return pinCode;
    }
}