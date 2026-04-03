package lk.ijse.gym_management_system;

import controller.GymController;
import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
       GymController controller = new GymController();
        controller.start();

    }
}
