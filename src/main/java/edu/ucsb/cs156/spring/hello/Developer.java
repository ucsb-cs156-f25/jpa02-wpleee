package edu.ucsb.cs156.spring.hello;

/**
 * A class with static methods to provide information about the developer.
 */

public class Developer {

    // This class is not meant to be instantiated
    // so we make the constructor private

    private Developer() {}
    
    /**
     * Get the name of the developer
     */

    public static String getName() {
        return "William L.";
    }

    /**
     * Get the github id of the developer
     * @return github id of the developer
     */

    public static String getGithubId() {
        return "wpleee";
    }

    /**
     * Get the developers team
     * @return developers team as a Java object
     */
    
    public static Team getTeam() {
        Team team = new Team("f25-16");
        team.addMember("Omar A.");
        team.addMember("Saqif A.");
        team.addMember("Alex Jeong");
        team.addMember("Quinn K.");
        team.addMember("William L.");
        team.addMember("Mihir S.");
        return team;
    }
}
