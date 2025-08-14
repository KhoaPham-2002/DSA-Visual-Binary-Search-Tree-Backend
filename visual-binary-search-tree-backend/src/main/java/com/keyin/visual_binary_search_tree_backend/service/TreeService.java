package com.keyin.visual_binary_search_tree_backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.keyin.visual_binary_search_tree_backend.model.BinarySearchTree;
import com.keyin.visual_binary_search_tree_backend.model.Node;
import com.keyin.visual_binary_search_tree_backend.model.TreeData;
import com.keyin.visual_binary_search_tree_backend.repository.TreeDataRepository;

@Service
public class TreeService {

    private final TreeDataRepository treeDataRepository;
    private final ObjectMapper objectMapper;

    public TreeService(TreeDataRepository treeDataRepository, ObjectMapper objectMapper) {
        this.treeDataRepository = treeDataRepository;
        this.objectMapper = objectMapper;
    }

    public Node buildBinarySearchTree(List<Integer> numbers) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insertAll(numbers);
        Node root = bst.getRoot();

        saveTree(numbers, root);
        return root;
    }

    public Node buildBalancedBST(List<Integer> numbers) {
        List<Integer> sortedNumbers = numbers.stream().sorted().toList();
        Node root = buildBalancedBST(sortedNumbers, 0, sortedNumbers.size() - 1);

        saveTree(numbers, root);
        return root;
    }

    private static Node buildBalancedBST(List<Integer> sortedNumbers, int start, int end) {
        if (start > end) {
            return null;
        }
        int mid = (start + end) / 2;
        Node node = new Node(sortedNumbers.get(mid));
        node.setLeft(buildBalancedBST(sortedNumbers, start, mid - 1));
        node.setRight(buildBalancedBST(sortedNumbers, mid + 1, end));
        return node;
    }

    private void saveTree(List<Integer> numbers, Node root) {
        try {
            TreeData treeData = new TreeData();
            treeData.setInputNumbers(
                numbers.stream()
                       .map(String::valueOf)
                       .collect(Collectors.joining(","))
            );
            treeData.setTreeJson(objectMapper.writeValueAsString(root));
            treeData.setCreatedAt(LocalDateTime.now());

            treeDataRepository.save(treeData);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize tree", e);
        }
    }

    public List<TreeData> getAllTrees() {
        return treeDataRepository.findAll();
    }
}
