package com.lcworld.haiwainet.framework.livedata;

public class Item {

    private int id;
    private boolean liked;

    public Item(int id, boolean liked) {
        this.id = id;
        this.liked = liked;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isLiked() {
        return liked;
    }

    public void setLiked(boolean liked) {
        this.liked = liked;
    }
}
