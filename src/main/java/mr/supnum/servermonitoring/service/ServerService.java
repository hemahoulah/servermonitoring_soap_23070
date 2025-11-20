package mr.supnum.servermonitoring.service;

import mr.supnum.servermonitoring.model.Server;

import java.util.List;

public interface ServerService {

    Server createServer(String name, String ipAddress);

    List<Server> listServers();

    Server renameServer(Long id, String newName);

    Boolean getServerStatus(Long id);

    Server startServer(Long id);

    Server stopServer(Long id);

    void deleteServer(Long id);
}
