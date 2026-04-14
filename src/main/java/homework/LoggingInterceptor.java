package homework;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Provider
public class LoggingInterceptor implements ReaderInterceptor {
  @Override
  public Object aroundReadFrom(ReaderInterceptorContext context)
          throws IOException, WebApplicationException {

    InputStream originalStream = context.getInputStream();

    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    byte[] chunk = new byte[1024];
    int bytesRead;
    while ((bytesRead = originalStream.read(chunk)) != -1) {
      buffer.write(chunk, 0, bytesRead);
    }

    byte[] bodyBytes = buffer.toByteArray();
    String bodyAsString = new String(bodyBytes, StandardCharsets.UTF_8);

    System.out.println("[LoggingInterceptor] Тело входящего запроса:");
    System.out.println(bodyAsString);

    context.setInputStream(new ByteArrayInputStream(bodyBytes));

    return context.proceed();
  }
}
