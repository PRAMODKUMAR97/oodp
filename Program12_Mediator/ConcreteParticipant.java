public class ConcreteParticipant extends Participant {
    public ConcreteParticipant(ChatRoom chatRoom, String name) {
        super(chatRoom, name);
    }

    public void sendMessage(String message) {
        System.out.println(this.name + " sends: " + message);
        chatRoom.sendMessage(message, this);
    }

    public void receiveMessage(String message) {
        System.out.println(this.name + " received: " + message);
    }
}
