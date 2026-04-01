/** Project: Lab4
 * Purpose Details: send flat file capture
 * Course: IST 242
 * Author: Nafiz Hussain
 * Date Developed: 3/27/2026
 * Last Date Changed:3/31/2026
 * Rev:...

 */
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Channel;

public class SendFlat {
    private final static String QUEUE_NAME = "flat_queue";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {
            channel.queueDeclare(QUEUE_NAME, false, false, false, null);

            // Create a Pizza object
            Pizza pizza = new Pizza("Large", "Thin", "Pepperoni");

            // Convert to flat string: size,crust,toppings
            String flatMessage = pizza.getSize() + "," + pizza.getCrust() + "," + pizza.getToppings();

            channel.basicPublish("", QUEUE_NAME, null, flatMessage.getBytes());
            System.out.println(" [x] Sent flat message: '" + flatMessage + "'");
        }
    }
}