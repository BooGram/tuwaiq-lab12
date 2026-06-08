package com.example.tuwaiqlab12.Service;

import com.example.tuwaiqlab12.Api.ApiException;
import com.example.tuwaiqlab12.Model.Blog;
import com.example.tuwaiqlab12.Model.User;
import com.example.tuwaiqlab12.Repository.AuthRepository;
import com.example.tuwaiqlab12.Repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {

    private final BlogRepository blogRepository;
    private final AuthRepository authRepository;

    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    public List<Blog> getMyBlogs(Integer userId) {
        User user = authRepository.findUserById(userId);
        return blogRepository.findAllByUser(user);
    }

    public Blog getBlogById(Integer blogId) {
        Blog blog = blogRepository.findBlogById(blogId);
        if (blog == null) {
            throw new ApiException("Blog not found.");
        }
        return blog;
    }

    public Blog getBlogByTitle(String title) {
        Blog blog = blogRepository.findBlogByTitle(title);
        if (blog == null) {
            throw new ApiException("Blog with this title not found.");
        }
        return blog;
    }

    public void addBlog(Integer userId, Blog blog) {
        User user = authRepository.findUserById(userId);
        blog.setUser(user);
        blogRepository.save(blog);
    }

    public void updateBlog(Integer blogId, Blog newBlog, Integer userId) {
        Blog oldBlog = blogRepository.findBlogById(blogId);

        if (oldBlog == null) {
            throw new ApiException("Blog not found.");
        }

        if (!oldBlog.getUser().getId().equals(userId)) {
            throw new ApiException("Sorry, you do not have the authority to update this blog!");
        }

        oldBlog.setTitle(newBlog.getTitle());
        oldBlog.setBody(newBlog.getBody());
        blogRepository.save(oldBlog);
    }

    public void deleteBlog(Integer blogId, Integer userId) {
        Blog blog = blogRepository.findBlogById(blogId);

        if (blog == null) {
            throw new ApiException("Blog not found.");
        }

        if (!blog.getUser().getId().equals(userId)) {
            throw new ApiException("Sorry, you do not have the authority to delete this blog!");
        }

        blogRepository.deleteById(blogId);
    }
}