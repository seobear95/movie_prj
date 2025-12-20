package memo.vo;

public class MemoVO {
    private int id;
    private String content;
    private String createdAt;

    public MemoVO(int id, String content, String createdAt) {
        this.id = id;
        this.content = content;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public String getContent() { return content; }
    public String getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "[" + id + "] " + content + " (" + createdAt + ")";
    }
}
