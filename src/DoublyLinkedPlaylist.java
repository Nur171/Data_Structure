public class DoublyLinkedPlaylist {
    Song head;
    Song tail;
    Song current;
    int size;

    public void addSong(String title){
        Song newSong = new Song(title);
        if (head == null){
            head = newSong;
            tail = newSong;
            current = newSong;
            size++;
            return;
        }
        tail.next = newSong;
        tail.next.prev = tail;
        tail = newSong;
        size++;
    }

    public void nextSong(){
        if (current!= null && current.next != null){
            current = current.next;
            System.out.println("NS: Now playing:" + current.title);
        }else{
            System.out.println("End of playlist");
        }

    }

    public void prevSong(){
        if (current!= null && current.prev != null){
            current = current.prev;
            System.out.println("NP: Now playing:" + current.title);
        }else{
            System.out.println("Start of playlist");
        }
    }

    public void printPlaylist(){
        Song temp = head;
        System.out.print("Playlist: ");
        while(temp!= null){
            System.out.print( temp.title + " <-> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public void removeCurrent(){
        if(current == null) return;

        if (current == head){
            head = current.next;
            if (head != null)
                head.prev = null;
            current = head;
        }
        else if (current == tail){
            tail = tail.prev;
            if (tail != null)
                tail.next = null;
            current = tail;
        }
        else {
            current.prev.next = current.next;
            current.next.prev = current.prev;

            current = current.next;
        }
    }
}
