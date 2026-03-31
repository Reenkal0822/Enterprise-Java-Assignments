package servlet;

import jakarta.annotation.Resource;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/sendQueue")
public class SendQueueMessageServlet extends HttpServlet {

    @Resource(lookup = "jms/myQueue")
    private Queue queue;

    @Resource(lookup = "jms/myConnectionFactory")
    private ConnectionFactory factory;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        try (JMSContext context = factory.createContext()) {

            String msg = "I:emp:ename,sal,phone:'prakash',3400,123456";

            context.createProducer().send(queue, msg);

            System.out.println("Queue Message Sent: " + msg);
        }

        response.getWriter().println("Queue message sent");
    }
}