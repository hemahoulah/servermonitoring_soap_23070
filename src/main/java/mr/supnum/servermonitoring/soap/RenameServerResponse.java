package mr.supnum.servermonitoring.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import mr.supnum.servermonitoring.model.Server;

@XmlRootElement(name = "renameServerResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class RenameServerResponse {

    private Server server;

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }
}
