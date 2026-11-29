package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class XHMin {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN564";
        String qCode = "XHMin";
        byte[] data = service.requestData(studentCode, qCode);
        
        Map<Byte, Integer> count = new HashMap<>();
        for (byte b : data) count.put(b, count.getOrDefault(b, 0) + 1);
        
        byte minByte = data[0];
        int minCount = Integer.MAX_VALUE;
        for (Map.Entry<Byte, Integer> e : count.entrySet()) {
            if (e.getValue() < minCount) {
                minCount = e.getValue();
                minByte = e.getKey();
            }
        }
        
        byte[] result = new byte[]{minByte, (byte) minCount};
        service.submitData(studentCode, qCode, result);
    }
}
