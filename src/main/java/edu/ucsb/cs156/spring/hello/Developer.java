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
        return "William";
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
        team.addMember("Omar Ahmed");
        team.addMember("Saqif Ayaan");
        team.addMember("Alex");
        team.addMember("Quinn Theodore Roger");
        team.addMember("William Paul");
        team.addMember("Mihir");
        return team;
    }
}
