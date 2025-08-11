class Tree
{
    class Node
    {
        int key;
        Node left,right;
        public Node(int item){
            key=item;
            left=right=null;

        }
    }
    Node root;
    Tree(){
        root=null;
    }
    void insert(int key)
    {
        root=insertNode(root,key);
    }
    Node insertNode(Node root,int key)
    {
        if(root==null)
        {
            root=new Node(key);
            return root;
        }
        if(key<root.key)
        {
            root.left=insertNode(root.left,key);
        }
        else if(key>root.key)
        {
            root.right=insertNode(root.right,key);
        }
        return root;

    }
    void inOrder(Node root)
    {
        if(root!=null){
        inOrder(root.left);
        System.out.println(root.key);
        inOrder(root.right);
        }
    }
    void treeins(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            insert(arr[i]);
        }

    }
    public static void main(String args[])
    {
        Tree sort=new Tree();
        int arr[]={3,4,5,6,7};
        sort.treeins(arr);
        sort.inOrder(sort.root);
    }
}