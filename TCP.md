# TỔNG HỢP ÔN THI LẬP TRÌNH MẠNG - PHẦN TCP

> **Địa chỉ Server chấm:** `203.162.10.109` (hoặc `172.188.19.218` đối với bài kiểm tra số 1)  
> **Cấu trúc thư mục:**
> - `TCP/Byte/` (Cổng 2206 / 1604)
> - `TCP/Data/` (Cổng 2207 / 1605 / 807)
> - `TCP/Character/` (Cổng 2208 / 1606)
> - `TCP/Object/` (Cổng 2209 / 809)
> - `TCP/` (Chứa các Model Class cho dạng Object)

---

## 1. DẠNG BYTE STREAM (Cổng 2206 / 1604)
*Dùng `InputStream` và `OutputStream` để đọc/ghi trực tiếp mảng byte.*

### Khung code mẫu (Template)
```java
Socket socket = new Socket("203.162.10.109", 2206);
InputStream in = socket.getInputStream();
OutputStream out = socket.getOutputStream();

// Gửi mã sinh viên và mã câu hỏi
String code = "B21DCCN000;qCode";
out.write(code.getBytes());
out.flush();

// Nhận dữ liệu
byte[] buffer = new byte[1024];
int bytesRead = in.read(buffer);
String data = new String(buffer, 0, bytesRead).trim();

// Xử lý dữ liệu và gửi kết quả...
String result = "...";
out.write(result.getBytes());
out.flush();

in.close(); out.close(); socket.close();
```

### Danh sách 12 bài Byte Stream
1. **Luỹ thừa ($a^b$):** [LuyThua.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/LuyThua.java) | qCode: `nxMRj8z` | Cổng 1604
2. **Tổng các số nguyên trong chuỗi cách nhau bởi `|`:** [TongCacSo.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/TongCacSo.java) | qCode: `PUh9Ki1` | Cổng 1604
3. **Lớn thứ hai (giá trị và vị trí):** [secMax.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/secMax.java) | qCode: `4XNRzWzl` | Cổng 2206
4. **Sắp xếp chẵn lẻ:** [SapXepChanLe.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/SapXepChanLe.java) | qCode: `rMdCliDV` | Cổng 2206
5. **Khoảng cách nhỏ nhất giữa 2 phần tử:** [KhoangCachNhoNhat.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/KhoangCachNhoNhat.java) | qCode: `TbzkNfL3` | Cổng 2206
6. **Phương sai dãy số:** [PhuongSai.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/PhuongSai.java) | qCode: `1pKJUCce` | Cổng 2206
7. **Dãy con liên tiếp tăng dài nhất:** [DayConTangDaiNhat.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/DayConTangDaiNhat.java) | qCode: `RnPqP3f7` | Cổng 2206
8. **Dãy con liên tiếp không lặp dài nhất:** [DayConKhongLapDaiNhat.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/DayConKhongLapDaiNhat.java) | qCode: `HyHAk4P5` | Cổng 2206
9. **Tổng gấp đôi trung bình cộng:** [Tong_x2_TB.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/Tong_x2_TB.java) | qCode: `TL9Pol9D` | Cổng 2206
10. **Tổng các số nguyên tố trong dãy:** [TongCacSNT.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/TongCacSNT.java) | qCode: `ZRFRsEcM` | Cổng 2206
11. **Vị trí cân bằng tổng 2 phía:** [ViTriCanBang.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/ViTriCanBang.java) | qCode: `zmNHK0Y7` | Cổng 2206
12. **Dãy số Collatz:** [DaySoCollazt.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Byte/DaySoCollazt.java) | qCode: `BDF0CKv5` | Cổng 2206

---

## 2. DẠNG DATA STREAM (Cổng 2207 / 1605 / 807)
*Dùng `DataInputStream` và `DataOutputStream` để truyền trực tiếp kiểu nguyên thủy (int, float, UTF).*

