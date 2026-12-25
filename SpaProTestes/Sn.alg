
procedimento SomaN(inteiro n,inteiro v[])
	inteiro soma<-0,i
	
	para i de 0 ate n-1 aumentando 1
		soma<-soma+v[i]
	fimpara
	
fimprocedimento




inicio
	inteiro soma<-0,i
	inteiro q
	escreva "digite a quantidade:\n"
	leia q
	inteiro v[q],r

	para i de 0 ate q-1 aumentando 1
		escreva i,"valor:1\n"
		leia v[i]
	fimpara

    /*
    para i de 0 ate q-1 aumentando 1
		soma<-soma+v[i]
    fimpara

    escreva soma
	*/ 
//	r<- SomaN(q,v)
fimalgoritmo