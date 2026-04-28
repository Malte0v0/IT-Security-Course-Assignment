public class Note {
    private int id;
    private int ownerId;
    private String content;

    public Note(int id, int ownerId, String content) {
        this.id = id;
        this.ownerId = ownerId;
        this.content = content;
    }

    public int getId() {
        return id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public String getContent() {
        return content;
    }

    public String toString() {
        return id + ". " + content;
    }
}
