 public class Subject{
        String name;
        int targetHours;
        int hoursStudied;

        public Subject(String name, int targetHours){
            this.name = name;
            this.targetHours = targetHours;
            this.hoursStudied= 0;
        }

        public void addHours(int hours){
            hoursStudied += hours;

        }
        public void showProgress(){
            System.out.println(name+":"+hoursStudied+"/"+targetHours+ "hours studied");
        }
    }
