// package controller.Employe;

// import dao.BusDAO;
// import model.Bus;
// import views.Employe.BusEmployeView;

// import javax.swing.*;
// import java.util.List;

// public class BusEmployeController {
//     private BusEmployeView view;
//     private BusDAO dao;

//     public BusEmployeController(BusEmployeView view) {
//         this.view = view;
//         try {
//             dao = new BusDAO();
//             refreshTable();
//         } catch (Exception e) {
//             JOptionPane.showMessageDialog(view, "Erreur DAO : " + e.getMessage());
//         }
//     }

//     private void refreshTable() {
//         try {
//             List<Bus> busList = dao.getAll();
//             view.setBus(busList);
//         } catch (Exception e) {
//             JOptionPane.showMessageDialog(view, "Erreur chargement bus : " + e.getMessage());
//         }
//     }
// }
