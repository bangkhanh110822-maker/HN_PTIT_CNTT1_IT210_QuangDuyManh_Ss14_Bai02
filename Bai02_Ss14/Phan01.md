# Phần 1 - Phân tích

## 1) Vì sao Hibernate bắt buộc có `@Id`?
- Mỗi entity phải có khóa chính để Hibernate nhận diện **duy nhất** từng bản ghi.
- Hibernate dùng `@Id` để quản lý vòng đời đối tượng: insert, update, delete, find.
- Nếu không có `@Id`, Hibernate không biết bản ghi nào đang được theo dõi nên báo lỗi: `No identifier specified for entity`.

## 2) Cách cấu hình tên bảng khác tên class
- Dùng annotation `@Table(name = "medicines")` trên class entity.
- Ví dụ class Java là `Medicine` nhưng bảng trong DB sẽ là `medicines`.
- Có thể dùng thêm `@Column(name = "...")` nếu muốn đổi tên cột khác tên thuộc tính.

