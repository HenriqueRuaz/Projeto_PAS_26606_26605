<!DOCTYPE html>
<html lang="{{ str_replace('_', '-', app()->getLocale()) }}">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Entrega de Produtos ao Domicílio</title>

    <!-- Google Font -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: 'Poppins', sans-serif;
            background-color: #f4f6f8;
            color: #2c3e50;
        }

        header {
            background: linear-gradient(135deg, #1f2933,  #7a1f34);
            color: #fff;
            padding: 50px 20px;
            text-align: center;
        }

        header h1 {
            margin-bottom: 10px;
            font-size: 2.4rem;
            font-weight: 600;
        }

        header p {
            margin: 0;
            font-size: 1.05rem;
            opacity: 0.9;
        }

        main {
            max-width: 1100px;
            margin: 50px auto;
            padding: 0 20px;
        }

        .menu {
            display: flex;
            flex-direction: column;
            gap: 25px;
        }

        .card {
            display: flex;
            align-items: center;
            background: #fff;
            border-radius: 14px;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
            text-decoration: none;
            color: inherit;
            overflow: hidden;
            transition: transform 0.25s ease, box-shadow 0.25s ease;
        }

        .card:hover {
            transform: translateY(-4px);
            box-shadow: 0 14px 30px rgba(0, 0, 0, 0.12);
        }

        .card img {
            width: 260px;
            height: 170px;
            object-fit: cover;
        }

        .card-content {
            padding: 25px;
            text-align: left;
        }

        .card-content h3 {
            margin: 0;
            font-size: 1.4rem;
            font-weight: 600;
            color: #7a1f34;
        }

        footer {
            margin-top: 70px;
            padding: 20px;
            text-align: center;
            background-color:  #7a1f34;
            color: #cbd5e1;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>

<header>
    <img src="{{ asset('imagens/logo.png') }}" alt="Logo" 
         style="position: absolute; top: -10px; right: -15px; width: 140px; height: auto;">
    <h1>Bem-vindo ao Sistema de Entrega de Produtos ao Domicílio</h1>
    <p>Gestão simples e eficiente de clientes, produtos e encomendas</p>
</header>

<main>
    <div class="menu">

        <a href="clientes" class="card">
            <img src="https://images.unsplash.com/photo-1521791136064-7986c2920216" alt="Clientes">
            <div class="card-content">
                <h3>Clientes</h3>
            </div>
        </a>

        <a href="produtos" class="card">
            <img src="https://images.unsplash.com/photo-1542838132-92c53300491e" alt="Produtos">
            <div class="card-content">
                <h3>Produtos</h3>
            </div>
        </a>

        <a href="encomendas" class="card">
            <img src="https://images.unsplash.com/photo-1607082349566-187342175e2f" alt="Encomendas">
            <div class="card-content">
                <h3>Encomendas</h3>
            </div>
        </a>

        <a href="menus" class="card">
            <img src="https://images.unsplash.com/photo-1543353071-087092ec393a" alt="Menus">
            <div class="card-content">
                <h3>Menus</h3>
            </div>
        </a>

        <a href="itensencomendas" class="card">
            <img src="https://images.unsplash.com/photo-1515377905703-c4788e51af15" alt="Itens de Encomendas">  
            <div class="card-content">
                <h3>Itens de Encomendas</h3>
            </div>
        </a>

    </div>
</main>

<footer>
    © {{ date('Y') }} Sistema de Entrega de Produtos ao Domicílio
</footer>

</body>
</html>
