package empresa.config;

import jakarta.servlet.Filter;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
 * Punto de arranque de la aplicación web (sustituye al {@code @WebServlet} del
 * antiguo {@code FrontController}).
 *
 * <p>Tomcat detecta esta clase al arrancar y, a partir de ella, Spring registra
 * el {@code DispatcherServlet}: el <b>Front Controller</b> que trae Spring MVC y
 * que recibe todas las peticiones. Se crean dos contenedores de beans:</p>
 * <ul>
 *   <li><b>Contenedor raíz</b> ({@link RootConfig}): base de datos, DAO y servicio.</li>
 *   <li><b>Contenedor web</b> ({@link WebConfig}): controladores y vistas.</li>
 * </ul>
 * <p>Los controladores pueden usar los beans del contenedor raíz, pero no al revés.</p>
 *
 * @author Adrián Acevedo Reinoso
 */
public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    /**
     * Clases de configuración del contenedor raíz (capas de negocio y datos).
     *
     * @return las clases de configuración del contenedor raíz
     */
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[]{RootConfig.class};
    }

    /**
     * Clases de configuración del contenedor web (controladores y vistas).
     *
     * @return las clases de configuración del contenedor web
     */
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[]{WebConfig.class};
    }

    /**
     * URL que atiende el {@code DispatcherServlet}: toda la aplicación.
     *
     * @return el patrón de URL ({@code "/"})
     */
    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    /**
     * Filtros que se aplican a todas las peticiones. Aquí, la codificación
     * UTF-8, para que las tildes y la ñ de los formularios lleguen bien
     * (antes se hacía con {@code req.setCharacterEncoding}).
     *
     * @return los filtros de la aplicación
     */
    @Override
    protected Filter[] getServletFilters() {
        return new Filter[]{new CharacterEncodingFilter("UTF-8", true)};
    }
}
