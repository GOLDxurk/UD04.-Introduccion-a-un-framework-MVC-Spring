<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  VISTA (MVC): formulario de modificación de un empleado.
  Se muestra con: GET /empleados/{dni}/editar (EmpleadoController.editar), que deja en el modelo:
    "empleadoForm" -> EmpleadoForm con los datos del empleado (no existe si el DNI no se encuentra)
    "sueldo"       -> Double (sueldo actual, solo se muestra; no es editable)
  Envía por POST a EmpleadoController.actualizar: /empleados/actualizar
  El DNI es la clave, por eso va en solo lectura.
--%>
<fmt:setLocale value="es_ES"/>
<jsp:include page="/WEB-INF/jspf/cabecera.jsp"><jsp:param name="titulo" value="Modificar empleado"/></jsp:include>

<c:choose>
    <c:when test="${empty empleadoForm}">
        <div class="msg error">No se ha encontrado el empleado a modificar.</div>
    </c:when>
    <c:otherwise>
        <form:form method="post" servletRelativeAction="/empleados/actualizar" modelAttribute="empleadoForm">
            <div class="campo">
                <label for="dni">DNI</label>
                <form:input path="dni" id="dni" readonly="true"/>
            </div>
            <div class="campo">
                <label for="nombre">Nombre</label>
                <form:input path="nombre" id="nombre"/>
                <form:errors path="nombre" cssClass="ayuda"/>
            </div>
            <div class="campo">
                <label for="sexo">Sexo</label>
                <form:select path="sexo" id="sexo">
                    <form:option value="M" label="M"/>
                    <form:option value="F" label="F"/>
                </form:select>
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
            <div class="campo">
                <label for="sueldo">Sueldo (calculado automáticamente)</label>
                <input type="text" id="sueldo" readonly
                       value="<c:if test='${not empty sueldo}'><fmt:formatNumber value='${sueldo}' type='currency' currencySymbol='€'/></c:if>">
                <span class="ayuda">Se recalcula al cambiar la categoría o los años.</span>
            </div>
            <button type="submit">Guardar cambios</button>
        </form:form>
    </c:otherwise>
</c:choose>

<jsp:include page="/WEB-INF/jspf/pie.jsp"/>
