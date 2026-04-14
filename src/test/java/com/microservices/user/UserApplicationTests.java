//package com.microservices.user;
//
//import io.quarkus.test.junit.QuarkusTest;
//import io.quarkus.test.junit.TestProfile;
//import io.quarkus.test.junit.QuarkusTestProfile;
//import org.junit.jupiter.api.Test;
//
//import java.util.Map;
//
//@QuarkusTest
//@TestProfile(UserApplicationTests.TestProfileConfiguration.class)
//public class UserApplicationTests {
//
//	@Test
//	void contextLoads() {
//		// Context loads successfully if the test runs
//	}
//
//	public static class TestProfileConfiguration implements QuarkusTestProfile {
//		@Override
//		public Map<String, String> getConfigOverrides() {
//			return Map.of(
//				"quarkus.datasource.db-kind", "h2",
//				"quarkus.datasource.jdbc.url", "jdbc:h2:mem:testdb",
//				"quarkus.hibernate-orm.database.generation", "drop-and-create",
//				"quarkus.devservices.enabled", "false",
//				"mp.messaging.outgoing.email-out.connector", "smallrye-rabbitmq",
//				"mp.messaging.outgoing.email-out.host", "localhost",
//				"mp.messaging.outgoing.email-out.port", "5672"
//			);
//		}
//	}
//
//}
