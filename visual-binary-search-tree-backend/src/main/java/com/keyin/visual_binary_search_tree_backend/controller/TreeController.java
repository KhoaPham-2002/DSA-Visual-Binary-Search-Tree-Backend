package com.keyin.visual_binary_search_tree_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.keyin.visual_binary_search_tree_backend.model.Node;
import com.keyin.visual_binary_search_tree_backend.model.TreeData;
import com.keyin.visual_binary_search_tree_backend.service.TreeService;

@RestController 
@CrossOrigin 
@RequestMapping("/api/trees") 
public class TreeController {

    private final TreeService treeService;

    public TreeController(TreeService treeService) {
        this.treeService = treeService;
    }

    @PostMapping("/process-numbers")
    public ResponseEntity<Node> processNumbers(
            @RequestBody List<Integer> numbers,
            @RequestParam(defaultValue = "false") boolean balanced
    ) {
        Node root;
        if (balanced) {
            root = treeService.buildBalancedBST(numbers);
        } else {
            root = treeService.buildBinarySearchTree(numbers);
        }

        return ResponseEntity.ok(root);
    }

    @GetMapping("/previous-trees")
    public ResponseEntity<List<TreeData>> getPreviousTrees() {
        List<TreeData> trees = treeService.getAllTrees();
        return ResponseEntity.ok(trees);
    }
}