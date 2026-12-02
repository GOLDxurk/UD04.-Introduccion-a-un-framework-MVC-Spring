package empresa.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración del contenedor web de Spring MVC: dónde están los
 * controladores, cómo se localizan las vistas (JSP) y qué páginas solo
 * muestran una vista.
 *
 * <p>{@code @EnableWebMvc} activa las funciones de Spring MVC: enrutado de
 * URL a métodos con anotaciones, conversión de parámetros y validación de
 * formularios.</p>
 *
 * @author Adrián Acevedo Reinoso
 */
@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "empresa.controller")
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configura el {@code ViewResolver}: convierte el nombre lógico de una
     * vista en el JSP real. Por ejemplo, {@code "listado"} se muestra con
     * {@code /WEB-INF/views/listado.jsp}. Los JSP están en {@code WEB-INF}, así
     * que el navegador no puede pedirlos directamente.
     *
     * @param registry registro donde se declara el resolvedor de vistas
     */
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/views/", ".jsp");
    }

    /**
     * Declara las URL que solo muestran una vista y no necesitan ninguna
     * lógica (sustituye a {@code VistaCommand} y al {@code index.html} de la
     * versión anterior).
     *
     * @param registry registro donde se declaran estas rutas
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addRedirectViewController("/", "/menu");
        registry.addViewController("/menu").setViewName("menu");
        registry.addViewController("/empleados/buscar").setViewName("formBuscar");
        registry.addViewController("/empleados/consultar-salario").setViewName("formSalario");
    }

    /**
     * Indica dónde están los archivos estáticos. Como el
     * {@code DispatcherServlet} atiende todas las URL, hay que declarar
     * expresamente la carpeta del CSS.
     *
     * @param registry registro donde se declaran los recursos estáticos
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/css/**").addResourceLocations("/css/");
    }
}
