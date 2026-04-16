package com.Instagram.instagram_api.repository;

import com.Instagram.instagram_api.modal.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Integer> {


}
