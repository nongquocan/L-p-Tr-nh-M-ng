package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class PhepXOR2 {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN012";
        String qCode = "PhepXOR";
        byte[] data = service.requestData(studentCode, qCode);
        
        byte key = data[data.length - 1];
        byte[] result = new byte[data.length - 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = (byte) (data[i] ^ key);
        }
        
        service.submitData(studentCode, qCode, result);
    }
}
