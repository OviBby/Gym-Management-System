package model;

import util.CrudUtil;
import dto.TrainersDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrainersModel {
    public boolean addTrainers(TrainersDTO trainersDTO) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO trainers (name, max_trainee,current_trainee_count) VALUES (?, ?,?)",
                trainersDTO.getName(),
                trainersDTO.getMax_trainee(),
                trainersDTO.getCurrent_trainee_count()
        );
    }

    public TrainersDTO getTrainers(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM trainers WHERE id = ?", id);
        if (rs.next()) {
            return new TrainersDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("max_trainee"),
                    rs.getInt("current_trainee_count")

            );
        }
        return null;
    }

    public List<TrainersDTO> getAllTrainers() throws SQLException {
        List<TrainersDTO> trainersDTO = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM trainers");
        while (rs.next()) {
            trainersDTO .add(new TrainersDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("max_trainee"),
                    rs.getInt("current_trainee_count")
            ));
        }
        return trainersDTO ;
    }

    public boolean updateTrainers(TrainersDTO trainersDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE trainers SET name = ?, max_trainee = ?,current_trainee_count =?  WHERE id = ?",
                trainersDTO.getName(),
                trainersDTO.getMax_trainee(),
                trainersDTO.getCurrent_trainee_count(),
                trainersDTO.getId()
        );
    }

    public boolean deleteTrainers(int id) throws SQLException {
        return CrudUtil.execute("DELETE FROM trainers WHERE id = ?", id);
    }
}
