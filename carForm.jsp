<%-- 
    Document   : carForm
    Created on : 2 Jun 2026, 9:47:08 pm
    Author     : User
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Car Form</title>
    </head>
    <body>

        <h2>Car Form</h2>

        <c:if test="${car != null}">
            <form action="update" method="post">
            </c:if>

            <c:if test="${car == null}">
                <form action="insert" method="post">
                </c:if>

                <c:if test="${car != null}">
                    <input type="hidden"
                           name="id"
                           value="${car.car_id}">
                </c:if>

                Brand:
                <input type="text"
                       name="brand"
                       value="${car.brand}">
                <br><br>

                Model:
                <input type="text"
                       name="model"
                       value="${car.model}">
                <br><br>

                Cyclinder:
                <input type="number"
                       name="cyclinder"
                       value="${car.cyclinder}">
                <br><br>

                Price:
                <input type="text"
                       name="price"
                       value="${car.price}">
                <br><br>

                <input type="submit" value="Save">

            </form>

    </body>
</html>