package web;

import java.io.File;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

/**
 * Arranca un Tomcat dentro del propio proyecto: no hay que instalar nada.
 * Se ejecuta con botón derecho › Run File y se para con el cuadrado rojo
 * de la ventana Output.
 */
public class Servidor {

    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setBaseDir(new File("target/tomcat").getAbsolutePath());
        tomcat.setPort(8080);
        tomcat.getConnector();

        // La aplicación: páginas en src/main/webapp y clases en target/classes
        Context ctx = tomcat.addWebapp("/miniincidencias",
                new File("src/main/webapp").getAbsolutePath());
        WebResourceRoot recursos = new StandardRoot(ctx);
        recursos.addPreResources(new DirResourceSet(recursos, "/WEB-INF/classes",
                new File("target/classes").getAbsolutePath(), "/"));
        ctx.setResources(recursos);

        tomcat.start();
        System.out.println("MiniIncidencias en http://localhost:8080/miniincidencias/incidencias");
        tomcat.getServer().await();
    }
}
