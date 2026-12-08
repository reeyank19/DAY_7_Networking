import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        final int PORT = 6000;

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Server:");
            System.out.println("UDP Server Waiting...");

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);

            String message = new String(
                    receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Client says: " + message);

            String reply = "Hello Client!";
            byte[] sendData = reply.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(
                    sendData, sendData.length,
                    receivePacket.getAddress(), receivePacket.getPort());
            socket.send(sendPacket);

        } catch (Exception e) {
            System.out.println("UDP Server error: " + e.getMessage());
        }
    }
}
