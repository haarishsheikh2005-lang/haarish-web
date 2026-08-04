
package controler;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Client_model;
import service.Client_service;

/**
 *
 * @author haari
 */
@WebServlet(name = "Client_controler", urlPatterns = {"/Client_controler"})
public class Client_controler extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action=request.getParameter("action");
        switch (action) {
            case "insert" :
                insertClient(request,response);
                break;
            case "delete" :
                 deleteClient(request,response);
                 break;
            case "update":
                updateClient(request,response);
                break;
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
//model object
    private void insertClient(HttpServletRequest request, HttpServletResponse response) throws IOException {
         Client_model cm=new Client_model();
         cm.setName(request.getParameter("name"));
         cm.setEmail(request.getParameter("email"));
         cm.setPhone(request.getParameter("phone"));
         cm.setAddress(request.getParameter("address"));
         
//service object

Client_service cs=new Client_service();
String massege=cs.insertClient(cm);
response.sendRedirect("form.jsp?msg="+massege);
    }
    
    
    public ArrayList<Client_model>selectAll(){
    Client_service cs=new Client_service();
    return cs.selectAll();
    }
     public Client_model selectById(int id){
        Client_service cs=new Client_service();
        return cs.selectById(id);
    }

    private void deleteClient(HttpServletRequest request, HttpServletResponse response) throws IOException {
     Client_service cs=new Client_service();
     int id=Integer.parseInt(request.getParameter("id"));
     String massage=cs.deleteClient(id);
     
     response.sendRedirect("Show_client.jsp?msg="+massage);
    }

    private void updateClient(HttpServletRequest request, HttpServletResponse response) throws IOException {
      Client_model cm=new Client_model();
      cm.setId(Integer.parseInt(request.getParameter("id")));
      cm.setName(request.getParameter("name"));
      cm.setPhone(request.getParameter("phone"));
      cm.setEmail(request.getParameter("email"));
      cm.setAddress(request.getParameter("address"));
      
      
      Client_service cs=new Client_service();
      String massage=cs.updateClient(cm);
      
      response.sendRedirect("Show_client.jsp?msg="+massage);
      
      
    }
     
}
