package com.vibecoding.astraplanner.model;

import java.time.LocalDate;

/**
 * Reflection journal entity.
 */
public class JournalEntry {
    private LocalDate date;
    private String highlight;
    private String challenge;
    private String nextAction;

    public JournalEntry() {
    }

    public JournalEntry(LocalDate date, String highlight, String challenge, String nextAction) {
        this.date = date;
        this.highlight = highlight;
        this.challenge = challenge;
        this.nextAction = nextAction;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getHighlight() {
        return highlight;
    }

    public void setHighlight(String highlight) {
        this.highlight = highlight;
    }

    public String getChallenge() {
        return challenge;
    }

    public void setChallenge(String challenge) {
        this.challenge = challenge;
    }

    public String getNextAction() {
        return nextAction;
    }

    public void setNextAction(String nextAction) {
        this.nextAction = nextAction;
    }
}
