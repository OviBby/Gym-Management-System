package view;

import dto.MemberDTO;
import dto.TrainersDTO;
import dto.TrainingSessionsDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import static dto.TrainingSessionsDTO.member_id;
import static dto.TrainingSessionsDTO.trainer_id;

public class GymView<Trainer> {

    private Scanner scanner = new Scanner(System.in);
public void start(){
    GymView gymView = new GymView();
    gymView.displayMenu();
}
    public void displayMenu() {
        System.out.println("\n========== GYM MANAGEMENT SYSTEM ==========");
        System.out.println("1. Manage Members");
        System.out.println("2. Manage Trainers");
        System.out.println("3. Assign Trainer");
        System.out.println("4. Remove Trainer Sessions");
        System.out.println("5. View Trainer Load");
        System.out.println("6. View All Trainer Sessions ");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    public void displayPatientMenu() {
        System.out.println("\n----- Member Management -----");
        System.out.println("1. Add Member");
        System.out.println("2. View Member");
        System.out.println("3. View All Member");
        System.out.println("4. Update Member");
        System.out.println("5. Delete Member");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }

    public void displayMedicineMenu() {
        System.out.println("\n----- Trainers Management -----");
        System.out.println("1. Add Trainers");
        System.out.println("2. View Trainers");
        System.out.println("3. View All Trainers");
        System.out.println("4. Update Trainers");
        System.out.println("5. Delete Trainers");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }

    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public MemberDTO getMemberInput() {
        System.out.print("Enter Member name: ");
        String name = scanner.nextLine();
        System.out.print("Enter membership_type: ");
        String membership_type = scanner.nextLine();
        return new MemberDTO(name,membership_type);
    }

    public MemberDTO getMemberUpdateInput() {
        System.out.print("Enter Member ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new membership_type: ");
        String membership_type = scanner.nextLine();
        return new MemberDTO(id, name,membership_type);
    }

    public int getMemberId() {
        System.out.print("Enter Member ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public TrainersDTO getTrainersInput() {
        System.out.print("Enter Trainers name: ");
        String name = scanner.nextLine();
        System.out.print("Enter  max_trainee: ");
       int  max_trainee = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter current_trainee_count: ");
        int current_trainee_count = Integer.parseInt(scanner.nextLine());
        return new TrainersDTO( name,max_trainee, current_trainee_count);
    }

    public TrainersDTO getTrainersUpdateInput() {
        System.out.print("Enter Trainers ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter max_trainee: ");
        int  max_trainee = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter newcurrent_trainee_count: ");
        int current_trainee_count = Integer.parseInt(scanner.nextLine());
        return new TrainersDTO( name,max_trainee, current_trainee_count);
    }

    public int getTrainersId() {
        System.out.print("Enter Trainers ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public TrainingSessionsDTO getPrescriptionInput() {
        System.out.print("Enter Trainers ID: ");
        int TrainersId = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter member ID: ");
        int memberId = Integer.parseInt(scanner.nextLine());
        return new TrainingSessionsDTO(member_id,trainer_id);
    }

    public int getTrainingSessionsId() {
        System.out.print("Enter TrainingSessions ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void displayPatient(TrainersDTO trainersDTO) {
        if (trainersDTO != null) {
            System.out.println("\n" + trainersDTO);
        } else {
            System.out.println("Trainers not found!");
        }
    }

    public void displayTrainers(List<TrainersDTO> Trainer) {
        System.out.println("\n===== All Trainers =====");
        if (Trainer.isEmpty()) {
            System.out.println("No Trainers found.");
        } else {
            for (TrainersDTO T : Trainer) {
                System.out.println(T);
            }
        }
    }

    public void displayMemeber(MemberDTO member) {
        if (member != null) {
            System.out.println("\n" +member);
        } else {
            System.out.println("Member not found!");
        }
    }

    public void displaymembers(List<MemberDTO> members) {
        System.out.println("\n===== View Trainer Load =====");
        if (members.isEmpty()) {
            System.out.println("No members found.");
        } else {
            for (MemberDTO m : members) {
                System.out.println(m);
            }
        }
    }

    public void displayPrescriptions(List<TrainingSessionsDTO> trainingSessions) {
        System.out.println("\n=====  View All Trainer Sessions =====");
        if (trainingSessions.isEmpty()) {
            System.out.println("No trainingSessions found.");
        } else {
            for (TrainingSessionsDTO TS : trainingSessions) {
                System.out.println(TS);
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println("\n" + message);
    }

    public void displayError(String error) {
        System.err.println("\nERROR: " + error);
    }
}
