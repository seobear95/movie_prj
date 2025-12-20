package memo.dao;

import memo.util.DBUtil;
import memo.vo.MemoVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemoDAO {

    // 1. 등록
    public int insert(String content) {
        String sql = "INSERT INTO memo(content) VALUES (?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, content);
            return pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // 2. 전체 조회
    public List<MemoVO> selectAll() {
        List<MemoVO> list = new ArrayList<>();
        String sql = "SELECT * FROM memo ORDER BY id DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                MemoVO vo = new MemoVO(
                        rs.getInt("id"),
                        rs.getString("content"),
                        rs.getString("created_at")
                );
                list.add(vo);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. 검색
    public List<MemoVO> search(String keyword) {
        List<MemoVO> list = new ArrayList<>();
        String sql = "SELECT * FROM memo WHERE content LIKE ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                MemoVO vo = new MemoVO(
                        rs.getInt("id"),
                        rs.getString("content"),
                        rs.getString("created_at")
                );
                list.add(vo);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 4. 수정
    public int update(int id, String content) {
        String sql = "UPDATE memo SET content=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, content);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // 5. 삭제
    public int delete(int id) {
        String sql = "DELETE FROM memo WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}