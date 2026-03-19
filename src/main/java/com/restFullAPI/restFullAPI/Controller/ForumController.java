

package com.restFullAPI.restFullAPI.Controller;

import java.time.LocalDateTime;
import java.util.Optional;

import org.hibernate.annotations.Comments;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restFullAPI.restFullAPI.model.Forum;
import com.restFullAPI.restFullAPI.model.ForumGetAll;
import com.restFullAPI.restFullAPI.model.ForumRepository;
@RestController
@RequestMapping("/api/v1/forum")
public class ForumController {

	@Autowired
	ForumRepository repo;

	@GetMapping("")
	public ForumGetAll getAllComment() {
		Iterable<Forum> list = repo.findAll();
		return new ForumGetAll(list);
	}
	
	@GetMapping("/{id}")
	public Optional<Forum> getCommentByid(@PathVariable("id") Integer cid) {
		Optional<Forum> list = repo.findById(cid);
		return list;
	}
	@PostMapping("")
	public Forum insertComment(@RequestBody Forum forum) {
		LocalDateTime now = LocalDateTime.now();
		forum.setDate(now);
		Forum savedComment = repo.save(forum);
	    return savedComment;
		
	}
	
	@PatchMapping("/{id}/love")
	public Forum editComment(@PathVariable("id") Integer cid ) {
		Forum comment = repo.findById(cid).get();
		comment.setLove(comment.getLove()+1);
	    return repo.save(comment);
		
	}
	
	@DeleteMapping("/{id}")
	public String deleteComment(@PathVariable("id") Integer cid ) {
		repo.deleteById(cid);
	    return ("delete" +cid);
		
	}
   @PutMapping("/{id}")
   public String update(@PathVariable("id") Integer cid ,@RequestBody Forum newforum) {
	   Forum comment = repo.findById(cid).get();
	   comment.setAuthor(newforum.getAuthor());
	   comment.setDetail(newforum.getDetail());
	   repo.save(comment);
	   return "success";
   }

}