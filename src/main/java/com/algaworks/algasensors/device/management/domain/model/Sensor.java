package com.algaworks.algasensors.device.management.domain.model;

import com.algaworks.algasensors.device.management.api.model.SensorInput;
import com.algaworks.algasensors.device.management.commons.IdGenerator;
import io.hypersistence.tsid.TSID;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Sensor {

    @Id
    @AttributeOverride(name = "value", column = @Column(name = "id", columnDefinition = "BIGINT"))
    private SensorId id;
    private String tsidcod;
    private String name;
    private String ip;
    private String location;
    private String protocol;
    private String model;
    private Boolean enabled;

    public Sensor(SensorInput sensorInput) {
        final TSID tsid = IdGenerator.generateTSID();
        this.id = new SensorId(tsid);
        this.tsidcod = tsid.toString();
        this.name = sensorInput.getName();
        this.ip = sensorInput.getIp();
        this.location = sensorInput.getLocation();
        this.protocol = sensorInput.getProtocol();
        this.model = sensorInput.getModel();
        this.enabled = false;
    }

}
