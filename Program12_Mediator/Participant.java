public abstract class Participant {
    protected ChatRoom chatRoom;
    protected String name;

    public Participant(ChatRoom chatRoom, String name) {
        this.chatRoom = chatRoom;
        this.name = name;
    }

    public abstract void sendMessage(String message);
    public abstract void receiveMessage(String message);
}
