package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Base64;

public class GiaiMaBase64 {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN015";
        String qCode = "GiaiMaBase64";
        byte[] data = service.requestData(studentCode, qCode);
        
        byte[] result = Base64.getDecoder().decode(data);
        service.submitData(studentCode, qCode, result);
    }
}
