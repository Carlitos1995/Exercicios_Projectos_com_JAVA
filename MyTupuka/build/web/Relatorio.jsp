<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="sql" uri="http://java.sun.com/jsp/jstl/sql"%>

<%-- 
    Document   : Relatorio
    Created on : 5/mai/2023, 22:09:55
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-KK94CHFLLe+nY2dmCWGMq91rCGa5gtU4mk92HdvYe+M/SXH301p5ILy+dN9+nJOZ" crossorigin="anonymous">
        <script src="https://code.jquery.com/jquery-3.3.1.slim.min.js" integrity="sha384-q8i/X+965DzO0rT7abK41JStQIAqVgRVzpbzo5smXKp4YfRvH+8abtTE1Pi6jizo" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/popper.js@1.14.7/dist/umd/popper.min.js" integrity="sha384-UO2eT0CpHqdSJQ6hJty5KVphtPhzWj9WO1clHTMGa3JDZwrnQq4sF86dIHNDz0W1" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/js/bootstrap.min.js" integrity="sha384-JjSmVgyd0p3pXB1rRibZUAYoIIy6OrQ6VrjIEaFf/nJGzIxFDsf4x0xIM+B07jRM" crossorigin="anonymous"></script>
        <script src="js/bootstrap.min.js"></script>
        <link rel="stylesheet" href="css/bootstrap.min.css"/>
         <!--PARA CARREGAR ICON DO MENU -->
         
         <link rel="stylesheet" href="fontawesome-free/css/all.min.css">
        
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Indicadores</h1>
        
        <div class="area_cards">
	<div class="row">

		<div class="col-sm-12 col-lg-4 col-md-6 col-sm-6 mb-4">
			<div class="card card-stats">
				<div class="card-body ">
					<div class="row">
						<div class="col-5 col-md-4">
							<div class="icone-card text-center text-info">
								<i class="fas fa-user"></i>
							</div>
						</div>
						<div class="col-7 col-md-8">
							<div class="numbers">
								<p class="titulo-card">Total de Clientes</p>
								<p class="subtitulo-card"> 9   <p>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer rodape-card">
						Total de Clientes Cadastrados

					</div>
				</div>
			</div>


			<div class="col-lg-4 col-md-6 col-sm-6 mb-4">
			<div class="card card-stats">
				<div class="card-body ">
					<div class="row">
						<div class="col-5 col-md-4">
							<div class="icone-card text-center     ">
								<i class="fas fa-user"></i>
							</div>
						</div>
						<div class="col-7 col-md-8">
							<div class="numbers">
								<p class="titulo-card">Total de Fornecedores</p>
								<p class="subtitulo-card    "> 67  <p>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer rodape-card">
						Total de Fornecedores Cadastrados

					</div>
				</div>
			</div>


			<div class="col-lg-4 col-md-6 col-sm-6 mb-4">
			<div class="card card-stats">
				<div class="card-body ">
					<div class="row">
						<div class="col-5 col-md-4">
							<div class="icone-card text-center text-info">
								<i class="fas fa-notes-medical"></i>
							</div>
						</div>
						<div class="col-7 col-md-8">
							<div class="numbers">
								<p class="titulo-card">Total de Produtos</p>
								<p class="subtitulo-card"> 45 <p>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer rodape-card">
						Total de Produtos Cadastrados

					</div>
				</div>
			</div>




			<div class="col-lg-4 col-md-6 col-sm-6 mb-4 card-adm">
			<div class="card card-stats">
				<div class="card-body ">
					<div class="row">
						<div class="col-5 col-md-4">
							<div class="icone-card text-center icon-warning">
								<i class="fas fa-user"></i>
							</div>
						</div>
						<div class="col-7 col-md-8">
							<div class="numbers">
								<p class="titulo-card">Total de Pedidos</p>
								<p class="subtitulo-card"> 2<p>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer rodape-card">
						Total de Pedidos Efectuados

					</div>
				</div>
			</div>





			<div class="col-lg-4 col-md-6 col-sm-6 mb-4 card-adm">
			<div class="card card-stats">
				<div class="card-body ">
					<div class="row">
						<div class="col-5 col-md-4">
							<div class="icone-card text-center text-danger">
								<i class="fas fa-money-check-alt"></i>
							</div>
						</div>
						<div class="col-7 col-md-8">
							<div class="numbers">
								<p class="titulo-card">Total de Encomedas</p>
								<p class="subtitulo-card"><span class="text-danger">  67</span><p>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer rodape-card">
						Total de Encomendas no Mês

					</div>
				</div>
			</div>




			<div class="col-lg-4 col-md-6 col-sm-6 mb-4 card-adm">
			<div class="card card-stats">
				<div class="card-body ">
					<div class="row">
						<div class="col-5 col-md-4">
							<div class="icone-card text-center text-warning">
								<i class="fas fa-money-check-alt"></i>
							</div>
						</div>
						<div class="col-7 col-md-8">
							<div class="numbers">
								<p class="titulo-card">Valor total</p>
								<p class="subtitulo-card">8000  KWZ<p>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer rodape-card">
						Das vendas Realizadas

					</div>
				</div>
			</div>




		</div>
	</div>
        
        
    </body>
</html>
