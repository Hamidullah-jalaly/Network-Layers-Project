
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class NetworkInfo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.print("Enter hostname: ");
            String hostname = input.nextLine().trim();

            if (hostname.isEmpty()) {
                System.out.println("Error: Hostname cannot be empty.");
                return;
            }

            InetAddress[] addresses =
                    InetAddress.getAllByName(hostname);

            System.out.println("\nHostname: " + hostname);
            System.out.println("IP Addresses:");

            for (InetAddress address : addresses) {
                System.out.println(address.getHostAddress());
            }

        } catch (UnknownHostException e) {

            System.out.println("Error: Unknown host!");
            System.out.println("Please check the hostname.");

        } finally {
            input.close();
        }
    }
}
