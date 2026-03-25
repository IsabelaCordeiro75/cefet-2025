<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Calculadora de Impostos</title>
</head>
<body>
    <h2>Calculadora de Impostos</h2>
    <form action="CODIGO.jsp" method="post">
        Nome: <input type="text" name="nome" required><br><br>
        Quantidade de Dependentes: <input type="number" min="0.0" name="dependentes" required><br><br>
        Despesas de Saúde (R$): <input type="number" step="1.00" min="0.0" placeholder="0.00R$" name="saude" required><br><br>
        Salário (R$): <input type="number" step="1.00" min="0.0" name="salario" required placeholder="0.00R$"><br><br>
        <input type="submit" value="Calcular">
    </form>
</body>
</html>
