import model.Carro;

Enfileiravel filaCarros = new FilaEstatica(20);

Carro apagaCarro(Sring placa){
    Enfileiravel filaAux = new FilaEstatica(20);
    Carro carroRemovido = null;
    while(!filaCarros.estaVazia()){
        Carro atual = filaCarros.desenfileirar();
        if(atual.getPlaca().equals(placa) && carroRemovido == null){
            carroRemovido = atual;
        } else {
            filaAux.efileirar(atual)
        }
    }
    while(!filaAux.estaVazia()){
        filaCarros.enfileirar(filaAux.desinfileirar());
    }
    quantidade--;
    return carroRemovido;
}

// dinamica
Carro apagaCarro(String placa){
    Enfileiravel<Carros> filaAux = new FilaDinamica(20)
    Carro carroRemovido = null;
    while(!filaCarros.estaVazia()){
        <Carro> atual = filaCarros.desenfileirarInicio()
        if(atual.getPlaca().equals(placa) && carroRemovido == null){
            carroRemovido = atual;
        } else {
            filaAux.enfileirar(atual)
        }

    }
    while(!filaAux.estaVazia()){
        filaCarros.enfileirar(filaAux.desinfileirar())
    }
    return carroRemovido;
}

// estatica
Carro[] getCarrosPorModelo(String modelo){
    Enfileiravel filaAux = new FilaDinamica(20);

    Carro[] carrosFinded = new Carro[20]
    int contador = 0
    while(!filaCarros.estaVazia()){
        Carro atual = filaCarros.desenfileirar()
        if(atual.getModelo().equals(modelo)){
            carrosFinded[contador] = atual
            contador++
        }
        filaAux.enfileirar(atual);
    }
    while(!filaAux.estaVazia()) {
        filaCarros.enfileirar(filaAux.desinfileirar());
    }
    Carro[] resultado = new Carro[contador]
    for(int i = 0; i < contador; i++){
        resultado[i] = tempArray[i]
    }
    return resultado

}

// dinamica
Carro[] getCarrosPorModelo(String modelo){
    Enfileiravel<Carro> filaAux = new FilaDinamica<>()
    Carro[] carrosFinded = new Carro[20];
    int contador = 0;

    while(!filaCarros.estaVazia()){
        Carro atual = filaCarros.desinfileirar();

        if(atual.getModelo().equals(modelo)){
            carrosFinded[contador] = atual;
            contador++
        }
        filaAux.enfileirar(atual)
    }
    while(!filaAux.estaVazia()){
        filaCarros.enfileirar(filaAux.desinfileirar())
    }

    Carro[] resultado = new Carro[contador]
    for(int i = 0; i < contador; i++){
        resultado[i] = carrosFinded[i]
    }

    return resultado
}





