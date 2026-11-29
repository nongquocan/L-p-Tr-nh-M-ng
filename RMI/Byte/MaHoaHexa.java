package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MaHoaHexa {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN032";
        String qCode = "MaHoaHexa";
        byte[] data = service.requestData(studentCode, qCode);
        
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02X", b));
        }
        
        byte[] result = sb.toString().getBytes();
        service.submitData(studentCode, qCode, result);
    }
}
