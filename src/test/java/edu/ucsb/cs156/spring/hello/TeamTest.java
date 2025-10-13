package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_true_for_same_object() {
        assertEquals(true, team.equals(team));
    }

    @Test
    public void equals_returns_false_for_different_class() {
        assertEquals(false, team.equals(new Object()));
    }

    @Test
    public void equals_returns_false_for_different_name() {
        assertEquals(false, team.equals(new Team("different-team")));
    }
    
    @Test
    public void equals_returns_false_for_different_members() {
        Team differentTeam = new Team("test-team");
        differentTeam.addMember("different-member");
        team.addMember("member1");
        assertEquals(false, team.equals(differentTeam));
    }
    
    @Test
    public void equals_returns_true_for_same_name_and_members() {
        Team sameTeam = new Team("test-team");
        sameTeam.addMember("member1");
        sameTeam.addMember("member2");
        team.addMember("member1");
        team.addMember("member2");
        assertEquals(true, team.equals(sameTeam));
    }

    @Test
    public void hashCode_returns_correct_hash_code() {
        int result = team.hashCode();
        int expectedResult = -1226298695;
        assertEquals(expectedResult, result);
    }
}
