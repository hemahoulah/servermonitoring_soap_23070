package mr.supnum.servermonitoring.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import mr.supnum.servermonitoring.model.Server;

import java.util.List;

@XmlRootElement(name = "listServersResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class ListServersResponse {

    @XmlElementWrapper(name = "servers")
    @XmlElement(name = "server")
    private List<Server> servers;

    public List<Server> getServers() {
        return servers;
    }

    public void setServers(List<Server> servers) {
        this.servers = servers;
    }
}
