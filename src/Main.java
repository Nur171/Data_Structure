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

    }
}