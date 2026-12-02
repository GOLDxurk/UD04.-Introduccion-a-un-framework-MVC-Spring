<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
  VISTA (MVC): página de información (operación correcta).
  Se muestra con: GET /empleados/mensaje, tras una redirección de EmpleadoController.crear
  o EmpleadoController.actualizar. Recibe en el modelo (atributo flash):
    "mensaje" -> String
--%>
<jsp:include page="/WEB-INF/jspf/cabecera.jsp"><jsp:param name="titulo" value="Operación realizada"/></jsp:include>

<div class="msg ok"><c:out value="${mensaje}" default="La operación se ha realizado correctamente."/></div>

<jsp:include page="/WEB-INF/jspf/pie.jsp"/>
