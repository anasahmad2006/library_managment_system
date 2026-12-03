package lib;

import java.io.Serializable;

public class Node<T> implements Serializable {
    public int key;
    public T data;
    public Node<T> left,right;
    public int height;

    public Node(T data,int key){
        this.data=data;
        this.key=key;
        this.left=this.right=null;
        this.height=0;
    }
}
