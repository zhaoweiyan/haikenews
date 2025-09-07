package com.lcworld.haiwainet.receiver;

import com.lcworld.haiwainet.ui.attention.adapter.CommentAdapter;

import java.util.ArrayList;
import java.util.List;

public class CommentMessageObject {
    private List<CommentAdapter> objects = new ArrayList<>();
    private static CommentMessageObject commentMessageObject = new CommentMessageObject();

    private CommentMessageObject() {

    }

    public static CommentMessageObject getInstance() {
        return commentMessageObject;
    }

    public void addCommentAdapter(CommentAdapter o) {
        objects.add(0, o);
    }

    public CommentAdapter getCommentAdapter() {
        if (objects.size() > 1) {
            return objects.get(1);
        }
        return null;
    }

    public void removeCommentAdapter(CommentAdapter o) {
        if (objects.contains(o)) {
            objects.remove(o);
        }
    }
}
