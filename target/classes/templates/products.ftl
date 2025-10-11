<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h1>Product Added Successfully!</h1>

<table>
    <tr>
        <th>Product Name</th>
        <th>Album Title</th>
        <th>Singer</th>
        <th>Price</th>
        <th>Category</th>
    </tr>
    <tr>
        <td>${product.name}</td>
        <td>${product.title}</td>
        <td>${product.singer}</td>
        <td>$ ${product.price}</td>
        <td>${product.category}</td>
    </tr>
</table>

<a href="/register">Add Another Product</a>
<a href="/">Back to Store</a>

</body>
</html>