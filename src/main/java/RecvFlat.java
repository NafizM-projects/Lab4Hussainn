/** Project: Lab4
 * Purpose Details: recieve flat file capture
 * Course: IST 242
 * Author: Nafiz Hussain
 * Date Developed: 3/27/2026
 * Last Date Changed:3/31/2026
 * Rev:...

 */
import com.rabbitmq.client.*;

public class RecvFlat {
    private final static String QUEUE_NAME = "flat_queue";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println(" [*] Waiting for flat messages. To exit press CTRL+C");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String flatMessage = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Received flat: '" + flatMessage + "'");

            // Parse flat message
            String[] parts = flatMessage.split(",");
            if (parts.length == 3) {
                Pizza pizza = new Pizza(parts[0], parts[1], parts[2]);
                System.out.println("Reconstructed Pizza: " + pizza);
            } else {
                System.out.println("Invalid flat message format");
            }
        };
        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });
    }
}
