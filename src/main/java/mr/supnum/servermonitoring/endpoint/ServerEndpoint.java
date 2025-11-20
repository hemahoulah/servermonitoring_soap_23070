package mr.supnum.servermonitoring.endpoint;

import mr.supnum.servermonitoring.model.Server;
import mr.supnum.servermonitoring.service.ServerService;
import mr.supnum.servermonitoring.soap.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.mr/servermonitoring";

    private final ServerService serverService;

    public ServerEndpoint(ServerService serverService) {
        this.serverService = serverService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        Server server = serverService.createServer(request.getName(), request.getIpAddress());
        CreateServerResponse response = new CreateServerResponse();
        response.setServer(server);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest request) {
        List<Server> servers = serverService.listServers();
        ListServersResponse response = new ListServersResponse();
        response.setServers(servers);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        Server server = serverService.renameServer(request.getId(), request.getNewName());
        RenameServerResponse response = new RenameServerResponse();
        response.setServer(server);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getStatus(@RequestPayload GetServerStatusRequest request) {
        Boolean status = serverService.getServerStatus(request.getId());
        GetServerStatusResponse response = new GetServerStatusResponse();
        response.setId(request.getId());
        response.setStatus(status);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        Server server = serverService.startServer(request.getId());
        StartServerResponse response = new StartServerResponse();
        response.setServer(server);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        Server server = serverService.stopServer(request.getId());
        StopServerResponse response = new StopServerResponse();
        response.setServer(server);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        DeleteServerResponse response = new DeleteServerResponse();
        try {
            serverService.deleteServer(request.getId());
            response.setSuccess(true);
            response.setMessage("Server deleted successfully");
        } catch (RuntimeException ex) {
            response.setSuccess(false);
            response.setMessage(ex.getMessage());
        }
        return response;
    }
}
