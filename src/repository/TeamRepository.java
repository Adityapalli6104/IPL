package repository;

import entity.Team;

public class TeamRepository {
	// should return MI team Details
 public static Team getRCBTeamDetails() {
		Team team=new Team();
		team.setId(101);
		team.setTeamName("ROYAL CHALLENGERS BENGALURU");
		team.setCaptainName("VIRAT KOHLI");
		team.setCoachName("Dinesh Karthik");
		team.setnRR(2.21f);
		team.setQualified(true);
		return team;
	}

}
