package controller;

import dto.MemberDTO;
import dto.TrainersDTO;
import dto.TrainingSessionsDTO;
import model.MemberModel;
import model.TrainersModel;
import model.TrainingSessionsModel;
import view.GymView;

import java.sql.SQLException;

public class GymController {

    private MemberModel memberModel = new MemberModel();
    private TrainersModel trainerModel = new TrainersModel();
    private TrainingSessionsModel trainingSessionsModel = new TrainingSessionsModel();
    private GymView view = new GymView();

    public void start() {
        boolean running = true;
        while (running) {
            view.displayMenu();
            int choice = view.getChoice();

            switch (choice) {
                case 1:
                    manageMembers();
                    break;
                case 2:
                    manageTrainers();
                    break;
                case 3:
                    TrainingSessions();
                    break;
                case 4:
                    RemoveTrainerSessions();
                    break;
                case 5:
                    ViewTrainerLoad();
                    break;
                case 6:
                    ViewAllTrainerSessions();
                    break;
                case 0:
                    running = false;
                    view.displayMessage("Thank you for using Gym Management System!");
                    break;
                default:
                    view.displayError("Invalid choice!");
            }
        }
    }

    private void manageMembers() {
        boolean back = false;
        while (!back) {
            view.displayPatientMenu();
            int choice = view.getChoice();

            try {
                switch (choice) {
                    case 1:
                        MemberDTO newMember = view.getMemberInput();
                        if (memberModel.addMember(newMember)) {
                            view.displayMessage("Member added successfully!");
                        }
                        break;
                    case 2:
                        int id = view.getMemberId();
                        MemberDTO member = memberModel.getMember(id);
                        view.displayMemeber(member);
                        break;
                    case 3:
                        view.displaymembers(memberModel.getAllMember());
                        break;
                    case 4:
                        MemberDTO updateMember = view.getMemberUpdateInput();
                        if (memberModel.updateMember(updateMember)) {
                            view.displayMessage("Member updated successfully!");
                        }
                        break;
                    case 5:
                        int deleteId = view.getMemberId();
                        if (memberModel.deleteMember(deleteId)) {
                            view.displayMessage("Member deleted successfully!");
                        }
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        view.displayError("Invalid choice!");
                }
            } catch (SQLException e) {
                view.displayError(e.getMessage());
            } catch (Exception e) {
                view.displayError("Invalid input!");
            }
        }
    }

    private void manageTrainers() {
        boolean back = false;
        while (!back) {
            view.displayMedicineMenu();
            int choice = view.getChoice();

            try {
                switch (choice) {
                    case 1:
                        TrainersDTO newTrainer = view.getTrainersInput();
                        if (trainerModel.addTrainers(newTrainer)) {
                            view.displayMessage("Trainer added successfully!");
                        }
                        break;
                    case 2:
                        int id = view.getTrainersId();
                        TrainersDTO trainer = trainerModel.getTrainers(id);
                        view.displayPatient(trainer);
                        break;
                    case 3:
                        view.displayTrainers(trainerModel.getAllTrainers());
                        break;
                    case 4:
                        TrainersDTO updateTrainer = view.getTrainersUpdateInput();
                        if (trainerModel.updateTrainers(updateTrainer)) {
                            view.displayMessage("Trainer updated successfully!");
                        }
                        break;
                    case 5:
                        int deleteId = view.getTrainersId();
                        if (trainerModel.deleteTrainers(deleteId)) {
                            view.displayMessage("Trainer deleted successfully!");
                        }
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        view.displayError("Invalid choice!");
                }
            } catch (SQLException e) {
                view.displayError(e.getMessage());
            } catch (Exception e) {
                view.displayError("Invalid input!");
            }
        }
    }

    private void TrainingSessions() {
        try {
            TrainingSessionsDTO trainingSession = view.getPrescriptionInput();
            if (trainingSessionsModel.AssignTrsiner(trainingSession)) {
                view.displayMessage("Trainer assigned successfully!");
            }
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Invalid input!");
        }
    }

    private void RemoveTrainerSessions() {
        try {
            int sessionId = view.getTrainingSessionsId();
            if (trainingSessionsModel.cancelTrainingSessions(sessionId)) {
                view.displayMessage("Training session cancelled successfully!");
            }
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Invalid input!");
        }
    }

    private void ViewAllTrainerSessions() {
        try {
            view.displayPrescriptions(trainingSessionsModel.getAllPrescriptions());
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        }
    }

    private void ViewTrainerLoad() {
        try {
            view.displayTrainers(trainerModel.getAllTrainers());
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        }
    }
}