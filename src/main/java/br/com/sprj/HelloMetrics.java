package br.com.sprj;

import org.jboss.logging.Logger;

import io.opentelemetry.api.metrics.LongCounter;
import io.opentelemetry.api.metrics.Meter;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello-metrics")
public class HelloMetrics {

	private static final Logger LOG = Logger.getLogger(HelloMetrics.class);

	private final LongCounter counter;

	public HelloMetrics(Meter meter) {
		counter = meter.counterBuilder("hello-metrics").setDescription("hello-metrics").setUnit("invocations").build();
	}

	@GET
	@Produces(MediaType.TEXT_PLAIN)
	public String hello() {
		counter.add(1);
		LOG.info("hello-metrics");
		return "hello-metrics";
	}

}
