/** Project: Lab4
 * Purpose Details: send json
 * Course: IST 242
 * Author: Nafiz Hussain
 * Date Developed: 3/27/2026
 * Last Date Changed:3/31/2026
 * Rev:...

 */
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Channel;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Send {
    private final static String QUEUE_NAME = "json_queue";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {
            channel.queueDeclare(QUEUE_NAME, false, false, false, null);

            // Create a Pizza object
            Pizza pizza = new Pizza("Medium", "Stuffed", "Mushrooms");

            // Serialize to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonMessage = mapper.writeValueAsString(pizza);

            channel.basicPublish("", QUEUE_NAME, null, jsonMessage.getBytes());
            System.out.println(" [x] Sent JSON: '" + jsonMessage + "'");
        }
    }
}
