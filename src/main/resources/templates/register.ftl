<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Cadastrar Produto</title>
</head>
<body>
  <h1>Register Product</h1>
  <form action="/products" method="post">
    <label for="name">Product Name:</label>
    <input type="text" id="name" name="name" required><br><br>

    <label for="title">Album Title:</label>
    <input type="text" id="title" name="title" required><br><br>

    <label for="singer">Singer:</label>
    <input type="text" id="singer" name="singer" required><br><br>

    <label for="price">Price:</label>
    <input type="number" id="price" name="price" step="0.01" required><br><br>

    <label for="category">Music Category:</label>
    <input type="text" id="category" name="category" required><br><br>

    <button type="submit">Add Product</button>
</form>
</body>
</html>
