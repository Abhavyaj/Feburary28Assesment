package ExceptionHandling;

public class TestExceptionHandling {

    public static void main(String[] args) {

        SubHashMap userMap = new SubHashMap();

        try {
            userMap.put("bhavya", "1234");
            userMap.put("vaduni", "2345");
            userMap.put("bhavya", "9999");

        } catch (UsernameExistsException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }
        catch(Exception e) {
        	System.out.println("Some Error occured");
        }

        System.out.println("Continue program");
    }
}
