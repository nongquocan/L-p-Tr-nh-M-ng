package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MaHoaCaesar2 {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN028";
        String qCode = "MaHoaCaesar";
        byte[] data = service.requestData(studentCode, qCode);
        
        int shift = data[data.length - 1];
        byte[] result = new byte[data.length - 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = (byte) ((data[i] + shift) % 256);
        }
        
        service.submitData(studentCode, qCode, result);
    }
}
