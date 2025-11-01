# Aula inicial - Backend

Roteiro Aula Introdução BackEnd

Abrir HelloApi1 e inicializar backend
Abrir HelloApi1-Front e abrir navegador.
Abrir Postman


Abrir navegador e tela nova. Abrir Console com F12

Rodar comandos e explicar:
```
fetch('http://localhost:8080/clientes')
.then(r => console.log(r))
```


```
fetch('http://localhost:8080/clientes')
.then(r => { return r.json()} )
.then(dados => console.log(dados));
```

Abrir o index.html do front e mostrar o código.

Explicar que front é front e back é back. Não usamos o front para debug e testes. Usamos o POSTMAN
Abrir Postman e apontar para o backend - listar todos e cadastrar


