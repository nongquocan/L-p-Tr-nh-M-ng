# TỔNG HỢP ÔN THI LẬP TRÌNH MẠNG - PHẦN WEB SERVICE (WS)

> **Địa chỉ Web Service (WSDL):** Thường được cung cấp trong đề bài dạng `http://203.162.10.109/.../Service?wsdl`  
> **Cấu trúc thư mục:**
> - `WS/Data/` (Dịch vụ `DataService`)
> - `WS/Character/` (Dịch vụ `CharacterService`)
> - `WS/Object/` (Dịch vụ `ObjectService`)
> - `WS/net/` & `vn/` (Stub sinh từ wsimport)

---

## 1. DẠNG DATASERVICE
*Gọi các phương thức xử lý số hoặc danh sách số qua SOAP Web Service.*

### Khung code mẫu (Template)
```java
DataService_Service service = new DataService_Service();
DataService port = service.getDataServicePort();

String msv = "B21DCCN000", qCode = "qCode";
List<Integer> list = port.getData(msv, qCode);

// Xử lý danh sách số...
List<Integer> result = ...;

port.submitDataIntArray(msv, qCode, result);
```

### Danh sách 11 bài DataService
1. **Phân tích thừa số nguyên tố:** [PTichTSNT.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/PTichTSNT.java) | qCode: `qCode`
2. **Đếm số lần xuất hiện:** [DemSoLanXH.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/DemSoLanXH.java)
3. **Lớn nhỏ thứ k:** [LonNhoThuK.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/LonNhoThuK.java)
4. **Liệt kê ước số:** [LietKeUoc.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/LietKeUoc.java)
5. **Tìm số lớn nhất:** [TimSoLonNhat.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/TimSoLonNhat.java)
6. **Chuyển đổi phân số sang số thập phân:** [FractoDec.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/FractoDec.java)
7. **Thập phân sang Nhị phân:** [DecToBin.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/DecToBin.java)
8. **Chuyển đổi Hệ cơ số 8:** [HeCoSo8.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/HeCoSo8.java)
9. **Loại bỏ trùng nhau trong mảng:** [LoaiBoTrungNhau.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/LoaiBoTrungNhau.java)
10. **Tổng các số:** [TongCacSo.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/TongCacSo.java)
11. **Sắp xếp chẵn lẻ:** [SXChanLe.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Data/SXChanLe.java)

---

## 2. DẠNG CHARACTERSERVICE
*Xử lý chuỗi văn bản qua CharacterService.*

### Khung code mẫu (Template)
```java
CharacterService_Service service = new CharacterService_Service();
CharacterService port = service.getCharacterServicePort();

String msv = "B21DCCN000", qCode = "qCode";
String str = port.requestString(msv, qCode);

// Xử lý chuỗi...
String result = ...;

port.submitCharacterString(msv, qCode, result);
```

### Danh sách 8 bài CharacterService
1. **Sắp xếp chuỗi:** [SapXepChuoi.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/SapXepChuoi.java)
2. **Sắp xếp theo độ dài từ:** [SXTheoLen.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/SXTheoLen.java)
3. **Từ có độ dài Max và Min:** [LenMaxMin.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/LenMaxMin.java) & [LenMaxMin2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/LenMaxMin2.java)
4. **Chuẩn hoá chuỗi:** [ChuanHoaChuoi.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/ChuanHoaChuoi.java)
5. **Đảo ngược chuỗi:** [DaoNguoc.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/DaoNguoc.java)
6. **Nhóm từ theo nguyên âm:** [NhomTuTheoNguyenAm.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/NhomTuTheoNguyenAm.java)
7. **Xoay vòng ký tự:** [XoayVongKyTu.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Character/XoayVongKyTu.java)

---

## 3. DẠNG OBJECTSERVICE
*Xử lý đối tượng hoặc danh sách đối tượng qua ObjectService.*

### Khung code mẫu (Template)
```java
ObjectService_Service service = new ObjectService_Service();
ObjectService port = service.getObjectServicePort();

String msv = "B21DCCN000", qCode = "qCode";
List<Customer> list = (List<Customer>) port.requestListCustomer(msv, qCode);

// Lọc hoặc chỉnh sửa danh sách...
List<Customer> ans = new ArrayList<>();
...

port.submitListCustomer(msv, qCode, ans);
```

### Danh sách 9 bài ObjectService
1. **Quản lý sinh viên:** [QuanLySinhVien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLySinhVien.java)
2. **Quản lý sản phẩm:** [QuanLySanPham.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLySanPham.java)
3. **Phân loại học lực:** [PhanLoaiHocLuc.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/PhanLoaiHocLuc.java)
4. **Quản lý nhân viên:** [QuanLyNhanVien.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLyNhanVien.java) & [QuanLyNhanVien2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLyNhanVien2.java)
5. **Quản lý khách hàng:** [QuanLyKhachHang.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLyKhachHang.java) (Dùng `Customer`)
6. **Quản lý khách hàng Y:** [QuanLyKhachHangY.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLyKhachHangY.java) (Dùng `CustomerY`)
7. **Quản lý dự án:** [QuanLyDuAn.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/QuanLyDuAn.java)
8. **Quản lý đơn hàng:** [DonHang2.java](file:///d:/ABC/INT1433_LAP_TRINH_MANG_HK20241-main/WS/Object/DonHang2.java)
