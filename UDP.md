# TỔNG HỢP ÔN THI LẬP TRÌNH MẠNG - PHẦN UDP

> **Địa chỉ Server chấm:** `203.162.10.109`  
> **Cấu trúc thư mục:**
> - `UDP/DataType/` (Cổng 2207)
> - `UDP/String/` (Cổng 2208)
> - `UDP/Object/` (Cổng 2209)
> - `UDP/` (Chứa các Model Class cho dạng Object)

---

## 1. DẠNG DATATYPE (Cổng 2207)
*Xử lý số, dãy số, toán học qua gói tin UDP.*

### Khung code mẫu (Template)
```java
DatagramSocket socket = new DatagramSocket();
InetAddress sA = InetAddress.getByName("203.162.10.109");
int sP = 2207;

// a. Gửi mã sinh viên;mã câu hỏi (chú ý dấu ';' ở đầu)
String code = ";B21DCCN000;qCode";
socket.send(new DatagramPacket(code.getBytes(), code.length(), sA, sP));

// b. Nhận thông điệp từ server
byte[] buffer = new byte[2048];
DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
socket.receive(dpNhan);
String resp = new String(dpNhan.getData(), 0, dpNhan.getLength()).trim();

// Định dạng nhận: "requestId;data..."
String[] parts = resp.split(";");
String reqId = parts[0];
String data = parts[1];

// c. Xử lý thuật toán...
String ans = "...";
String sendStr = reqId + ";" + ans;
socket.send(new DatagramPacket(sendStr.getBytes(), sendStr.length(), sA, sP));

socket.close();
```

### Danh sách 9 bài DataType
1. **Giá trị nhỏ nhất và lớn nhất trong 50 số:** [MaxMin.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/MaxMin.java) | qCode: `uWKK8u3W` | Cổng 2207
2. **Nhỏ thứ hai và lớn thứ hai trong 50 số:** [MaxMin2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/MaxMin2.java) | qCode: `oQifsr90` | Cổng 2207
3. **Tìm số còn thiếu trong dãy từ $1 \dots n$:** [TimSoConThieu.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/TimSoConThieu.java) | qCode: `wAKCZwjj` | Cổng 2207
4. **Tổng các chữ số của một số nguyên lớn:** [TongCacChuSo.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/TongCacChuSo.java) | qCode: `0Iend7Pp` | Cổng 2207
5. **Liệt kê $n$ số nguyên tố đầu tiên:** [LietKeSNT.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/LietKeSNT.java) | qCode: `78CCQ6xD` | Cổng 2207
6. **Tổng hai số nguyên lớn:** [TongSoNguyenLon.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/TongSoNguyenLon.java) | qCode: `2sIjAYaU` | Cổng 2207
7. **Phần tử lớn nhất của dãy con (Cửa sổ trượt $k$):** [CuaSoTruot.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/CuaSoTruot.java) | qCode: `iv00Hrq6` | Cổng 2207
8. **Sắp xếp theo vị trí ban đầu:** [SXTheoVTGoc.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/SXTheoVTGoc.java) | qCode: `aKZwZxWk` | Cổng 2207
9. **Tổng hai số nhị phân:** [TongHaiSoNhiPhan.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/DataType/TongHaiSoNhiPhan.java) | qCode: `lIQVug9S` | Cổng 2207

---

## 2. DẠNG STRING (Cổng 2208)
*Xử lý chuỗi, mã hóa ký tự.*

### Khung code mẫu (Template)
```java
DatagramSocket socket = new DatagramSocket();
InetAddress sA = InetAddress.getByName("203.162.10.109");
int sP = 2208;

// Gửi thông điệp ban đầu
String code = ";B21DCCN000;qCode";
socket.send(new DatagramPacket(code.getBytes(), code.length(), sA, sP));

// Nhận chuỗi từ Server
byte[] buffer = new byte[2048];
DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
socket.receive(dpNhan);
String resp = new String(dpNhan.getData(), 0, dpNhan.getLength()).trim();

String[] parts = resp.split(";");
String reqId = parts[0];
String data = parts[1];

// Xử lý chuỗi...
String ans = "...";
String sendStr = reqId + ";" + ans;
socket.send(new DatagramPacket(sendStr.getBytes(), sendStr.length(), sA, sP));

socket.close();
```

