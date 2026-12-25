<?php

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 * Description of JaxWsSoapCliente
 *
 * @author Pastorado de Bereia
 */
class JaxWsSoapCliente extends SoapClient{
    //put your code here
    public function __call($function_name, $arguments) {
        $response=parent::__call($function_name, $arguments);
        return $response->return;
    }
}
