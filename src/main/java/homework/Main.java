package homework;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.servlet.ServletContainer;
import org.glassfish.jersey.server.ResourceConfig;

public class Main {
  static void main() throws Exception {

    Server server = new Server(8080);

    ResourceConfig config = new ResourceConfig();
    config.packages("homework");

    ServletContainer jerseyServlet = new ServletContainer(config);
    ServletHolder holder = new ServletHolder(jerseyServlet);

    ServletContextHandler contextHandler = new ServletContextHandler();
    contextHandler.setContextPath("/");
    contextHandler.addServlet(holder, "/*");

    server.setHandler(contextHandler);

    server.start();
    server.join();
  }
}