### Khung code mẫu (Template)
```java
Socket socket = new Socket("203.162.10.109", 2207);
DataInputStream in = new DataInputStream(socket.getInputStream());
DataOutputStream out = new DataOutputStream(socket.getOutputStream());

// Gửi mã sinh viên;mã câu hỏi
out.writeUTF("B21DCCN000;qCode");
out.flush();

// Nhận dữ liệu (ví dụ 2 số nguyên a, b)
int a = in.readInt();
int b = in.readInt();

// Xử lý và gửi lại kết quả
out.writeInt(a + b);
out.flush();

in.close(); out.close(); socket.close();
```

### Danh sách 10 bài Data Stream
1. **UCLN và BCNN:** [UCLNVaBCNN.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/UCLNVaBCNN.java) | qCode: `i9VhkNb` | Cổng 1605
2. **Tổng, hiệu, tích:** [TongHieuTich.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/TongHieuTich.java) | qCode: `1T6hNnZ` | Cổng 1605
3. **Tung xúc xắc (tính xác suất từng mặt):** [TungXucXac.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/TungXucXac.java) | qCode: `PpWEQ6F0` | Cổng 2207
4. **Phép toán cơ bản (UCLN, BCNN, Tổng, Tích):** [PhepToanCoBan.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/PhepToanCoBan.java) | qCode: `nkBwM6AE` | Cổng 2207
5. **Mã hoá Caesar:** [MaHoaCaesar.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/MaHoaCaesar.java) | qCode: `doW5fnkq` | Cổng 2207
6. **Đổi chiều và biến thiên dãy số:** [DoiChieuBienThien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/DoiChieuBienThien.java) | qCode: `oNGj55wV` | Cổng 807
7. **Đảo ngược đoạn dài $k$:** [DaoNguocDoanDaiK.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/DaoNguocDoanDaiK.java) | qCode: `dCNDHojG` | Cổng 2207
8. **Chuyển đổi Hệ cơ số 8 và 16:** [HeCoSo8.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/HeCoSo8.java) | qCode: `0LTGyX4p` | Cổng 2207
9. **Chuyển đổi Hệ cơ số 2 và 16:** [HeCoSo2Va16.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/HeCoSo2Va16.java) | qCode: `UsLuWWET` | Cổng 2207
10. **Chuyển đổi Hệ cơ số 2:** [HeCoSo2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Data/HeCoSo2.java) | qCode: `hNO8EoAz` | Cổng 2207

---

## 3. DẠNG CHARACTER STREAM (Cổng 2208 / 1606)
*Dùng `BufferedReader` và `BufferedWriter` để xử lý chuỗi văn bản dòng/ký tự.*

### Khung code mẫu (Template)
```java
Socket socket = new Socket("203.162.10.109", 2208);
BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

// Gửi mã sinh viên;mã câu hỏi
writer.write("B21DCCN000;qCode");
writer.newLine();
writer.flush();

// Nhận dữ liệu
String data = reader.readLine();

// Xử lý và gửi lại kết quả
String result = "...";
writer.write(result);
writer.newLine();
writer.flush();

reader.close(); writer.close(); socket.close();
```

