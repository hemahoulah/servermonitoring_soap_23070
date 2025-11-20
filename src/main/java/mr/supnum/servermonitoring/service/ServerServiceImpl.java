package mr.supnum.servermonitoring.service;

import mr.supnum.servermonitoring.model.Server;
import mr.supnum.servermonitoring.repository.ServerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ServerServiceImpl implements ServerService {

    private final ServerRepository serverRepository;

    public ServerServiceImpl(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }

    @Override
    public Server createServer(String name, String ipAddress) {
        Server server = new Server(name, ipAddress);
        return serverRepository.save(server);
    }

    @Override
    public List<Server> listServers() {
        return serverRepository.findAll();
    }

    @Override
    public Server renameServer(Long id, String newName) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setName(newName);
        return serverRepository.save(server);
    }

    @Override
    public Boolean getServerStatus(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        return server.getStatus();
    }

    @Override
    public Server startServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(true);
        return serverRepository.save(server);
    }

    @Override
    public Server stopServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(false);
        return serverRepository.save(server);
    }

    @Override
    public void deleteServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        if (Boolean.TRUE.equals(server.getStatus())) {
            throw new RuntimeException("Cannot delete a running server. Stop it first.");
        }
        serverRepository.delete(server);
    }
}
