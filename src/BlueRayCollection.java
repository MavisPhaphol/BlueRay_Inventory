public class BlueRayCollection {
    private static Node head=null;
    public void add(String title,String director,int yearOfRelease,double cost){
        Node temporary=new Node();
        BlueRayDisk blueRayDisk=new BlueRayDisk(title,director,yearOfRelease,cost);
        temporary.disk=blueRayDisk;
        temporary.nextDisk=null;
        if(head==null){
            head=temporary;
        }
        else{
            Node current=head;
            while (current.nextDisk!=null){
                current=current.nextDisk;
            }
            current.nextDisk=temporary;
        }
    }
    public void show_all(){
        Node temporary=head;
        while(temporary!=null){
            System.out.println(temporary.disk.toString());
            temporary=temporary.nextDisk;
        }
    }
}