### Danh sách 11 bài Character Stream
1. **Loại bỏ nguyên âm:** [LoaiBoNguyenAm.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/LoaiBoNguyenAm.java) | qCode: `x8c45mq` | Cổng 1606
2. **Tên miền đúng (.edu):** [TenMienDung.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/TenMienDung.java) | qCode: `n6Ag5dA` | Cổng 1606
3. **Đảo ngược chuỗi:** [DaoNguocChuoi.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/DaoNguocChuoi.java) | Cổng 1606
4. **Sắp xếp chuỗi theo từ điển:** [SapXepChuoi.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/SapXepChuoi.java) | qCode: `lXo9m21K` | Cổng 2208
5. **Đếm số lần xuất hiện ký tự:** [Dem.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/Dem.java) | qCode: `CVkVQheX` | Cổng 2208
6. **Tìm từ dài nhất và vị trí:** [TimTuDaiNhat.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/TimTuDaiNhat.java) | qCode: `TdOpiEAP` | Cổng 2208
7. **Lọc ký tự xuất hiện trong chuỗi 2:** [LocKyTu.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/LocKyTu.java) | qCode: `uQWRjN4f` | Cổng 2208
8. **Hiệu của hai tập ký tự:** [HieuHaiTapHop.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/HieuHaiTapHop.java) | qCode: `wWTzyRuY` | Cổng 2208
9. **Loại bỏ ký tự đặc biệt, trùng và giữ nguyên thứ tự:** [TachChuoi.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/TachChuoi.java) | qCode: `mhUhFT2v` | Cổng 2208
10. **Sắp xếp chuỗi theo độ dài từ:** [SapXepTheoDoDai.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/SapXepTheoDoDai.java) | qCode: `we3kcWxZ` | Cổng 2208
11. **Đảo ngược từ và Nén RLE chuỗi:** [NenRLE.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Character/NenRLE.java) | qCode: `ji3fQD3Q` | Cổng 2208

---

## 4. DẠNG OBJECT STREAM (Cổng 2209 / 809)
*Dùng `ObjectInputStream` và `ObjectOutputStream` để gửi/nhận đối tượng.*

> [!IMPORTANT]
> **Lưu ý sống còn:**
> 1. Gửi chuỗi bắt đầu PHẢI dùng `out.writeObject(code); out.flush();` (KHÔNG dùng `writeUTF()`).
> 2. Các lớp Model (`Address`, `Customer`, `Laptop`, `Product`, `Student`) phải nằm đúng `package TCP;` ở thư mục gốc `TCP/` và `implements Serializable`.
> 3. Khai báo đúng `serialVersionUID` theo quy định của đề bài.

### Khung code mẫu (Template)
```java
Socket socket = new Socket("203.162.10.109", 2209);
ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

// Gửi mã sinh viên;mã câu hỏi dạng Object chuỗi
out.writeObject("B21DCCN000;qCode");
out.flush();

// Nhận đối tượng từ Server
Student student = (Student) in.readObject();

// Sửa đổi thuộc tính
student.setGpaLetter("A");

// Gửi đối tượng đã sửa lại Server
out.writeObject(student);
out.flush();

in.close(); out.close(); socket.close();
```

### Danh sách 5 bài Object Stream
1. **Sản phẩm (Tính discount từ tổng chữ số nguyên của giá):**
   - Code giải: [SanPham_Discount.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Object/SanPham_Discount.java) | qCode: `151GNZvT` | Cổng 2209
   - Model: [Product.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Product.java) (`serialVersionUID = 20231107L`)
2. **Sinh viên (Quy đổi GPA sang điểm chữ):**
   - Code giải: [SinhVien_GPA.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Object/SinhVien_GPA.java) | qCode: `j5ELZdmS` | Cổng 2209
   - Model: [Student.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Student.java) (`serialVersionUID = 20151107L`)
3. **Laptop / Sản phẩm (Đổi từ đầu-cuối & đảo số lượng):**
   - Code giải: [SanPham_Laptop.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Object/SanPham_Laptop.java) | qCode: `PoFyczA9` | Cổng 2209
   - Model: [Laptop.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Laptop.java) (`serialVersionUID = 20150711L`)
4. **Khách hàng (Chuẩn hóa tên, ngày sinh, sinh username):**
   - Code giải: [KhachHang.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Object/KhachHang.java) | qCode: `6Tw3qHNF` | Cổng 2209
   - Model: [Customer.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Customer.java) (`serialVersionUID = 20170711L`)
5. **Địa chỉ khách hàng (Chuẩn hóa `addressLine` & `postalCode`):**
   - Code giải: [DiaChi.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Object/DiaChi.java) | qCode: `XtWjagNp` | Cổng 809
   - Model: [Address.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/TCP/Address.java) (`serialVersionUID = 20180801L`)
