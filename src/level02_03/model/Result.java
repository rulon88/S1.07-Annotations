package level02_03.model;

import annotations.JsonSerializable;

@JsonSerializable(directory = "output/json")
public class Result {

    private final Contestant winner;
    private final String criterion;
    private final int score;

    public Result(Contestant winner, String criterion, int score) {
        this.winner = winner;
        this.criterion = criterion;
        this.score = score;
    }

    public Contestant getWinner() {
        return winner;
    }

    public String getCriterion() {
        return criterion;
    }

    public int getScore() {
        return score;
    }
}
