import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

public class MercadoLibreBusqueda extends BaseTest {

    @Test
    public void buscarLicuadora() {

        driver.get("https://www.mercadolibre.com.pe/");

        driver.findElement(By.id("cb1-edit")).sendKeys("licuadora");
        driver.findElement(By.id("cb1-edit")).submit();

        String titulo = driver.getTitle();

        System.out.println("Título: " + titulo);

        Assertions.assertTrue(
                titulo.toLowerCase().contains("licuadora"),
                "No se menciona la palabra licuadora");
    }
}