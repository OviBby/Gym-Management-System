package model;

import util.CrudUtil;
import db.DBConnection;
import dto.TrainersDTO;
import dto.TrainingSessionsDTO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrainingSessionsModel {

    private TrainersModel trainersModel = new TrainersModel();

    public boolean AssignTrsiner(TrainingSessionsDTO trainingSessionsDTO) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        conn.setAutoCommit(false);

        try {

            TrainersDTO trainersDTO = trainersModel .getTrainers(TrainingSessionsDTO.getTrainer_id());
            if (trainersDTO == null) {
               throw  new SQLException("Trainers not found");
            }
            if (trainersDTO.getCurrent_trainee_count()< 1){
                throw new SQLException("Trainer not found");
            }




            boolean traineeCountUpdated = CrudUtil.execute(
                    "UPDATE trainers SET current_trainee_count = current_trainee_count - 1 WHERE id = ?",
                    TrainingSessionsDTO.getTrainer_id()

            );


            boolean TrainingSessionsSaved = CrudUtil.execute(
                    "INSERT INTO  training_sessions (member_id, trainer_id) VALUES (?, ?)",
                    TrainingSessionsDTO.getMember_id(),
                    TrainingSessionsDTO.getTrainer_id()
            );

            if (traineeCountUpdated && TrainingSessionsSaved) {
                conn.commit();
                return true;
            } else {
                conn.rollback();
                return false;
            }
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public boolean cancelTrainingSessions(int TrainingSessionsId) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        conn.setAutoCommit(false);

        try {

            TrainingSessionsDTO  trainingSessionsDTO = getTrainingSessions(TrainingSessionsId);
            if (trainingSessionsDTO == null) {
                throw new SQLException("trainingSessions not found");
            }


            boolean traineeCountUpdated = CrudUtil.execute(
                    "UPDATE trainers SET current_trainee_count = current_trainee_count + 1 WHERE id = ?",
                   TrainingSessionsDTO.getTrainer_id()
            );


            boolean TrainingSessionsDeleted = CrudUtil.execute(
                    "DELETE FROM training_sessions WHERE id = ?",
                    TrainingSessionsId
            );

            if (traineeCountUpdated && TrainingSessionsDeleted ) {
                conn.commit();
                return true;
            } else {
                conn.rollback();
                return false;
            }
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public TrainingSessionsDTO getTrainingSessions(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM  training_sessions WHERE id = ?", id);
        if (rs.next()) {
            return new TrainingSessionsDTO(
                    rs.getInt("id"),
                    rs.getInt(" member_id"),
                    rs.getInt("trainer_id"),
                    rs.getTimestamp(" assigned_date").toLocalDateTime()
            );
        }
        return null;
    }

    public List<TrainingSessionsDTO> getAllPrescriptions() throws SQLException {
        List<TrainingSessionsDTO> trainingSessionsDTO = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM training_sessions");
        while (rs.next()) {
            trainingSessionsDTO.add(new TrainingSessionsDTO(
                    rs.getInt("id"),
                    rs.getInt(" member_id"),
                    rs.getInt("trainer_id"),
                    rs.getTimestamp(" assigned_date").toLocalDateTime()
            ));
        }
        return trainingSessionsDTO;
    }
}
