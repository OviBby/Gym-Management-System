package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TrainingSessionsDTO {
    private int id;
    private int member_id;
    private int trainer_id;
    private LocalDateTime assigned_date;

    public TrainingSessionsDTO(int id, int member_id, int trainer_id, LocalDateTime assigned_date) {
        this.id = id;
        this.member_id = member_id;
        this.trainer_id = trainer_id;
        this.assigned_date = assigned_date;
    }

    public TrainingSessionsDTO(int member_id, int trainer_id) {
        this.member_id = member_id;
        this.trainer_id = trainer_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMember_id() {
        return member_id;
    }

    public void setMember_id(int member_id) {
        this.member_id = member_id;
    }

    public int getTrainer_id() {
        return trainer_id;
    }

    public void setTrainer_id(int trainer_id) {
        this.trainer_id = trainer_id;
    }

    public LocalDateTime getAssigned_date() {
        return assigned_date;
    }

    public void setAssigned_date(LocalDate assigned_date) {
        this.assigned_date = assigned_date.atStartOfDay();
    }

    @Override
    public String toString() {
        return "Training Session [ID=" + id + ", Member ID=" + member_id +
                ", Trainer ID=" + trainer_id + ", Assigned Date=" + assigned_date + "]";
    }
}