package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class SapXepChanLe {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN029";
        String qCode = "SapXepChanLe";
        byte[] data = service.requestData(studentCode, qCode);
        
        List<Byte> chan = new ArrayList<>();
        List<Byte> le = new ArrayList<>();
        for (byte b : data) {
            if (b % 2 == 0) chan.add(b);
            else le.add(b);
        }
        Collections.sort(chan);
        Collections.sort(le, Collections.reverseOrder());
        
        byte[] result = new byte[data.length];
        int idx = 0;
        for (byte b : chan) result[idx++] = b;
        for (byte b : le) result[idx++] = b;
        
        service.submitData(studentCode, qCode, result);
    }
}
