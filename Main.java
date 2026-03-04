import java.time.Instant;
import java.util.ArrayList;
import tasktest.*;

public class Main {

    static ArrayList<Task> taskList = new ArrayList<Task>();
    public static void main(String[] args) {
        // System.out.println(Task.TaskStatus.DOING);
        taskList.add(new Task("掃除"));
        taskList.add(new Task("振込", Instant.parse("2007-12-03T10:15:30.00Z")));
        taskList.add(new Task("洗濯"));

        System.out.println(getAllTaskString(taskList));

        taskList.get(1).finish();
        taskList.add(new Task("回覧板回す"));

        System.out.println("----------------------------------");
        System.out.println(getAllTaskString(taskList));
        
    }

    private static String getAllTaskString(ArrayList<Task> tList){
        String rtnStr = "";
        for (Task task :taskList) {
            rtnStr += task.toString() + "\n";
        }

        return rtnStr.strip();
    }
}

