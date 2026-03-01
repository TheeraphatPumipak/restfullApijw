package com.restFullAPI.restFullAPI.model;

import java.text.Normalizer.Form;


public class ForumGetAll {

	private Iterable<Forum> forum;

	public Iterable<Forum> getForum() {
		return forum;
	}

	public void setForum(Iterable<Forum> forum) {
		this.forum = forum;
	}

	public ForumGetAll(Iterable<Forum> forum) {
		super();
		this.forum = forum;
	}
}
