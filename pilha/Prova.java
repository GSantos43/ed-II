// estatica

import model.Carro;

Empilhavel pilhaCarros = new PilhaEstatica(20);

Carro getCarroPorPlaca(String placa){
    Empilhavel pilhaAux = new PilhaEstatica(20)
    Carro carroFinded = null;
    while(!pilhaCarros.estaVazia()){
        Carro atual = pilhaCarros.desempilhar();
        if(atual.getPlaca().equals(placa) && carroFinded == null){
            carroFinded = atual;
        }
        pilhaAux.empilhar(atual)
    }
    while(!pilhaAux.estaVazia()){
        pilhaCarros.empilhar(pilhaAux.desempilhar())
    }
    return carroFinded

}

//dinamica
Carro getCarroPorPlaca(String placa){
    Empilhavel<Carro> pilhaAux = new PilhaDinamica<>();
    Carro carroFinded = null
    while(!pilhaCarros.estaVazia()){
        Carro atual = pilhaCarros.desempilhar();
        if(atual.getPlaca().equals(placa)){
            carroFinded = atual
        }
        pilhaAux.empilhar(atual)
    }
    while(!pilhaAux.estaVazia()){
        pilhaCarros.empilhar(pilhaAux.desempilhar())
    }
    return carroFinded;
}

// estatica
void apagaCarrosPorProprietario(String proprietario){
    Empilhavel pilhaAux = new Empilhavel(20)

    while(!pilhaCarros.estaVazia()){
        Carro atual = pilhaCarros.desempilhar()
        if(!atual.getNomeProprietario().equals(proprietario)){
            pilhaAux.empilhar(atual);
        }
    }
    while(!pilhaAux.estaVazia()){
        pilhaCarros.empilhar(pilhaAux.desempilhar())
    }

}