### Danh sách 8 bài String
1. **Chuẩn hoá xâu ký tự (viết hoa chữ cái đầu):** [VietHoa.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/VietHoa.java) | qCode: `tmczgSLy` | Cổng 2208
2. **Đếm số lần xuất hiện ký tự trong chuỗi:** [DemSoLanXH.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/DemSoLanXH.java) | qCode: `vSgxl3HQ` | Cổng 2208
3. **Lọc ký tự đặc biệt, số, trùng và giữ nguyên thứ tự:** [LocKyTu.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/LocKyTu.java) | qCode: `GfeNSBMT` | Cổng 2208
4. **Mã hoá Caesar:** [MaHoaCaesar.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/MaHoaCaesar.java) | qCode: `J5SE2YXc` | Cổng 2208
5. **Ký tự xuất hiện nhiều lần nhất và các vị trí:** [XHMax.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/XHMax.java) | qCode: `CvlqJmaa` | Cổng 2208
6. **Chuẩn hoá xâu ký tự (cách 2):** [ChuanHoaXauKyTu.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/ChuanHoaXauKyTu.java) | qCode: `NRVwBVvx` | Cổng 2208
7. **Hiệu của hai tập từ / ký tự:** [HieuHaiTapTu.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/HieuHaiTapTu.java) | qCode: `JQCO3izC` | Cổng 2208
8. **Sắp xếp theo thứ tự từ điển ngược:** [SapXepTuDienNguoc.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/String/SapXepTuDienNguoc.java) | qCode: `9UfU4Vky` | Cổng 2208

---

## 3. DẠNG OBJECT (Cổng 2209)
*Tuần tự hóa đối tượng qua `ByteArrayInputStream` và `ByteArrayOutputStream`.*

> [!IMPORTANT]
> **Quy tắc gói tin UDP Object:**
> - Nhận: **8 byte đầu** là `requestId`, các **byte còn lại** là đối tượng `Object`.
> - Gửi lại: Ghép **8 byte `requestId`** ở đầu + **mảng byte đối tượng** ở phía sau.

### Khung code mẫu (Template)
```java
DatagramSocket socket = new DatagramSocket();
InetAddress sA = InetAddress.getByName("203.162.10.109");
int sP = 2209;

// 1. Gửi chuỗi ban đầu
String code = ";B21DCCN000;qCode";
socket.send(new DatagramPacket(code.getBytes(), code.length(), sA, sP));

// 2. Nhận gói tin từ server
byte[] buffer = new byte[2048];
DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
socket.receive(dpNhan);

// Tách 08 byte đầu là requestId
String requestId = new String(dpNhan.getData(), 0, 8);

// Giải tuần tự hóa Object từ byte thứ 8 trở đi
ByteArrayInputStream bais = new ByteArrayInputStream(dpNhan.getData(), 8, dpNhan.getLength() - 8);
ObjectInputStream ois = new ObjectInputStream(bais);
YourModel obj = (YourModel) ois.readObject();

// 3. Sửa đổi thuộc tính của obj...

// 4. Đóng gói đối tượng gửi lại
ByteArrayOutputStream baos = new ByteArrayOutputStream();
ObjectOutputStream oos = new ObjectOutputStream(baos);
oos.writeObject(obj);
oos.flush();

byte[] sendData = new byte[8 + baos.size()];
System.arraycopy(requestId.getBytes(), 0, sendData, 0, 8);
System.arraycopy(baos.toByteArray(), 0, sendData, 8, baos.size());

socket.send(new DatagramPacket(sendData, sendData.length, sA, sP));
socket.close();
```

### Danh sách 5 bài Object
1. **Sản phẩm / Laptop (Đổi từ đầu-cuối & đảo số lượng):**
   - Code giải: [SanPham_Laptop.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Object/SanPham_Laptop.java) | qCode: `kZqFKEDL` | Cổng 2209
   - Model: [Product.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Product.java) (`serialVersionUID = 20161107L`)
2. **Khách hàng (Chuẩn hoá tên, ngày sinh, sinh username):**
   - Code giải: [KhachHang.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Object/KhachHang.java) | qCode: `4MpxJ947` | Cổng 2209
   - Model: [Customer.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Customer.java) (`serialVersionUID = 20151107L`)
3. **Quản lý sinh viên (Chuẩn hoá tên & tạo email PTIT):**
   - Code giải: [QLSinhVien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Object/QLSinhVien.java) | qCode: `QABGDFxd` | Cổng 2209
   - Model: [Student.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Student.java) (`serialVersionUID = 20171107L`)
4. **Quản lý sách (Chuẩn hoá Title, Author, ISBN, Ngày xuất bản):**
   - Code giải: [ChuanHoaThongTinSach.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Object/ChuanHoaThongTinSach.java) | qCode: `LFACr5Bi` | Cổng 2209
   - Model: [Book.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Book.java) (`serialVersionUID = 20251107L`)
5. **Quản lý nhân viên (Tăng lương theo năm sinh & chuẩn hóa ngày):**
   - Code giải: [QuanLyTTNhanVien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Object/QuanLyTTNhanVien.java) | qCode: `ySsumsIE` | Cổng 2209
   - Model: [Employee.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/UDP/Employee.java) (`serialVersionUID = 20261107L`)
