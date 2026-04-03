package dto;

public class TrainersDTO {
    private  int id;
    private String name;
    private int max_trainee;
    private int current_trainee_count;

    public TrainersDTO(int id, String name, int max_trainee, int current_trainee_count) {
        this.id = id;
        this.name = name;
        this.max_trainee = max_trainee;
        this.current_trainee_count = current_trainee_count;
    }
    public TrainersDTO( String name, int max_trainee, int current_trainee_count) {
        this.id = id;
        this.name = name;
        this.max_trainee = max_trainee;
        this.current_trainee_count = current_trainee_count;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMax_trainee() {
        return max_trainee;
    }

    public void setMax_trainee(int max_trainee) {
        this.max_trainee = max_trainee;
    }

    public int getCurrent_trainee_count() {
        return current_trainee_count;
    }

    public void setCurrent_trainee_count(int current_trainee_count) {
        this.current_trainee_count = current_trainee_count;
    }

    @Override
    public String toString() {
        return "Trainer [ID=" + id + ", Name=" + name + ", Max Trainees=" + max_trainee +
                ", Current Trainees=" + current_trainee_count + "]";
    }
}
