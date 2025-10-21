package level02_03.model;

public class Contestant {

    private final String name;
    private final String nickname;
    private final Category category;
    private final String presentationPhrase;

    public Contestant(String name, String nickname, Category category, String presentationPhrase) {
        this.name = name;
        this.nickname = nickname;
        this.category = category;
        this.presentationPhrase = presentationPhrase;
    }

    public String getName() {
        return name;
    }

    public String getNickname() {
        return nickname;
    }

    public Category getCategory() {
        return category;
    }

    public String getPresentationPhrase() {
        return presentationPhrase;
    }
}
