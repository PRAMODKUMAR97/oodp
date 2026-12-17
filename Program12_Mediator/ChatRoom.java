import java.util.ArrayList;
import java.util.List;

public class ChatRoom {
    private List<Participant> participants;

    public ChatRoom() {
        participants = new ArrayList<>();
    }

    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    public void sendMessage(String message, Participant sender) {
        for (Participant participant : participants) {
            if (participant != sender) {
                participant.receiveMessage(message);
            }
        }
    }
}
