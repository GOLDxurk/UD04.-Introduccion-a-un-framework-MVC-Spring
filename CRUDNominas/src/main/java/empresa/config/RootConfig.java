package empresa.config;

import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;

/**
 * Configuración del contenedor raíz de Spring: las capas que no dependen de la
 * web (acceso a datos, servicio y cálculo de sueldos).
 *
 * <p>Sustituye a dos piezas de la versión anterior: la clase {@code conexionDB}
 * (el pool de conexiones es ahora un bean) y el método {@code init()} del
 * {@code FrontController}, que creaba y conectaba los objetos a mano.
 * Ahora Spring los crea y se los entrega a quien los necesita (inyección de
 * dependencias).</p>
 *
 * @author Adrián Acevedo Reinoso
 */
@Configuration
@PropertySource("classpath:db.properties")
@ComponentScan(basePackages = {"empresa.dao", "empresa.service", "empresa.nomina"})
public class RootConfig {

    /**
     * Acceso a los valores de {@code db.properties}.
     */
    @Autowired
    private Environment env;

    /**
     * Crea el pool de conexiones a la base de datos MariaDB "empresa"
     * (Apache DBCP2). Spring lo crea una sola vez y lo inyecta en los DAO;
     * al parar la aplicación cierra el pool automáticamente.
     *
     * @return el {@link DataSource} configurado con los datos de {@code db.properties}
     */
    @Bean
    public DataSource dataSource() {
        BasicDataSource ds = new BasicDataSource();
        ds.setDriverClassName(env.getRequiredProperty("db.driver"));
        ds.setUrl(env.getRequiredProperty("db.url"));
        ds.setUsername(env.getRequiredProperty("db.username"));
        ds.setPassword(env.getRequiredProperty("db.password"));
        ds.setInitialSize(5);
        ds.setMaxIdle(10);
        ds.setMaxTotal(20);
        return ds;
    }
}
