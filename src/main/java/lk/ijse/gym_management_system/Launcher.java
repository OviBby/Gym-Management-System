package lk.ijse.gym_management_system;

import controller.GymController;
import javafx.application.Application;
import view.GymView;

public class Launcher {
    public static void main(String[] args) {
        GymController gymController = new GymController();
        gymController.start();

    }
}
