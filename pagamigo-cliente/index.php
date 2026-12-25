<!DOCTYPE html>
<html lang="pt-br">

<head>
    <meta charset="utf-8">
    <!-- Latest compiled and minified CSS -->
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <title>Página Inicial</title>
</head>

<body>
        <div class="container">
          <div class="jumbotron">
            <div class="row">
                <h2 style="margin: center">Pagamigo</h2>
            </div>
          </div>
            </br>


            <div class="row">
                <p>
                    <a href="adicionar.php" class="btn btn-success">Abrir Conta</a>
                    <a href="adicionar.php" class="btn btn-warning">Depositar Conta</a>
                    <a href="consultar.php" class="btn btn-primary">Consultar Conta</a>
                    <a href="pagamento.php" class="btn btn-danger">Efectuar Pagamento</a>
                </p>
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th scope="col">Código</th>
                            <th scope="col">Banco</th>
                            <th scope="col">Número de conta</th>
                            <th scope="col">Titular</th>
                            <th scope="col">Valor</th>
                            <th scope="col">Acção</th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php


                        // put your code here
                        require_once 'JaxWsSoapCliente.php';
                        $cliente=new JaxWsSoapCliente("http://localhost:8080/WSPagamigo/WSPagamigo?wsdl");
                        $arrayDados = array('$cliente->listar' => "nome", );//$cliente->listar(array("x"));
                        //print_r($recebe);

                        /*include 'banco.php';
                        $pdo = Banco::conectar();
                        $sql = 'SELECT * FROM pagamento p, conta c WHERE p.codigo_conta = c.codigo_conta ORDER BY codigo_pagamento DESC';

                        foreach($pdo->query($sql)as $row)
                        {
                            echo '<tr>';
                                  echo '<th scope="row">'. $row['codigo_pagamento'] . '</th>';
                            echo '<td>'. $row['banco'] . '</td>';
                            echo '<td>'. $row['numero_conta'] . '</td>';
                            echo '<td>'. $row['titular'] . '</td>';
                            echo '<td>'. $row['valor'] . '</td>';
                            echo '<td width=250>';
                            echo '<a class="btn btn-danger" href="eliminar.php?id='.$row['codigo_pagamento'].'">Excluir</a>';
                            echo '</td>';
                            echo '</tr>';
                        }
                        Banco::desconectar();*/
                        ?>
                    </tbody>
                </table>
            </div>

        </div>
    <script src="https://code.jquery.com/jquery-3.3.1.js" integrity="sha256-2Kok7MbOyxpgUVvAk/HJ2jigOSYS2auK4Pfzbm7uH60=" crossorigin="anonymous"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.14.3/umd/popper.min.js" integrity="sha384-ZMP7rVo3mIykV+2+9J3UJ46jBk0WLaUAdn689aCwoqbBJiSnjAK/l8WvCWPIPm49" crossorigin="anonymous"></script>
    <!-- Latest compiled and minified JavaScript -->
    <script src="assets/js/bootstrap.min.js"></script>
</body>

</html>
