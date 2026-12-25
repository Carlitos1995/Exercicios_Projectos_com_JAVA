<!DOCTYPE html>
<!--
To change this license header, choose License Headers in Project Properties.
To change this template file, choose Tools | Templates
and open the template in the editor.
-->
<html>
    <head>
        <meta charset="UTF-8">
        <title></title>
    </head>
    <body>
        <?php
        // put your code here
        require_once 'JaxWsSoapCliente.php';
        $cliente=new JaxWsSoapCliente("http://localhost:8080/SalarioWebservice/SalarioWebservice?wsdl");
        
        $resultado=$cliente->getSalario(array('horas'=>5));
         print $resultado;
        ?>
    </body>
</html>
