Entrega de produtos ao domicilio

-----1. Introdução-----

A aplicação desenvolvida tem como base o conceito de take-away com entrega ao domicílio.
O seu principal objetivo é permitir que os clientes realizem pedidos de forma simples e rápida a partir de casa, através de uma aplicação móvel, enquanto toda a lógica de negócio é gerida por uma API desenvolvida em Laravel.

-----2. Objetivo do Projeto-----

Desenvolver uma solução completa de entrega de produtos ao domicílio, composta por:

Uma aplicação móvel Android;

Uma API (web e JSON).

-----3. Arquitetura do projeto-----

A arquitetura do sistema é composta por três camadas principais:

App Móvel (Android) – interface com o utilizador;

Web API (Laravel) – responsável pela lógica de negócio e acesso aos dados;

Base de Dados (MySQL) – armazenamento da informação.

A aplicação Android comunica com a API através de pedidos HTTP, enviando e recebendo dados em formato JSON.

-----4. Desenvolvimento do Projeto-----
4.1 App Web e API

Foi desenvolvida uma API em Laravel, responsável pela gestão de utilizadores, produtos e encomendas, bem como pela comunicação entre a aplicação móvel e o sítio web.

Foram implementados os seguintes componentes:

Controllers

Requests

Resources

Models

Migrations

Routes (API e Web)

Views (Web)

A base de dados foi estruturada com as seguintes tabelas:

clientes

produtos

encomendas

itensencomendas

menus

Após a criação das tabelas e dos respetivos campos, a API foi integrada com a aplicação Android, permitindo o consumo dos dados em tempo real.

-----4.2 App Móvel-----

A aplicação móvel foi desenvolvida em Android Studio, utilizando a linguagem Kotlin, consumindo os endpoints disponibilizados pela API Laravel para autenticação, gestão de encomendas e visualização de dados.

6. Funcionalidades Implementadas

Recuperação de Password: O utilizador quando fizer o login receberá um código que depois será usado na recuperação da sua password. 

Registo: O registo é utilizado para o utilizador registar na aplicação. 

Login: O login serve para o utilizador iniciar sessão na aplicação. 

Fazer Encomenda: O fazer encomenda é usado para o utilizador dizer os detalhes que quer na Encomenda. 

Remover Encomenda: O remover encomenda é usado para o utilizador remover a sua encomenda. 

Visualizar Encomendas: O visualizar encomenda serve para o utilizador visualizar a sua encomenda. 

Finalizar Encomendas: O finalizar encomenda serve para o utilizador finalizar a sua encomenda 

-----7. Demonstração da Aplicação-----

A demonstração do projeto é realizada através de um vídeo demonstrativo, onde são apresentadas as principais funcionalidades da aplicação Android, bem como a comunicação entre a aplicação móvel e a API desenvolvida em Laravel.

-----8. Dificuldades Sentidas-----

Durante o desenvolvimento do projeto foram encontradas algumas dificuldades, nomeadamente:

-Inconsistência na utilização do plural no Laravel em relação aos nomes das tabelas da base de dados;

-Problemas de nomenclatura dos campos, como identificadores (IDs) com letras maiúsculas ou em falta;

-Mistura de nomes em inglês e português na API;

-Diferenças entre a utilização da API para a aplicação web e para o retorno de dados em formato JSON;

-Dificuldades na implementação e integração da componente web;

-Funções a não funcionar devido a tipo de campos;

Estas dificuldades foram sendo ultrapassadas ao longo do desenvolvimento, contribuindo para a consolidação de conhecimentos em Laravel e na integração com Android.

-----9. Ferramentas Utilizadas-----

Android Studio (Kotlin)

Visual Studio Code (Laravel)

XAMPP (Base de Dados MySQL)

11. Resultados Obtidos

Foi possível desenvolver uma solução funcional e integrada, permitindo a realização de encomendas através da aplicação Android, comunicando com uma API e uma base de dados.
