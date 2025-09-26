import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ejecuta
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Try-catch
        try {
            System.out.println("Introduce el comando aqui: ");
            String comando = sc.nextLine();
            // sepraramos el comando por partes
            String[] partes = comando.split(" ");

            // Instanciamos processbuilder para recibir el comando
            ProcessBuilder builder = new ProcessBuilder(partes);
            Process proceso = builder.start();

            // leemos la salida normal
            BufferedReader reader = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea;
            while ((linea = reader.readLine()) != null)
            {
                System.out.println(linea);
            }

            // leemos si hay errores en la salida
            BufferedReader readerErrores = new BufferedReader(new InputStreamReader(proceso.getErrorStream()));
            while ((linea = readerErrores.readLine()) != null)
            {
                System.err.print(linea);
            }

            int codigoSalida = proceso.waitFor();
            if (codigoSalida == 0) {
                System.out.println("El proceso terminó correctamente");
            } else {
                System.err.println(". Hubo algun error en la ejecución");
            }
        } catch (IOException ex)
        {
            ex.printStackTrace();
        } catch (InterruptedException ex)
        {
            ex.printStackTrace();
        }
    }
}