
package controller;

import java.util.List;
import javax.swing.JOptionPane;
import model.Movie;
import model.MovieDAO;
import view.MovieView;

public class MovieController {
    private MovieView view;
    private MovieDAO dao;
    
    public MovieController(MovieView view){
        this.view = view;
        this.dao = new MovieDAO();
        
        loadTableData();
        
        view.btnTambah.addActionListener(e -> {
            try {
                Movie m = new Movie();
                m.setJudul(view.txtJudul.getText());
                m.setAlur(Double.parseDouble(view.txtAlur.getText()));
                m.setPenokohan(Double.parseDouble(view.txtPenokohan.getText()));
                m.setAkting(Double.parseDouble(view.txtAkting.getText()));
                
                double rating = (m.getAlur() + m.getPenokohan() + m.getAkting()) / 3.0;
                m.setNilai(rating);
                
                dao.insert(m);
                JOptionPane.showMessageDialog(view, "Data Film Berhasil Ditambahkan");
                loadTableData();
                clearForm();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Input nilai harus berupa angka!");
            }
        });
        
        view.tabelMovie.addMouseListener(new java.awt.event.MouseAdapter(){
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt){
                int baris = view.tabelMovie.getSelectedRow();
                view.txtJudul.setText(view.tabelMovie.getValueAt(baris, 0).toString());
                view.txtAlur.setText(view.tabelMovie.getValueAt(baris, 1).toString());
                view.txtPenokohan.setText(view.tabelMovie.getValueAt(baris, 2).toString());
                view.txtAkting.setText(view.tabelMovie.getValueAt(baris, 3).toString());
                view.txtJudul.setEditable(false);
                
            }
        });
        
        view.btnUpdate.addActionListener(e -> {
            try {
                Movie m = new Movie();
                m.setJudul(view.txtJudul.getText());
                m.setAlur(Double.parseDouble(view.txtAlur.getText()));
                m.setPenokohan(Double.parseDouble(view.txtPenokohan.getText()));
                m.setAkting(Double.parseDouble(view.txtAkting.getText()));
                
                double rating = (m.getAlur()+m.getPenokohan()+m.getAkting())/3.0;
                m.setNilai(rating);
                
                dao.update(m);
                JOptionPane.showMessageDialog(view, "Data Film Diupdate");
                loadTableData();
                clearForm();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Pilih Data Dahulu / Input Salah");
                
            }
        });
        
        view.btnDelete.addActionListener(e -> {
            String judul = view.txtJudul.getText();
            if (!judul.isEmpty()){
                dao.delete(judul);
                JOptionPane.showMessageDialog(view, "Data Film Dihapus");
                loadTableData();
                clearForm();
            } else{
                JOptionPane.showMessageDialog(view, "Pilih data yang dihapus!");
            }
        });
        
        view.btnClear.addActionListener(e -> clearForm());
    }
    
    private void loadTableData (){
        view.tableModel.setRowCount(0);
        List<Movie> list = dao.getAll();
        for (Movie m: list){
            view.tableModel.addRow(new Object[]{
                m.getJudul(), m.getAlur(), m.getPenokohan(), m.getAkting(), m.getNilai()
            });
        }
    }
    
    private void clearForm(){
        view.txtJudul.setText("");
        view.txtAkting.setText("");
        view.txtPenokohan.setText("");
        view.txtAlur.setText("");
        view.txtJudul.setEditable(true);
    }
}
