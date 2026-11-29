package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class XHMax {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN319";
        String qCode = "XHMax";
        byte[] data = service.requestData(studentCode, qCode);
        
        Map<Byte, Integer> count = new HashMap<>();
        for (byte b : data) count.put(b, count.getOrDefault(b, 0) + 1);
        
        byte maxByte = data[0];
        int maxCount = 0;
        for (Map.Entry<Byte, Integer> e : count.entrySet()) {
            if (e.getValue() > maxCount) {
                maxCount = e.getValue();
                maxByte = e.getKey();
            }
        }
        
        byte[] result = new byte[]{maxByte, (byte) maxCount};
        service.submitData(studentCode, qCode, result);
    }
}
