package com.example.network_nodes_demo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NodeService {

    private final NodeRepository repository;

    public NodeService(NodeRepository repository) {
        this.repository = repository;
    }

    public List<Node> getAllNodes() {
        return repository.findAll();
    }

    public Node getNodeById(Long id) {
        Node node = repository.findById(id);

        if (node == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Node with id " + id + " not found"
            );
        }

        return node;
    }

    public Node addNode(Node node) {
        return repository.save(node);
    }

    public List<Node> getNodesByVendor(String vendor) {
        return repository.findByVendor(vendor);
    }

    public List<Node> getNodesByLocation(String location) {
        return repository.findByLocation(location);
    }
}