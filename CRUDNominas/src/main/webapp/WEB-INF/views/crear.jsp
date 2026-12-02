<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  VISTA (MVC): formulario para dar de alta un nuevo empleado.
  Se muestra con: GET /empleados/nuevo (EmpleadoController.nuevo), que deja en el modelo:
    "empleadoForm" -> EmpleadoForm (vacío, o con los datos escritos si hubo errores de validación)
  Envía por POST a EmpleadoController.crear: /empleados. El sueldo se calcula solo.
  Los mensajes de validación de cada campo los pinta <form:errors>.
--%>
<jsp:include page="/WEB-INF/jspf/cabecera.jsp"><jsp:param name="titulo" value="Nuevo empleado"/></jsp:include>

<form:form method="post" servletRelativeAction="/empleados" modelAttribute="empleadoForm">
    <div class="campo">
        <label for="nombre">Nombre</label>
        <form:input path="nombre" id="nombre"/>
        <form:errors path="nombre" cssClass="ayuda"/>
    </div>
    <div class="campo">
        <label for="dni">DNI</label>
        <form:input path="dni" id="dni" maxlength="9" placeholder="12345678A"/>
        <form:errors path="dni" cssClass="ayuda"/>
    </div>
    <div class="campo">
        <label for="sexo">Sexo</label>
        <form:select path="sexo" id="sexo">
            <form:option value="M" label="M"/>
            <form:option value="F" label="F"/>
        </form:select>
        <form:errors path="sexo" cssClass="ayuda"/>
    </div>
    <div class="campo">
        <label for="categoria">Categoría (1-10)</label>
        <form:input path="categoria" id="categoria" type="number" min="1" max="10"/>
        <form:errors path="categoria" cssClass="ayuda"/>
    </div>
    <div class="campo">
        <label for="anyos">Años trabajados</label>
        <form:input path="anyos" id="anyos" type="number" min="0"/>
        <form:errors path="anyos" cssClass="ayuda"/>
    </div>
    <button type="submit">Crear empleado</button>
</form:form>

<jsp:include page="/WEB-INF/jspf/pie.jsp"/>
