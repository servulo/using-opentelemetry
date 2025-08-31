package br.com.sprj;

import org.jboss.logging.Logger;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello-traces")
public class HelloTraces {

	private static final Logger LOG = Logger.getLogger(HelloTraces.class);

	@GET
	@Produces(MediaType.TEXT_PLAIN)
	public String hello() {
		LOG.info("hello");
		return "hello";
	}

}
