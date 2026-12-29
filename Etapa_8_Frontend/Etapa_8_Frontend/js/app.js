const produtos = [];
const form = document.querySelector('#produtoForm');
const mensagem = document.querySelector('#mensagem');
function moeda(valor){return Number(valor).toLocaleString('pt-BR',{style:'currency',currency:'BRL'});}
function renderizar(){
 const termo=document.querySelector('#busca').value.toLowerCase();
 const filtrados=produtos.filter(p=>p.nome.toLowerCase().includes(termo));
 document.querySelector('#lista').innerHTML=filtrados.map(p=>`<tr><td>${escapeHtml(p.nome)}</td><td>${moeda(p.preco)}</td><td>${p.quantidade}</td><td><button data-id="${p.id}" type="button">Remover</button></td></tr>`).join('') || '<tr><td colspan="4">Nenhum produto encontrado.</td></tr>';
 document.querySelector('#totalProdutos').textContent=produtos.length;
 document.querySelector('#totalUnidades').textContent=produtos.reduce((s,p)=>s+p.quantidade,0);
 document.querySelector('#estoqueBaixo').textContent=produtos.filter(p=>p.quantidade<5).length;
}
function escapeHtml(s){return s.replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));}
form.addEventListener('submit',e=>{
 e.preventDefault(); const nome=document.querySelector('#nome').value.trim();
 const preco=Number(document.querySelector('#preco').value), quantidade=Number(document.querySelector('#quantidade').value);
 if(!nome||!Number.isFinite(preco)||preco<=0||!Number.isInteger(quantidade)||quantidade<0){mensagem.textContent='Confira os campos: preço maior que zero e quantidade inteira não negativa.';return;}
 produtos.push({id:crypto.randomUUID(),nome,preco,quantidade});form.reset();mensagem.textContent='Produto adicionado com sucesso.';renderizar();
});
document.querySelector('#lista').addEventListener('click',e=>{const id=e.target.dataset.id;if(id){const i=produtos.findIndex(p=>p.id===id);if(i>=0)produtos.splice(i,1);renderizar();}});
document.querySelector('#busca').addEventListener('input',renderizar);renderizar();
