<%-- 
    Document   : Utente
    Created on : 31/05/2024, 11:39:17
    Author     : Carlos Augusto Neto
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        
         <h1>Fornecedores</h1>
        <div class="d-flex">
            <div class="card col-sm-3">
                <div class="card-body" >
                    <form action="Controller?menu=Fornecedor" method="POST">
                        <div class="form-group">
                            <label>Nome</label>
                            <input type="text" name="txtNome" class="form-control" value="${edit.getNome()}">
                        </div>
                        <div class="form-group">
                            <label>E-mail</label>
                            <input type="text" name="txtEmail" class="form-control" value="${edit.getEmail()}">
                        </div>
                        <div class="form-group">
                            <label>Telefone</label>
                            <input type="text" name="txtTelefone" class="form-control" value="${edit.getTelefone()}">
                        </div>
                        <div class="form-group">
                            <label>Endereço</label>
                            <input type="text" name="txtEndereco" class="form-control" value="${edit.getEndereco()}">
                        </div>
                        <input type="submit" name="accao" value="Adicionar" class="btn btn-info" style="margin-top: 10px;">
                        <input type="submit" name="accao" value="Actualizar" class="btn btn-success" style="margin-top: 10px;">
                    </form>
                </div>
            </div>

            <div class="col-sm-9 ms-3">
                <table class="table table-hover">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nome</th>
                            <th>E-mail</th>
                            <th>Telefone</th>
                            <th>Endereço</th>
                            <th>Acções</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="dado" items="${dados}">
                        <tr>
                            <c:forEach var="valor" items="dado">
                            <td>${dado.getId_fornecedor()}</td>
                            <td>${dado.getNome()}</td>
                            <td>${dado.getEmail()}</td>
                            <td>${dado.getTelefone()}</td>
                            <td>${dado.getEndereco()}</td>
                            <td >
                                <a class="btn btn-warning" href="Controller?menu=Fornecedor&accao=Editar&id=${dado.getId_fornecedor()}">Editar</a>
                                <a class="btn btn-danger" href="Controller?menu=Fornecedor&accao=Eliminar&id=${dado.getId_fornecedor()}">Eliminar</a>
                            </td>
                            </c:forEach>
                        </tr>  
                    </c:forEach>
                    </tbody>
                </table>

            </div>
        </div>
        
    </body>
</html>
