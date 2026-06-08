package com.example.tuwaiqlab12.Controller;

import com.example.tuwaiqlab12.Api.ApiResponse;
import com.example.tuwaiqlab12.Model.Blog;
import com.example.tuwaiqlab12.Model.User;
import com.example.tuwaiqlab12.Service.BlogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/blog")
@RequiredArgsConstructor
public class BlogController {

    private final BlogService blogService;

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllBlogs() {
        return ResponseEntity.status(HttpStatus.OK).body(blogService.getAllBlogs());
    }

    @GetMapping("/get")
    public ResponseEntity<?> getMyBlogs(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(HttpStatus.OK).body(blogService.getMyBlogs(user.getId()));
    }

    @GetMapping("/get/{blogId}")
    public ResponseEntity<?> getBlogById(@PathVariable Integer blogId) {
        return ResponseEntity.status(HttpStatus.OK).body(blogService.getBlogById(blogId));
    }

    @GetMapping("/get/title/{title}")
    public ResponseEntity<?> getBlogByTitle(@PathVariable String title) {
        return ResponseEntity.status(HttpStatus.OK).body(blogService.getBlogByTitle(title));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBlog(@AuthenticationPrincipal User user, @RequestBody @Valid Blog blog) {
        blogService.addBlog(user.getId(), blog);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("Blog added successfully!"));
    }

    @PutMapping("/update/{blogId}")
    public ResponseEntity<?> updateBlog(@AuthenticationPrincipal User user, @PathVariable Integer blogId, @RequestBody @Valid Blog blog) {
        blogService.updateBlog(blogId, blog, user.getId());
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Blog updated successfully."));
    }

    @DeleteMapping("/delete/{blogId}")
    public ResponseEntity<?> deleteBlog(@AuthenticationPrincipal User user, @PathVariable Integer blogId) {
        blogService.deleteBlog(blogId, user.getId());
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Blog deleted successfully."));
    }
}
