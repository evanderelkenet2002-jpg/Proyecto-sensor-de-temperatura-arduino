package ec.edu.instituto.iot;
import com.fazecast.jSerialComm.SerialPort;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;
import java.io.OutputStream;
import java.util.Map;
import java.util.Scanner;
@RestController
@RequestMapping("/api/iot")
@CrossOrigin(origins = "*")
public class IotRestController {
    private SerialPort puertoSerial;
    private double temperaturaActual = 0.0;
    private boolean ventiladorEncendido = false;
    @PostConstruct
    public void conectarArduino() {
        puertoSerial = SerialPort.getCommPort("COM6");
        puertoSerial.setBaudRate(9600);
        puertoSerial.setNumDataBits(8);
        puertoSerial.setNumStopBits(SerialPort.ONE_STOP_BIT);
        puertoSerial.setParity(SerialPort.NO_PARITY);

        puertoSerial.setComPortTimeouts(
            SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 1000, 0
        );

        if (puertoSerial.openPort()) {
            System.out.println(">>> Puerto Serial conectado con SimulIDE <<<");

            new Thread(() -> {
                StringBuilder buffer = new StringBuilder();

                try {
                    while (puertoSerial.isOpen()) {
                        byte[] datos = new byte[64];

                        int cantidad = puertoSerial.readBytes(datos, datos.length);

                        if (cantidad > 0) {
                            for (int i = 0; i < cantidad; i++) {
                                char caracter = (char) datos[i];

                                if (caracter == '\n' || caracter == '\r') {
                                    String dato = buffer.toString().trim();
                                    buffer.setLength(0);

                                    if (!dato.isEmpty()) {
                                        try {
                                            temperaturaActual = Double.parseDouble(dato);
                                            System.out.println(
                                                "Temperatura actualizada: " + temperaturaActual
                                            );
                                        } catch (NumberFormatException e) {
                                            System.out.println("Dato no válido: " + dato);
                                        }
                                    }
                                } else {
                                    buffer.append(caracter);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error leyendo puerto serial: " + e.getMessage());
                }
            }).start();

        } else {
            System.out.println(">>> No se pudo abrir COM6 <<<");
        }
    }
    // La App Móvil consulta temperatura y estado actual
    @GetMapping("/estado")
    public Map<String, Object> obtenerEstado() {
        return Map.of(
        "temperatura", temperaturaActual,
        "ventilador", ventiladorEncendido
        );
    }
    // La App Móvil ordena encender o apagar el LED en SimulIDE
    @PostMapping("/ventilador")
    public Map<String, Object> cambiarVentilador(@RequestBody Map<String,
    Boolean> payload) {
        boolean encender = payload.getOrDefault("encendido", false);
        try {
            if (puertoSerial != null && puertoSerial.isOpen()) {
                OutputStream salida = puertoSerial.getOutputStream();
                salida.write(encender ? '1' : '0');
                salida.flush();

                System.out.println("Orden enviada a Arduino: " + (encender ? "1" : "0"));

                this.ventiladorEncendido = encender;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Map.of("ventilador", ventiladorEncendido);
    }
}