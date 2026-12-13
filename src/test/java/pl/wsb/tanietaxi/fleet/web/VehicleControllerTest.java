package pl.wsb.tanietaxi.fleet.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.tanietaxi.fleet.repository.VehicleRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:vehicle-post-test;DB_CLOSE_DELAY=-1")
@AutoConfigureMockMvc
@Transactional
class VehicleControllerTest {
    @Autowired MockMvc mvc;
    @Autowired VehicleRepository vehicles;

    @Test
    void createsAndPersistsActiveVehicle() throws Exception {
        mvc.perform(post("/api/vehicles").contentType(MediaType.APPLICATION_JSON).content("""
                {"brand":"Toyota","model":"Corolla","registrationNumber":"TEST-POST",
                 "seats":4,"vehicleClass":"ECONOMY"}
                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.registrationNumber").value("TEST-POST"))
                .andExpect(jsonPath("$.active").value(true));
        assertThat(vehicles.findAll()).anyMatch(v -> "TEST-POST".equals(v.getRegistrationNumber()));
    }

    @Test
    void rejectsInvalidVehicleWithoutSaving() throws Exception {
        long before = vehicles.count();
        mvc.perform(post("/api/vehicles").contentType(MediaType.APPLICATION_JSON).content("""
                {"brand":" ","model":"Corolla","registrationNumber":"INVALID",
                 "seats":0,"vehicleClass":null}
                """))
                .andExpect(status().isBadRequest());
        assertThat(vehicles.count()).isEqualTo(before);
    }
}
