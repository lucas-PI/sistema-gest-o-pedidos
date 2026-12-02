const buscarProduto = document.querySelector("#buscarProduto");
const quantidade = document.querySelector("#quantidade");
const btnExcluir = document.querySelector("#excluir-item");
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

function criaItemProd(product,quant){

    if(!product){
        console.log("informe o id ou um id correto")
        return;
    }

    if(!Number.isInteger(quant) || quant <= 0){
        console.log("informe uma quantidade válida");
        return;
    }

    const item = {
        idProduct : product.id,
        nameProduct : product.name,
        quant : quant
    }

    itensTransferencia.push(item);
    console.log(item);
}

const buttonAdicionarItem = document.querySelector("#botao-adicionar-item");

buttonAdicionarItem.addEventListener("click", () =>{

    const quant = Number(quantidade.value);
    criaItemProd(itemEncontrado,quant);
    carregarItensPedido();
})

const listaItens = document.querySelector(".lista-itens")

function carregarItensPedido(){

    if(itensTransferencia.length === 0){
        listaItens.innerHTML = ""
    }
    else{
        listaItens.innerHTML = "";
        let icont = 0;
        itensTransferencia.forEach((item) => {
        const cardItem = `<div class="resumo-itens-preview">
                                    <p>Nome: ${item.nameProduct}</p>
                                    <p>Quantidade: ${item.quant}</p>
                                    <p>Code: ${item.idProduct}</p>
                                    <div>
                                        <button class="excluir-item" data-id="${icont}" type="button"><svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="lucide lucide-trash preview-icon"><path d="M10 11v6"/><path d="M14 11v6"/><path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6"/><path d="M3 6h18"/><path d="M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"/></svg></button>
                                    </div>
                                </div>`;
            listaItens.innerHTML += cardItem;
            icont++;
        });
    }
}

document.addEventListener("click", (event) =>{
    const btn = event.target.closest(".excluir-item");
    if(btn){
        const position = btn.dataset.id;
            console.log(position);
            itensTransferencia.splice(Number(position),1);
            carregarItensPedido();
   }
})

const formPedido = document.querySelector("#form-pedido");

formPedido.addEventListener("submit",async (evento) =>{
    evento.preventDefault();
    const descricao = document.getElementById("descricao").value.trim();
    const observacao = document.getElementById("observacao").value.trim();

    const pedidoDTO = {
        description: descricao,
        observation: observacao,
        progressStatus: "PENDING",
        statusPriority :"HIGH",
        idUser : 1,
        orderItemPostRequestSet : itensTransferencia
    }

    const dados = await fetch("http://localhost:8080/orders", {method:"POST",
        headers: {
            "Content-Type": "application/json"
        },
    body: JSON.stringify(pedidoDTO)
    });

    const resposta = await dados.json();

    if(resposta.ok){
        window.location.href = "../dashboard.html"
    }
    formPedido.reset();
});



carregarItensPedido()