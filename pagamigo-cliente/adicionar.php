<!DOCTYPE html>
<html lang="pt-br">

<head>
    <meta charset="utf-8">
    <!-- Latest compiled and minified CSS -->
  <link rel="stylesheet" href="assets/css/bootstrap.min.css">
  <title>Abrir Conta</title>
</head>

<body>
    <div class="container">
        <div clas="span10 offset1">
          <div class="card">
            <div class="card-header">
                <h3 class="well"> Nova Conta </h3>
            </div>
            <div class="card-body">
            <form class="form-horizontal" action="adicionar.php" method="post">

                <div class="control-group <?php echo !empty($bancoErro)?'error ': '';?>">
                    <label class="control-label">Banco</label>
                    <div class="controls">
                        <select name="banco" value="<?php echo !empty($banco)?$banco: '';?>" required="">
                            <option value="nulo">Selecciona o banco</option>
                            <option value="BAI">BAI</option>
                            <option value="BIC">BIC</option>
                            <option value="BFA">BFA</option>
                            <option value="BPC">BPC</option>
                            <option value="B. SOL">B. SOL</option>
                            <option value="B. ATLÂNTICO">B. ATLÂNTICO</option>
                        </select>
                        <?php if(!empty($bancoErro)): ?>
                        <span class="help-inline"><?php echo $bancoErro;?></span>
                        <?php endif;?>
                    </div>
                </div>

                <div class="control-group <?php echo !empty($titularErro)?'error ' : '';?>">
                    <label class="control-label">Nome Titular</label>
                    <div class="controls">
                        <input size="50" class="form-control" name="titular" type="text" placeholder="titular" required="" value="<?php echo !empty($titular)?$titular: '';?>">
                        <?php if(!empty($titularErro)): ?>
                            <span class="help-inline"><?php echo $titularErro;?></span>
                            <?php endif;?>
                    </div>
                </div>

               
                <div class="control-group <?php echo !empty($saldoErro)?'error ': '';?>">
                    <label class="control-label">Saldo</label>
                    <div class="controls">
                        <input size="35" class="form-control" name="saldo" type="text" placeholder="saldo" required="" value="<?php echo !empty($saldo)?$saldo: '';?>">
                        <?php if(!empty($emailErro)): ?>
                            <span class="help-inline"><?php echo $saldoErro;?></span>
                            <?php endif;?>
                    </div>
                </div>

                
                <div class="form-actions">
                    <br/>

                    <button type="submit" class="btn btn-success">Adicionar</button>
                    <a href="index.php" type="btn" class="btn btn-default">Voltar</a>

                </div>
            </form>
          </div>
        </div>
        </div>
    </div>
    </div>
    <script src="https://code.jquery.com/jquery-3.3.1.js" integrity="sha256-2Kok7MbOyxpgUVvAk/HJ2jigOSYS2auK4Pfzbm7uH60=" crossorigin="anonymous"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.14.3/umd/popper.min.js" integrity="sha384-ZMP7rVo3mIykV+2+9J3UJ46jBk0WLaUAdn689aCwoqbBJiSnjAK/l8WvCWPIPm49" crossorigin="anonymous"></script>
    <!-- Latest compiled and minified JavaScript -->
    <script src="assets/js/bootstrap.min.js"></script>
</body>

</html>

<?php
    require 'banco.php';

    if(!empty($_POST))
    {
        //Acompanha os erros de validação
        $titularErro = null;
        $saldoErro = null;

        $titular = $_POST['titular'];
        $banco = $_POST['banco'];
        $numero_conta = "0000111101";
        $saldo = $_POST['saldo'];

        //Validaçao dos campos:
        $validacao = true;
        if(empty($titular))
        {
            $titularErro = 'Por favor digite o seu titular!';
            $validacao = false;
        }
        
    
        if(empty($banco))
        {
            $bancoErro = 'Por favor escolha o banco!';
            $validacao = false;
        }

        if(empty($saldo))
        {
            $saldoErro = 'Por favor informe o saldo a depositar!';
            $validacao = false;
        }



        //Inserindo no bancoo:
        if($validacao)
        {
            $pdo = banco::conectar();
            //$pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
            /*$sql = "INSERT INTO discente (titular, genero, numero_discente, banco, saldo, email, pin) VALUES(?,?,?,?,?)";
            $q = $pdo->prepare($sql);
            $q->execute(array($titular, $sexo, $numero_discente, $banco, $saldo, $email, $pin));*/

            $Db=$pdo->prepare("insert into conta values(:codigo_conta , :banco, :titular, :numero_conta, :saldo)");
            $Db->bindParam(":codigo_conta",$codigo_conta,\PDO::PARAM_INT);
            $Db->bindParam(":banco",$banco,\PDO::PARAM_STR);
            $Db->bindParam(":titular",$titular,\PDO::PARAM_STR);
            $Db->bindParam(":numero_conta",$numero_conta,\PDO::PARAM_STR);
            $Db->bindParam(":saldo",$saldo,\PDO::PARAM_STR);
            $Db->execute();
            banco::desconectar();
            header("location: index.php");
        }
    }
?>
