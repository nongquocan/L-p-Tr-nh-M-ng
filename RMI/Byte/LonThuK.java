package RMI.Byte;

import RMI.ByteService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class LonThuK {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService service = (ByteService) registry.lookup("RMIByteService");
        
        String studentCode = "B21DCCN066";
        String qCode = "LonThuK";
        byte[] data = service.requestData(studentCode, qCode);
        
        int k = data[data.length - 1];
        Set<Byte> set = new TreeSet<>(Collections.reverseOrder());
        for (int i = 0; i < data.length - 1; i++) set.add(data[i]);
        
        List<Byte> list = new ArrayList<>(set);
        byte ans = list.get(k - 1);
        
        service.submitData(studentCode, qCode, new byte[]{ans});
    }
}
