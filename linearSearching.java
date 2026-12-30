package AssigmentLinearAndBinarySearching;
import java.util.Scanner;

public class linearSearching {
    static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        String[] ipAddress= new String[]{"192.168.1.15","192.168.1.10","192.168.1.25","192.168.1.12",
                "192.168.1.20"};
        System.out.println("enter ip address:");
        String target=input.nextLine();
        int result=linearSearching(ipAddress,0,ipAddress.length -1, target);
        if (result != -1){
            System.out.println("device found ");
            System.out.println("IP address:" + target);
            System.out.println("position:" +(result + 1));
        }
        else {
            System.out.println("device not found in the network");
        }
    }
    public static  <T> int linearSearching(T[]data,int min ,int max , T target){
        int index= min;
        boolean found = false;
        while (! found && index <= max){
            found= data[index].equals(target);
            if (found){
                return index;
            }
            index++;
        }
        return -1;

    }
}

