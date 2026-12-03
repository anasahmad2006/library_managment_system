package lib;

import java.io.Serializable;

public class AVLTree<T> implements Serializable {
    public Node<T> root;


    public int getHeight(Node<T> node){
        return (node==null)?-1:node.height;
    }
    public int getBalanceFactor(Node<T> node){
        return (node==null)?0:getHeight(node.left)-getHeight(node.right);
    }

    public Node<T> rightRotation(Node<T> root){
        Node<T> leftOrg=root.left;
        Node<T> rightInLeftOrg=leftOrg.right;

        leftOrg.right=root;
        root.left=rightInLeftOrg;

        root.height=Math.max(getHeight(root.left),getHeight(root.right))+1;
        leftOrg.height=Math.max(getHeight(leftOrg.left),getHeight(root.right))+1;

        return leftOrg;
    }
    public Node<T> leftRotation(Node<T> root){
        Node<T> rightOrg=root.right;
        Node<T> leftInRightOrg=rightOrg.left;

        rightOrg.left=root;
        root.right=leftInRightOrg;

        root.height=Math.max(getHeight(root.left),getHeight(root.right))+1;
        rightOrg.height=Math.max(getHeight(rightOrg.left),getHeight(rightOrg.right))+1;

        return rightOrg;
    }

    public Node<T> insert(T data,int key, Node<T> node) {
        if (node == null) {
            return new Node<T>(data,key);
        }
        if ((node.key) > key) {
            node.left = insert(data,key, node.left);
        } else if((node.key)<key){
            node.right = insert(data,key, node.right);
        } else{
            return node;
        }
        node.height=1+Math.max(getHeight(node.left),getHeight(node.right));
        int balance=getBalanceFactor(node);

        //rightRotationCase
        if(balance>1&&key<node.left.key){
            return rightRotation(node);
        }
        //leftRotationCase
        if(balance<-1&&key>node.right.key){
            return leftRotation(node);
        }
        //left-rightRotationCase
        if(balance>1&&key>node.left.key){
            node.left=leftRotation(node.left);
            return rightRotation(node);
        }
        //right-leftRotationCase
        if(balance<-1&&key<node.right.key){
            node.right=rightRotation(node.right);
            return leftRotation(node);
        }
        return node;
    }

    public Node<T> search(int key, Node<T> node) {
        if (node == null) {
            return null;
        }
        if (node.key == key) {
            return node;
        } else if (node.key < key) {
            return search(key, node.right);
        } else {
            return search(key, node.left);
        }
    }

    public Node<T> minElement(Node<T> root) {
        if (root.left != null) {
            return minElement(root.left);
        }
        else {
            return root;
        }
    }
    public Node<T> delete(int key,Node<T> node) {
        if (node == null) {
            return null;
        }
        if (node.key < key) {
            node.right = delete(key, node.right);
        } else if (node.key > key) {
            node.left = delete(key, node.left);
        } else {
            if (node.left == null && node.right == null) {
                return null;
            } else if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            } else {
                Node<T> temp = minElement(node.right);
                node.key=temp.key;
                node.data = temp.data;
                node.right = delete(temp.key, node.right);
            }
        }
        node.height=1+Math.max(getHeight(node.left),getHeight(node.right));
        int balance=getBalanceFactor(node);
        //rightRotationCase
        if(balance>1&&getBalanceFactor(node.left)>=1){
            return rightRotation(node);
        }
        //left-rightRotationCase
        if(balance>1&&getBalanceFactor(node.left)<0){
            node.left=leftRotation(node.left);
            return rightRotation(node);
        }
        //leftRotationCase
        if(balance<-1&&getBalanceFactor(node.right)<=0){
            return leftRotation(node);
        }
        //right-leftRotationCase
        if(balance<-1&&getBalanceFactor(node.right)>0){
            node.right=rightRotation(node.right);
            return leftRotation(node);
        }
        return node;
    }

    public void edit(int key,Node<T> root,T newData){
        if (root == null) {
            return;
        }
        if (root.key == key) {
            root.data=newData;
        } else if (root.key < key) {
            edit(key, root.right,newData);
        } else {
            edit(key, root.left,newData);
        }
    }

}
