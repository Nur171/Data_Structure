//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DoublyLinkedPlaylist list = new DoublyLinkedPlaylist();
        list.addSong("A");
        list.addSong("B");
        list.addSong("C");
        list.addSong("D");

        list.printPlaylist();
        list.nextSong();
        list.prevSong();
        list.removeCurrent();
        list.printPlaylist();

        MyStack stack = new MyStack();
        stack.printList();
        System.out.println();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);

        stack.printList();
        System.out.println();

        int popped = stack.pop();
        System.out.println("Deleted Node: " + popped);

        stack.printList();
        System.out.println();

        int deleted = stack.deleteMiddle();
        System.out.println("Deleted Middle Element: " + deleted);

        stack.printList();
        System.out.println();


    }
}