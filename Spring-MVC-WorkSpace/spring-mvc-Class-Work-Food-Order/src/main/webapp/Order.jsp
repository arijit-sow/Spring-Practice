<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Food Items</title>
</head>
<body>
<h1>Food Selection</h1>
     <form action="foodSummary" method="post">
        <h2>Items </h2><br>
        
        <input type="radio" name="foodItems" value="pizza">
        <label for="sql">Pizza</label><br>
        
        <input type="radio" name="foodItens" value="burger">
        <label for="java">Burger</label><br>
        
        <input type="radio" name="foodItens"value="sandwich">
        <label for="reach">Sandwich</label><br>
        
        <input type="radio" name="foodItens"value="fries">
        <label for="reach">Fries</label><br>
        
        <label >Quantity</label><br>
        <input type="number" placeholder="Enter Quantity" name="foodQuantity"><br><br>        

        <button>Submit</button>
    </form>
</body>
</html>