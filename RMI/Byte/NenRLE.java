package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.io.ByteArrayOutputStream;

public class NenRLE {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN036";
        String qCode = "NenRLE";
        byte[] data = service.requestData(studentCode, qCode);
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int i = 0;
        while (i < data.length) {
            byte b = data[i];
            int count = 1;
            while (i + 1 < data.length && data[i + 1] == b) {
                count++;
                i++;
            }
            baos.write(b);
            baos.write((byte) count);
            i++;
        }
        
        service.submitData(studentCode, qCode, baos.toByteArray());
    }
}
