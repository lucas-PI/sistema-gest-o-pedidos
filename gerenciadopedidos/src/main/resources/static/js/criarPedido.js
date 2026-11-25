const buscarProduto = document.querySelector("#buscarProduto");
const quantidade = document.querySelector("#quantidade");
let itemEncontrado = null;


let itensTransferencia = [];

buscarProduto.addEventListener("input", async () =>{
    const id = buscarProduto.value;
    if(id.trim()===""){
        itemEncontrado = null;
        return;
    }

    const url =`http://localhost:8080/products/${id}`

    const result = await fetch(url,{
        method:"GET"
    });

    if(!result.ok){
        itemEncontrado = null;
        console.log("Produto não encontrado");
        return
    }
     itemEncontrado = await result.json();
        console.log(itemEncontrado)
});

function criaDTOProd(product,quant){

    if(!product){
        console.log("informe o id ou um id correto")
        return;
    }

    if(!Number.isInteger(quant) || quant <= 0){
        console.log("informe uma quantidade válida");
        return;
    }

    let item = {
        idProduct : product.id,
        nameProduct : product.name,
        quant : quant.value
    }

    itensTransferencia.push(item);
    console.log(item);
}

const buttonAdicionarItem = document.querySelector("#botao-adicionar-item");

buttonAdicionarItem.addEventListener("click", () =>{

    const quant = Number(quantidade.value);
    criaDTOProd(itemEncontrado,quant)
})

const listaItens = document.querySelector(".lista-itens")

function carregarItensPedido(){

    if(itensTransferencia.length === 0){
        listaItens.innerHTML = `<h3>Nenhum item</h3>`
    }
}

carregarItensPedido()