/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Model.*;
import java.io.IOException;
import java.io.PrintWriter;
import static java.lang.Double.parseDouble;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import sun.misc.FloatingDecimal;

/**
 *
 * @author HP
 */
public class Controller extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    //VARIÁVEIS GLOBAL
    Cliente cl = new Cliente();
    ClienteBD bd = new ClienteBD();
    Fornecedor f = new Fornecedor();
    Produto p = new Produto();
    ProdutoBD bdp = new ProdutoBD();
    FornecedorBD bdf = new FornecedorBD();
    int id;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String menu = request.getParameter("menu");
            String accao = request.getParameter("accao");
            switch (menu) {
                case "Principal":
                    request.getRequestDispatcher("Principal.jsp").forward(request, response);
                    break;
                case "Sidebars":
                    request.getRequestDispatcher("Sidebars.jsp").forward(request, response);
                    break;
                case "Produto":
                    switch (accao) {
                        case "Listar":
                            try {
                                
                            } catch (NumberFormatException e) {
                                System.out.println(e.getCause());
                            }
                            List lista = bdp.listarProduto();
                            List fornecedores = bdf.listar();
                            request.setAttribute("dados_prod", lista);
                            request.setAttribute("fornec", fornecedores);
                            break;
                        case "Adicionar":
                            String descricao = request.getParameter("txtDescricao");
                            NumberFormat nf = NumberFormat.getNumberInstance();
                            double preco = nf.parse(request.getParameter("txtPreco")).doubleValue();
                            int qtd = Integer.parseInt(request.getParameter("txtQtd"));
                            String estado = request.getParameter("txtEstado");
                            String fornecedor = request.getParameter("txtFornecedor");
                            String barra = request.getParameter("txtCodigo_barra");
                            p.setCodigo_barra(barra);
                            p.setDescricao(descricao);
                            p.setPreco(preco);
                            p.setQtd(qtd);
                            p.setEstado(estado);
                            p.setFornecedor(fornecedor);
                            bdp.adicionarProduto(p);
                            request.getRequestDispatcher("Controller?menu=Produto&accao=Listar").forward(request, response);
                            break;
                        case "Editar":
                            id=Integer.parseInt(request.getParameter("id"));
                            Produto pro = bdp.listarId(id);
                            request.setAttribute("edit", pro);
                            request.getRequestDispatcher("Controller?menu=Produto&accao=Listar").forward(request, response);
                            break;
                        case "Actualizar":
                            String descricao2 = request.getParameter("txtDescricao");
                            NumberFormat nf2 = NumberFormat.getNumberInstance();
                            double preco2 = nf2.parse(request.getParameter("txtPreco")).doubleValue();
                            int qtd2 = Integer.parseInt(request.getParameter("txtQtd"));
                            String estado2 = request.getParameter("txtEstado");
                            String fornecedor2 = request.getParameter("txtFornecedor");
                            String barra2 = request.getParameter("txtCodigo_barra");
                            p.setCodigo_barra(barra2);
                            p.setDescricao(descricao2);
                            p.setPreco(preco2);
                            p.setQtd(qtd2);
                            p.setEstado(estado2);
                            p.setFornecedor(fornecedor2);
                            bdp.actualizarProduto(p);
                            request.getRequestDispatcher("Controller?menu=Produto&accao=Listar").forward(request, response);
                            break;
                        case "Eliminar":
                            id=Integer.parseInt(request.getParameter("id"));
                            bdp.eliminarProduto(id);
                            request.getRequestDispatcher("Controller?menu=Produto&accao=Listar").forward(request, response);
                            break;
                        default:
                            throw new AssertionError();
                            
                    }
                    request.getRequestDispatcher("Produto.jsp").forward(request, response);
                    break;
                case "Venda":
                    request.getRequestDispatcher("Venda.jsp").forward(request, response);
                    break;
                case "Fornecedor":
                    switch (accao) {
                        case "Listar":
                            try {
                                
                            } catch (NumberFormatException e) {
                                System.out.println(e.getCause());
                            }
                            List lista = bdf.listar();
                            request.setAttribute("dados", lista);
                            break;
                        case "Adicionar":
                            String nome = request.getParameter("txtNome");
                            String email = request.getParameter("txtEmail");
                            int telefone = Integer.parseInt(request.getParameter("txtTelefone"));
                            String endereco = request.getParameter("txtEndereco");
                            f.setNome(nome);
                            f.setEmail(email);
                            f.setTelefone(telefone);
                            f.setEndereco(endereco);
                            bdf.adicionar(f);
                            request.getRequestDispatcher("Controller?menu=Fornecedor&accao=Listar").forward(request, response);
                            break;
                        case "Editar":
                            id=Integer.parseInt(request.getParameter("id"));
                            Fornecedor fn = bdf.listarId(id);
                            request.setAttribute("edit", fn);
                            request.getRequestDispatcher("Controller?menu=Fornecedor&accao=Listar").forward(request, response);
                            break;
                        case "Actualizar":
                            String nome2 = request.getParameter("txtNome");
                            String email2 = request.getParameter("txtEmail");
                            int telefone2 = Integer.parseInt(request.getParameter("txtTelefone"));
                            String endereco2 = request.getParameter("txtEndereco");
                            f.setNome(nome2);
                            f.setEmail(email2);
                            f.setTelefone(telefone2);
                            f.setEndereco(endereco2);
                            f.setId_fornecedor(id);
                            bdf.actualizar(f);
                            request.getRequestDispatcher("Controller?menu=Fornecedor&accao=Listar").forward(request, response);
                            break;
                        case "Eliminar":
                            id=Integer.parseInt(request.getParameter("id"));
                            bdf.eliminar(id);
                            request.getRequestDispatcher("Controller?menu=Fornecedor&accao=Listar").forward(request, response);
                            break;
                        default:
                            throw new AssertionError();
                            
                    }
                    request.getRequestDispatcher("Fornecedor.jsp").forward(request, response);
                    break;
                case "Cliente":
                    switch (accao) {
                        case "listarTotalC":
                            try {
                                
                            } catch (NumberFormatException e) {
                                System.out.println(e.getCause());
                            }
                            List listaT = bd.listarTotalC();
                            request.setAttribute("dados", listaT);
                            break;
                         case "Listar":
                            try {
                                
                            } catch (NumberFormatException e) {
                                System.out.println(e.getCause());
                            }
                            List lista = bd.listar();
                            request.setAttribute("dados", lista);
                            break;
                        case "Adicionar":
                            String nome = request.getParameter("txtNome");
                            String email = request.getParameter("txtEmail");
                            String pass = request.getParameter("txtPassword");
                            int telefone = Integer.parseInt(request.getParameter("txtTelefone"));
                            String endereco = request.getParameter("txtEndereco");
                            cl.setNome(nome);
                            cl.setEmail(email);
                            cl.setPassword(pass);
                            cl.setTelefone(telefone);
                            cl.setEndereco(endereco);
                            bd.adicionar(cl);
                            request.getRequestDispatcher("Controller?menu=Cliente&accao=Listar").forward(request, response);
                            break;
                        case "Editar":
                            id=Integer.parseInt(request.getParameter("id"));
                            Cliente cli = bd.listarId(id);
                            request.setAttribute("edit", cli);
                            request.getRequestDispatcher("Controller?menu=Cliente&accao=Listar").forward(request, response);
                            break;
                        case "Actualizar":
                            String nome2 = request.getParameter("txtNome");
                            String email2 = request.getParameter("txtEmail");
                            String pass2 = request.getParameter("txtPassword");
                            int telefone2 = Integer.parseInt(request.getParameter("txtTelefone"));
                            //int endereco2 = Integer.parseInt(request.getParameter("txtEndereco"));
                            String endereco2 = request.getParameter("txtEndereco");
                            cl.setNome(nome2);
                            cl.setEmail(email2);
                            cl.setPassword(pass2);
                            cl.setTelefone(telefone2);
                            cl.setEndereco(endereco2);
                            cl.setId_cliente(id);
                            bd.actualizar(cl);
                            request.getRequestDispatcher("Controller?menu=Cliente&accao=Listar").forward(request, response);
                            break;
                        case "Eliminar":
                            id=Integer.parseInt(request.getParameter("id"));
                            bd.eliminar(id);
                            request.getRequestDispatcher("Controller?menu=Cliente&accao=Listar").forward(request, response);
                            break;
                        default:
                            throw new AssertionError();
                            
                    }
                    request.getRequestDispatcher("Cliente.jsp").forward(request, response);
                    break;
                case "Relatorio":
                    switch (menu) {
                        case "Listar":
                             
                            break;
                        case "imprimir":
                            
                            break;
                        case "eliminar":
                            
                            break;
                    }
                    request.getRequestDispatcher("Relatorio.jsp").forward(request, response);
                    break;
                case "Perfil":
                    switch (menu) {
                        case "Listar":
                            
                            break;
                        case "Adicionar":
                            
                            break;
                        case "editar":
                            
                            break;
                        case "eliminar":
                            
                            break;
                    }
                    request.getRequestDispatcher("Perfil.jsp").forward(request, response);
                    break;
                default:
                    throw new AssertionError();
            }
        } catch (ParseException ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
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

}
