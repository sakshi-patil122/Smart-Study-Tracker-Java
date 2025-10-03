import java.io.Serializable;

public class Subject implements Serializable {
    String name;
    int targetHours;
    int completedHours;

    public Subject(String name, int targetHours) {
        this.name = name;
        this.targetHours = targetHours;
        this.completedHours = 0;
    }

    public void addHours(int hours) {
        completedHours += hours;
    }

    public String getProgressSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Subject: ").append(name).append("\n");
        summary.append("Target Hours: ").append(targetHours).append("\n");
        summary.append("Completed Hours: ").append(completedHours).append("\n");

        double percent = ((double) completedHours / targetHours) * 100;
        summary.append("Progress: ").append(String.format("%.2f", percent)).append("%\n");

        if (percent >= 100) {
            summary.append("BTS says: 'You've worked hard. You deserve to be happy.'\n");
        } else if (percent >= 75) {
            summary.append("BTS says: 'Go your own way, even if you live a day.'\n");
        } else if (percent >= 50) {
            summary.append("BTS says: 'Don't be afraid, don't worry. The end and the beginning are connected.'\n");
        } else if (percent >= 25) {
            summary.append("BTS says: 'Effort makes you. You will regret someday if you don't do your best now.'\n");
        }

        summary.append("------------------------\n");
        return summary.toString();
    }

    public void showProgress() {
        System.out.println("Subject: " + name);
        System.out.println("Target Hours: " + targetHours);
        System.out.println("Completed Hours: " + completedHours);

        double percent = ((double) completedHours / targetHours) * 100;
        int bars = (int) (percent / 10);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < 10; i++) {
            bar.append(i < bars ? "#" : "-");
        }
        bar.append("] ").append(String.format("%.2f", percent)).append("%");
        System.out.println("Progress: " + bar);

        if (percent >= 100) {
            System.out.println("BTS says: 'You've worked hard. You deserve to be happy.'");
        } else if (percent >= 75) {
            System.out.println("BTS says: 'Go your own way, even if you live a day.'");
        } else if (percent >= 50) {
            System.out.println("BTS says: 'Don't be afraid, don't worry. The end and the beginning are connected.'");
        } else if (percent >= 25) {
            System.out.println("BTS says: 'Effort makes you. You will regret someday if you don't do your best now.'");
        }

        System.out.println("------------------------");
    }
}