interface Worker {
    default void work() {
        System.out.println("Worker is working.");
    }
}
interface Manager {
    default void work() {
        System.out.println("Manager is managing.");
    }
}
class TeamLeader implements Worker, Manager {

    @Override
    public void work() {
        System.out.println("TeamLeader is leading the team.");
    }
}
public class DefaultMethodConflictDemo {
    public static void main(String[] args) {
        TeamLeader leader = new TeamLeader();
        leader.work(); 
    }
}
