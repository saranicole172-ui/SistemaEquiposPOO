package menu;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Menu {
    public static void main(String[] args) {
    ArrayList<Desktop> listaDesktops = new ArrayList<>();
    ArrayList<Laptop> listaLaptops = new ArrayList<>();
    ArrayList<Tablet> listaTablets = new ArrayList<>();
             
int opcion = 0;

        while(opcion != 3){

            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "MENU PRINCIPAL\n\n"
                    + "1. Registrar equipo\n"
                    + "2. Ver equipos\n"
                    + "3. Salir"
            ));

            switch(opcion){
                
//REGISTRAR EQUIPOS                
                case 1:
                        int tipoEquipo = Integer.parseInt(JOptionPane.showInputDialog(
                            "INGRESE TIPO DE EQUIPO\n\n"
                            + "1. Desktop\n"
                            + "2. Laptop\n"
                            + "3. Tablet"
                    ));
                    switch(tipoEquipo){
                //DESKTOP
                        case 1:
                            String fabricante = JOptionPane.showInputDialog("Fabricante:");
                            String modelo = JOptionPane.showInputDialog("Modelo:");
                            String micro = JOptionPane.showInputDialog("Microprocesador:");
                            String memoria = JOptionPane.showInputDialog("Memoria:");
                            String grafica = JOptionPane.showInputDialog("Tarjeta gráfica:");
                            String torre = JOptionPane.showInputDialog("Tamaño de torre:");
                            String disco = JOptionPane.showInputDialog("Capacidad de disco:");

                        Desktop desktop = new Desktop();

                        desktop.fabricante = fabricante;
                        desktop.modelo = modelo;
                        desktop.microprocesador = micro;
                        desktop.memoria = memoria;
                        desktop.tarjeta = grafica;
                        desktop.sizeTorre = torre;
                        desktop.capacidadDisco = disco;

                        listaDesktops.add(desktop);

                        JOptionPane.showMessageDialog(null,"Desktop registrado correctamente");
                            
                        break;
                
                //LAPTOP
                        case 2:
                            fabricante = JOptionPane.showInputDialog("Fabricante:");
                            modelo = JOptionPane.showInputDialog("Modelo:");
                            micro = JOptionPane.showInputDialog("Microprocesador:");
                            memoria = JOptionPane.showInputDialog("Memoria:");
                            String pantalla = JOptionPane.showInputDialog("Tamaño de Pantalla:");
                            disco = JOptionPane.showInputDialog("Capacidad de disco:");

                        Laptop laptop = new Laptop();

                        laptop.fabricante = fabricante;
                        laptop.modelo = modelo;
                        laptop.microprocesador = micro;
                        laptop.memoria = memoria;
                        laptop.sizePantalla = pantalla;
                        laptop.capacidadDisco = disco;

                        listaLaptops.add(laptop);

                        JOptionPane.showMessageDialog(null,"Laptop registrado correctamente");
                         
                            break;
                            
                //TABLET
                        case 3:
                            fabricante = JOptionPane.showInputDialog("Fabricante:");
                            modelo = JOptionPane.showInputDialog("Modelo:");
                            micro = JOptionPane.showInputDialog("Microprocesador:");
                            pantalla = JOptionPane.showInputDialog("Tamaño de Pantalla:");
                            String tipoP = JOptionPane.showInputDialog("Tipo de Pantalla:");
                            String memoriaN = JOptionPane.showInputDialog("Memoria NAND:");
                            String sistema = JOptionPane.showInputDialog("Sistema Operativo:");

                        Tablet tablet = new Tablet();

                        tablet.fabricante = fabricante;
                        tablet.modelo = modelo;
                        tablet.microprocesador = micro;
                        tablet.sizePantalla = pantalla;
                        tablet.tipoPantalla = tipoP;
                        tablet.memoriaNAND = memoriaN;
                        tablet.sistemaOperativo = sistema;

                        listaTablets.add(tablet);

                        JOptionPane.showMessageDialog(null,"Tablet registrado correctamente");
                            break;
                //OPCION INVALIDA            
                        default:
                            JOptionPane.showMessageDialog(null,"Tipo inválido");
                    };   
                    break;
//VER EQUIPOS:
                case 2:
                        int VertipoEquipo = Integer.parseInt(JOptionPane.showInputDialog(
                            "INGRESE TIPO DE EQUIPOS QUE QUIERE VER\n\n"
                            + "1. Desktop\n"
                            + "2. Laptop\n"
                            + "3. Tablet"
                    ));
                    switch(VertipoEquipo){
                //DESKTOP    
                        case 1:
                            break;
                //LAPTOP
                        case 2:
                            break;
                //TABLET
                        case 3:
                            break;                 
                //OPCION INVALIDA            
                        default:
                            JOptionPane.showMessageDialog(null,"Tipo inválido");
                    };    
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null,"Saliendo del sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,"Opción inválida");
            }

        }     
    }
    
}
