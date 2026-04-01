/** Project: Lab4
 * Purpose Details: recv json
 * Course: IST 242
 * Author: Nafiz Hussain
 * Date Developed: 3/27/2026
 * Last Date Changed:3/31/2026
 * Rev:...

 */
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Recv {
    private final static String QUEUE_NAME = "json_queue";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println(" [*] Waiting for JSON messages. To exit press CTRL+C");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String jsonMessage = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Received JSON: '" + jsonMessage + "'");

            // Deserialize JSON to Pizza object
            ObjectMapper mapper = new ObjectMapper();
            Pizza pizza = mapper.readValue(jsonMessage, Pizza.class);
            System.out.println("Deserialized Pizza: " + pizza);
        };
        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });
    }
}
