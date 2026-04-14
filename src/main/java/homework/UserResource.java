package homework;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/users")
public class UserResource {
  private static final List<User> Users = new ArrayList<>();
  private static int nextId = 1;

  static {
    Users.add(new User(nextId++, "Bob", "bob@example.com"));
    Users.add(new User(nextId++, "Anna", "anna@example.com"));
    Users.add(new User(nextId++, "Bogdan", "bogdan@example.com"));
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public List<User> getAllUsers() {
    return Users;
  }

  @GET
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getUserById(@PathParam("id") int id) {
    for (User User : Users) {
      if (User.getId() == id) {
        return Response.ok(User).build();
      }
    }

    return Response
            .status(Response.Status.NOT_FOUND)
            .entity("User с id=" + id + " не найден")
            .build();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response addUser(User newUser) {
    if (newUser.getEmail() == null || newUser.getEmail().isBlank()) {
      return Response
              .status(Response.Status.BAD_REQUEST)
              .entity("Поле 'email' обязательно")
              .build();
    }

    newUser.setId(nextId++);
    Users.add(newUser);

    return Response
            .status(Response.Status.CREATED)
            .entity(newUser)
            .build();
  }
}
