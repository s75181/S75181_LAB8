<%-- 
    Document   : carList
    Created on : 2 Jun 2026, 9:11:53 pm
    Author     : User
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Car Shop</title>
    </head>
    <body>

        <h1>Car Shop Management</h1>

        <a href="new">Add New Car</a>

        <br><br>

        <table border="1">

            <tr>
                <th>ID</th>
                <th>Brand</th>
                <th>Model</th>
                <th>Cyclinder</th>
                <th>Price</th>
                <th>Action</th>
            </tr>

            <c:forEach var="car" items="${listCar}">

                <tr>

                    <td>${car.car_id}</td>
                    <td>${car.brand}</td>
                    <td>${car.model}</td>
                    <td>${car.cyclinder}</td>
                    <td>${car.price}</td>

                    <td>
                        <a href="edit?id=${car.car_id}">
                            Edit
                        </a>

                        |

                        <a href="delete?id=${car.car_id}">
                            Delete
                        </a>

                    </td>

                </tr>

            </c:forEach>

        </table>

    </body>
</html>