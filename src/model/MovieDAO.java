/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO implements DAOInterface {
    Connection conn;
    
    public MovieDAO(){
        conn = Connector.getConnection();
    }
    
    @Override
    public void insert (Movie movie){
        String sql = "INSERT INTO film (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, movie.getJudul());
            pst.setDouble(2, movie.getAlur());
            pst.setDouble(3, movie.getPenokohan());
            pst.setDouble(4, movie.getAkting());
            pst.setDouble(5, movie.getNilai());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void update(Movie movie) {
        String sql = "UPDATE film SET alur=?, penokohan=?, akting=?, nilai=? WHERE judul=?";
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setDouble(1, movie.getAlur());
            pst.setDouble(2, movie.getPenokohan());
            pst.setDouble(3, movie.getAkting());
            pst.setDouble(4, movie.getNilai());
            pst.setString(5, movie.getJudul());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
     
    @Override
    public void delete(String judul){
        String sql = "DELETE FROM film WHERE judul=?";
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, judul);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<Movie> getAll(){
        List<Movie> listMovie = new ArrayList<>();
        String sql = "SELECT * FROM film";
        
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {                
                Movie m = new Movie();
                m.setJudul(rs.getString("judul"));
                m.setAlur(rs.getDouble("alur"));
                m.setPenokohan(rs.getDouble("penokohan"));
                m.setAkting(rs.getDouble("akting"));
                m.setNilai(rs.getDouble("nilai"));
                listMovie.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listMovie;
    }
}
