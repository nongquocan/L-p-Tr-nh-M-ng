# TỔNG HỢP ÔN THI LẬP TRÌNH MẠNG - PHẦN RMI

> **Địa chỉ Server chấm:** `203.162.10.109` (Cổng RMI Registry mặc định: `1099`)  
> **Cấu trúc thư mục:**
> - `RMI/Byte/` (Giao diện `ByteService`)
> - `RMI/Data/` (Giao diện `DataService`)
> - `RMI/Character/` (Giao diện `CharacterService`)
> - `RMI/Object/` (Giao diện `ObjectService`)
> - `RMI/` (Chứa các Interface Service và Model Class)

---

## 1. DẠNG BYTESERVICE
*Nhận/gửi mảng byte `byte[]` qua RMI.*

### Khung code mẫu (Template)
```java
Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
ByteService service = (ByteService) registry.lookup("RMIByteService");

String msv = "B21DCCN000", qCode = "qCode";
byte[] data = service.requestData(msv, qCode);

// Xử lý mảng byte data...
byte[] result = ...;

service.submitData(msv, qCode, result);
```

### Danh sách 10 bài ByteService
1. **Chuyển đổi bát phân:** [ChuyenDoiBatPhan.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/ChuyenDoiBatPhan.java)
2. **Phép toán XOR:** [PhepXOR2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/PhepXOR2.java)
3. **Giải mã Base64:** [GiaiMaBase64.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/GiaiMaBase64.java)
4. **Mã hoá Caesar:** [MaHoaCaesar2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/MaHoaCaesar2.java)
5. **Sắp xếp chẵn lẻ:** [SapXepChanLe.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/SapXepChanLe.java)
6. **Mã hoá Hexa:** [MaHoaHexa.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/MaHoaHexa.java)
7. **Nén RLE:** [NenRLE.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/NenRLE.java)
8. **Lớn thứ k:** [LonThuK.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/LonThuK.java)
9. **Ký tự xuất hiện nhiều nhất:** [XHMax.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/XHMax.java)
10. **Ký tự xuất hiện ít nhất:** [XHMin.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Byte/XHMin.java)

---

## 2. DẠNG DATASERVICE
*Làm việc với kiểu nguyên thủy (int, double, danh sách số).*

### Khung code mẫu (Template)
```java
Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
DataService service = (DataService) registry.lookup("RMIDataService");

String msv = "B21DCCN000", qCode = "qCode";
Object rawData = service.requestData(msv, qCode);

// Ép kiểu tùy đề bài (ví dụ String hoặc int)
// Xử lý thuật toán...
Object result = ...;

service.submitData(msv, qCode, result);
```

### Danh sách 11 bài DataService
1. **Số lớn thứ k:** [SoLonThuK.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/SoLonThuK.java)
2. **Đổi tiền (số lượng tờ tiền tối thiểu):** [DoiTien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/DoiTien.java)
3. **Liệt kê số nguyên tố:** [LietKeSoNguyenTo.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/LietKeSoNguyenTo.java)
4. **Phương sai:** [PhuongSai.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/PhuongSai.java)
5. **Liệt kê số đối xứng:** [LietKeSoDoiXung.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/LietKeSoDoiXung.java)
6. **Phân tích thừa số nguyên tố:** [PhanTichTSNT.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/PhanTichTSNT.java)
7. **Liệt kê số chính phương:** [LietKeSoCP.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/LietKeSoCP.java)
8. **Sinh tổ hợp chập k:** [SinhToHop.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/SinhToHop.java)
9. **Bộ ba Pytago:** [BoBaPytago.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/BoBaPytago.java)
10. **Hoán vị tiếp theo:** [HoanViTiepTheo.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Data/HoanViTiepTheo.java)

---

## 3. DẠNG CHARACTERSERVICE
*Xử lý chuỗi văn bản qua RMI.*

### Khung code mẫu (Template)
```java
Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
CharacterService service = (CharacterService) registry.lookup("RMICharacterService");

String msv = "B21DCCN000", qCode = "qCode";
String data = service.requestCharacter(msv, qCode);

// Xử lý chuỗi...
String result = ...;

service.submitCharacter(msv, qCode, result);
```

### Danh sách 10 bài CharacterService
1. **Phép XOR chuỗi ký tự:** [PhepXOR1.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/PhepXOR1.java)
2. **Đếm số lần xuất hiện ký tự:** [DemSoLanXH1.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/DemSoLanXH1.java) & [DemSoLanXH2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/DemSoLanXH2.java)
3. **Chuyển đổi số La Mã sang thập phân:** [ChuyenDoiLaMaThapPhan.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/ChuyenDoiLaMaThapPhan.java)
4. **Chuyển đổi số Thập phân sang La Mã:** [ChuyenDoiThapPhanLaMa.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/ChuyenDoiThapPhanLaMa.java)
5. **Mã hoá Vigenere:** [MaHoaVigen.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/MaHoaVigen.java)
6. **Mã hoá Caesar:** [MaHoaCaesar1.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/MaHoaCaesar1.java)
7. **Mã hoá Base64 chuỗi:** [MaHoaBase64.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/MaHoaBase64.java)
8. **Mã hoá URL (URL Encoding):** [MaHoaURL.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/MaHoaURL.java)
9. **Xử lý văn bản (đảo từ / chuẩn hóa):** [XuLyVanBan.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Character/XuLyVanBan.java)

---

## 4. DẠNG OBJECTSERVICE
*Trao đổi đối tượng tuần tự hóa (`Book`, `Student`, `Employee`, `Event`, `Order`, `Product`, `Ticket`).*

### Khung code mẫu (Template)
```java
Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
ObjectService service = (ObjectService) registry.lookup("RMIObjectService");

String msv = "B21DCCN000", qCode = "qCode";
YourModel obj = (YourModel) service.requestObject(msv, qCode);

// Xử lý / Cập nhật thuộc tính của obj...

service.submitObject(msv, qCode, obj);
```

### Danh sách 9 bài ObjectService
1. **Quản lý thư viện sách:** [QuanLyThuVien1.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/QuanLyThuVien1.java) & [QuanLyThuVien2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/QuanLyThuVien2.java) | Dùng [Book.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Book.java) / [BookX.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/BookX.java)
2. **Quản lý sinh viên:** [QuanLySinhVien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/QuanLySinhVien.java) | Dùng [Student.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Student.java)
3. **Quản lý nhân viên:** [QuanLyNhanVien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/QuanLyNhanVien.java) | Dùng [Employee.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Employee.java)
4. **Tổ chức sự kiện:** [ToChucSuKien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/ToChucSuKien.java) | Dùng [Event.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Event.java)
5. **Quản lý sự kiện:** [QuanLySuKien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/QuanLySuKien.java) | Dùng [Event.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Event.java)
6. **Xử lý sản phẩm:** [XuLySanPham1.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/XuLySanPham1.java) & [XuLySanPham2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/XuLySanPham2.java) | Dùng [Product.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Product.java) / [ProductX.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/ProductX.java)
7. **Đặt vé / Ticket:** [TDMT.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Object/TDMT.java) | Dùng [Ticket.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/RMI/Ticket.java)
