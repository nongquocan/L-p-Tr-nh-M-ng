package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ChuyenDoiBatPhan {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN008";
        String qCode = "ChuyenDoiBatPhan";
        byte[] data = service.requestData(studentCode, qCode);
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            sb.append(Integer.toOctalString(data[i] & 0xFF));
            if (i < data.length - 1) sb.append(" ");
        }
        
        byte[] result = sb.toString().getBytes();
        service.submitData(studentCode, qCode, result);
    }
}
