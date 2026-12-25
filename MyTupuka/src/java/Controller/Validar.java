/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Model.Cliente;
import Model.ClienteBD;
import Model.Endereco;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author HP
 */

public class Validar extends HttpServlet {

    ClienteBD bd= new ClienteBD();
    Cliente cliente = new Cliente();
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accao = request.getParameter("accao");
        String password=null ;
        if(accao.equalsIgnoreCase("entrar")){
            String email = request.getParameter("txtuser");
            password = request.getParameter("txtpassword");
            try{
                 
            }catch(NumberFormatException e){
                System.out.println(e.getCause());
            }
            
           cliente = bd.validar(email, password);
            if(cliente.getNome() != null){
                request.setAttribute("cliente", cliente);
                request.getRequestDispatcher("Controller?menu=Sidebars").forward(request, response);
            }else{
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        }
        else{
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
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
 
}
