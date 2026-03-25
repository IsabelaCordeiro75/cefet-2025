<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String nome = request.getParameter("nome");
    String dependentesStr = request.getParameter("dependentes");
    String saudeStr = request.getParameter("saude");
    String salarioStr = request.getParameter("salario");

    double salario = 0.0;
    int dependentes = 0;
    double saude = 0.0;
    double imposto = 0.0;
    double descontoDependentes = 0.0;
    double descontoSaude = 0.0;
    double totalDescontos = 0.0;
    double impostoComDescontos = 0.0;

    if (salarioStr != null && !salarioStr.isEmpty()) {
        salario = Double.parseDouble(salarioStr);
        dependentes = Integer.parseInt(dependentesStr);
        saude = Double.parseDouble(saudeStr);

        if (salario <= 5000.0) {
            imposto = 0.0;
        } else if (salario <= 8000.0) {
            imposto = salario * 0.05;
        } else if (salario <= 12000.0) {
            imposto = salario * 0.08;
        } else {
            imposto = salario * 0.10;
        }

        descontoDependentes = dependentes * 100.0;
        descontoSaude = saude * 0.10;
        totalDescontos = descontoDependentes + descontoSaude;

        impostoComDescontos = imposto - totalDescontos;
        if (impostoComDescontos < 0) impostoComDescontos = 0;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resultado do Cálculo</title>
</head>
<body>
    <h2>Resultado do Cálculo de Impostos</h2>
    <p>Nome: <strong><%= nome %></strong></p>
    <p>Salário: R$ <strong><%= String.format("%.2f", salario) %></strong></p>
    <p>Imposto (sem descontos): R$ <strong><%= String.format("%.2f", imposto) %></strong></p>
    <p>Desconto por Dependentes: R$ <strong><%= String.format("%.2f", descontoDependentes) %></strong></p>
    <p>Desconto por Despesas de Saúde: R$ <strong><%= String.format("%.2f", descontoSaude) %></strong></p>
    <p>Imposto (com descontos): R$ <strong><%= String.format("%.2f", impostoComDescontos) %></strong></p>

 
</body>
</html>