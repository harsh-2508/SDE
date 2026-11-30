import java.util.*;

public class Tree {

  static class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
      this.data=data;
      this.left=null;
      this.right=null;
    }
  }

  // Pre-order construction of binary tree
  static class BinaryTree{
    static int idx=-1;
    public static Node buildTree(int nodes[]){
      idx++;
      if(nodes[idx]==-1){
        return null;
      }

      Node newNode=new Node(nodes[idx]);
      newNode.left=buildTree(nodes);
      newNode.right=buildTree(nodes);
      return newNode;
    }

    //Tree Traversals
  // A) Pre-order traversal--> Root LS RS
  public static void preorder(Node root){
    if(root==null){
      return;
    }

    System.out.print(root.data+" ");
    preorder(root.left);
    preorder(root.right);
  }

  //B)inorder
  public static void inorder(Node root){
    if(root==null){
      return;
    }

    inorder(root.left);
    System.out.print(root.data+" ");
    inorder(root.right);
  }
  //C) postorder
   public static void postorder(Node root){
    if(root==null){
      return;
    }

    postorder(root.left);
    postorder(root.right);
    System.out.print(root.data+" ");
  }
  //D)level-order
  public static void levelOrder(Node root){
    if(root==null){
      return;
    }

    Queue<Node> q=new LinkedList<>();
    q.add(root);
    // q.add(null);

    while(!q.isEmpty()){
      Node currNode=q.remove();
      if(currNode==null){
        System.out.println(); //go to next line for next level
        if(q.isEmpty()){
          break;
        }
      }
      else{
        System.out.print(currNode.data+" ");
        if(currNode.left!=null){
          q.add(currNode.left);
        }
        if(currNode.right!=null){
          q.add(currNode.right);
        }
      }
    }
  }
  //

  //height of a tree
  public static int height(Node root){
    if(root==null){
      return 0;
    }

    int lh=height(root.left);
    int rh=height(root.right);
    return Math.max(lh,rh)+1;

  }

  public static int count(Node root){
    if(root==null){
      return 0;
    }

    int leftcount=count(root.left);
    int rightcount=count(root.right);
    return leftcount+rightcount+1;
  }

  public static int sum(Node root){
    if(root==null){
      return 0;
    }

    int leftsum=sum(root.left);
    int rightsum=sum(root.right);
    return leftsum+rightsum+root.data;
  }


  }

  public static void main(String[] args) {
    
    int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
    BinaryTree tree=new BinaryTree();
    Node root=tree.buildTree(nodes);
    // System.out.println(root.data);
    tree.preorder(root);
    System.out.println();
    tree.inorder(root);
    System.out.println();
    tree.postorder(root);
    System.out.println();
    tree.levelOrder(root);
    System.out.println();
    System.out.println(tree.height(root));
    System.out.println(tree.count(root));
    System.out.println(tree.sum(root));
  }
  
}
