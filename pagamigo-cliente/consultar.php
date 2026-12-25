<!DOCTYPE html>
<html lang="pt-br">

<head>
    <meta charset="utf-8">
    <!-- Latest compiled and minified CSS -->
  <link rel="stylesheet" href="assets/css/bootstrap.min.css">
  <title>Adicionar Contato</title>
</head>

<body>
    <h1> Consultar </h1>
    <form method="POST" action="consultar.php">
        Pesquisar: <input type="text" name="dado" placeholder="Pesquisa por nome">
        <input type="submit" name="pesquisar" value="Enviar">    
        <a href="index.php">Voltar</a>
    </form>
    
    <table class="table table-striped">
                    <thead>
                        <tr>
                            <th scope="col">Id</th>
                            <th scope="col">Nome</th>
                            <th scope="col">Genero</th>
                            <th scope="col">NºDiscente</th>
                            <th scope="col">Telefone</th>
                            <th scope="col">Email</th>
                            <th scope="col">Pin</th>
                            <th scope="col">Ação</th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php
                        include 'banco.php';
                        $pdo = Banco::conectar();
                        
                        if(isset($_POST['pesquisar'])){
                            $pesquisar = $_POST['dado'];
                            $sql = "SELECT * FROM discente WHERE nome LIKE '%$pesquisar%' LIMIT 5";
                            
                            foreach($pdo->query($sql)as $row)
                            {
                                echo '<tr>';
                                echo '<th scope="row">'. $row['id_discente'] . '</th>';
                                echo '<td>'. $row['nome'] . '</td>';
                                echo '<td>'. $row['genero'] . '</td>';
                                echo '<td>'. $row['numero_discente'] . '</td>';
                                echo '<td>'. $row['telefone'] . '</td>';
                                echo '<td>'. $row['email'] . '</td>';
                                echo '<td>'. $row['pin'] . '</td>';
                                echo '<td width=250>';
                                echo '<a class="btn btn-primary" href="listar.php?id='.$row['id_discente'].'">Info</a>';
                                echo ' ';
                                echo '<a class="btn btn-warning" href="actualizar.php?id='.$row['id_discente'].'">Atualizar</a>';
                                echo ' ';
                                echo '<a class="btn btn-danger" href="eliminar.php?id='.$row['id_discente'].'">Excluir</a>';
                                echo '</td>';
                                echo '</tr>';
                            }        
                        }
                        
                        Banco::desconectar();
                        ?>
                    </tbody>
                </table>

</body>

</html>

<?php
    
?>
