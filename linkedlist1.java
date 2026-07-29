class node {
    int data;
    int next;
    int head;
    node(int data){
        this.data=data;
        this.next=null;

    }
}
class list{
    void addlast(int data){
        node newnode=new node(data);
        if(head=null){
            head=newnode;
            return;
        }
        node current=head;
        while(current.next !=null){
            current=current.next
        }
    }
}

    
