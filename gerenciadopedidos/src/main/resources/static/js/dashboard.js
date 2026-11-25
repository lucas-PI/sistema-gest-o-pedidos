let atualPage = 0;
let size = 10;
let totalPage = 0;

let numberStatus;

async function contStatus(number){
    numberStatus = number
    const resulte = await fetch(`http://localhost:8080/orders?numberProgressStatus=${numberStatus}`,
        {method:"GET"});

    return resulte.json()
}

async function carregarPedidos() {

    const resulte = await fetch(`http://localhost:8080/orders?page=${atualPage}&size=${size}`, {
        method: "GET",
    });

    const page = await resulte.json();
    const content = page.content;

    const totalPedidos = document.querySelector("#totalPedidos");
    totalPedidos.textContent = content.length;

    const pedidosAndamento = document.querySelector("#pedidosAndamento");

    totalPage = page.totalPages - 1;

    const listaPedidos = document.querySelector("#listaPedidos");
    if (content.length === 0){
        listaPedidos.innerHTML = `<h3 class="msg-sem-pedidos">Nenhum pedido encontrado</h3>`;
    }else {
        listaPedidos.innerHTML = "";
            content.forEach((pedido) =>{
                const card = `
                    <article class="card-pedido">
                        <div class="card-pedido-header">
                            <h4>Pedido #${pedido.id}</h4>
                            <p>${pedido.progressStatus}</p>
                        </div>
                        <div class="descricao-pedido">
                            <p><scan>Descrição:</scan> ${pedido.description}</p>
                        </div>
                        <div class="info-user">
                            <p><scan>Usuario:</scan> ${pedido.nameUser}</p>
                        </div>
                    </article>
                `;
               listaPedidos.innerHTML += card;
            });
    };

}

carregarPedidos();

const btnUpPage =document.querySelector(".btn-up-page");

btnUpPage.addEventListener("click", function(){
    if(atualPage >= totalPage){
        btnUpPage.disabled = true;
    }else{
        atualPage += 1;
        carregarPedidos()
        btnDownPage.disabled = atualPage <= 0;
    }
})

const btnDownPage =document.querySelector(".btn-down-page");

btnDownPage.addEventListener("click", function(){
    if(atualPage <= 0){
        btnDownPage.disabled = true;
    }else{
        atualPage -= 1;
        carregarPedidos()
        btnUpPage.disabled = atualPage >= totalPage;
    }
})