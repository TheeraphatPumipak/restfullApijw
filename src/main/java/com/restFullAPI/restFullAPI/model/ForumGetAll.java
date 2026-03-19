package com.restFullAPI.restFullAPI.model;

import java.text.Normalizer.Form;

import org.hibernate.annotations.Comments;




public class ForumGetAll {

	private Iterable<Forum> forum;

	public Iterable<Forum> getForum() {
		return forum;
	}

	public void setForum(Iterable<Forum> forum) {
		this.forum = forum;
	}

	public ForumGetAll(Iterable<Forum> list) {
		super();
		this.forum = list;
	}
}
