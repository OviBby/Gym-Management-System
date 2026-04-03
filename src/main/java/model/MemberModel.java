package model;

import util.CrudUtil;
import dto.MemberDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberModel {
    public boolean addMember(MemberDTO memberDTO) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO members (name,membership_type) VALUES ( ?, ?)",

                memberDTO.getName(),
                memberDTO.getMembership_type()

        );
    }

    public MemberDTO getMember(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM members WHERE id = ?", id);
        if (rs.next()) {
            return new MemberDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("membership_type")
            );
        }
        return null;
    }

    public static List<MemberDTO> getAllMember() throws SQLException {
        List<MemberDTO> medicines = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM members");
        while (rs.next()) {
            medicines.add(new MemberDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("membership_type")

            ));
        }
        return medicines;
    }

    public static boolean updateMember(MemberDTO memberDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE members SET name = ?, membership_type = ? WHERE id = ?",

                memberDTO.getName(),
                memberDTO.getMembership_type(),
                memberDTO.getId()

        );
    }

    public static boolean deleteMember(int id) throws SQLException {
        return CrudUtil.execute("DELETE FROM members WHERE id = ?", id);
    }
}

