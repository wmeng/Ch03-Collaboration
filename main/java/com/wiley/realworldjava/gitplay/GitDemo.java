package com.wiley.realworldjava.gitplay;

public class GitDemo {
    private String description;

    public GitDemo(String description) {
        this.description = description;
    }

    public void displayDescription() {
        System.out.println("Description: " + description);
    }

    public void setAndDisplayDescription(String description) {
        this.description = description;
        System.out.println("Description: " + description);
    }

    public static void main(String[] args) {
        GitDemo demo = new GitDemo("Hello, Git!");

        demo.description = "Continuing on branch";
        demo.displayDescription();;
        
        // Display the initial description
        demo.displayDescription();

        // Make more changes and commit
        demo.description = "Version control with Git is fun and easy.";
        demo.displayDescription();

        // Make another change
        demo.description = "Changes for rebase";
        demo.displayDescription();

        // And yet another change
        demo.description = "Change2 for rebase";
        demo.displayDescription();
    }
}
