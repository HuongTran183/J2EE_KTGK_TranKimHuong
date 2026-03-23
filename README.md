# Course Registration Application

Ung dung Spring Boot cho phep sinh vien dang ky hoc phan.

## Tinh nang da co
- Quan ly du lieu `Student`, `Role`, `Category`, `Course`, `Enrollment` voi JPA.
- Trang Home (`/` hoac `/home`) hien thi danh sach hoc phan.
- Phan trang tai Home: 5 hoc phan moi trang.
- CRUD hoc phan cho khu vuc admin:
  - `GET /admin/courses` (danh sach)
  - `GET /admin/courses/new` + `POST /admin/courses` (tao moi)
  - `GET /admin/courses/{id}/edit` + `POST /admin/courses/{id}` (cap nhat)
  - `POST /admin/courses/{id}/delete` (xoa)
- Dang ky tai khoan sinh vien (`/register`) voi cac truong `username`, `password`, `email`; role mac dinh la `STUDENT`.
- Dang nhap (`/login`) bang username/password, dang nhap thanh cong chuyen ve `/home`.
- Phan quyen Spring Security:
  - `/admin/**` chi `ADMIN`
  - `/courses` tat ca nguoi dung
  - `/enroll/**` chi `STUDENT`
- Tu dong seed du lieu mau khi DB trong (co tai khoan demo admin/student).
- Tim kiem hoc phan theo ten tren thanh header (`keyword`) va hien thi dung ket qua chua tu khoa.

## Tai khoan demo
- ADMIN: `admin01` / `123456`
- STUDENT: `student01` / `123456`

## Cau hinh
File `src/main/resources/application.properties` dang su dung:
- MySQL: `jdbc:mysql://localhost:3306/course_registration`
- User: `root`
- Port ung dung: `8081`

## Chay nhanh
```powershell
cd D:\CourseRegistration_TranKimHuong
.\mvnw.cmd spring-boot:run
```

Mo trinh duyet:
- `http://localhost:8081/`
- `http://localhost:8081/home?page=0`
- `http://localhost:8081/courses`
- `http://localhost:8081/courses?keyword=java`
- `http://localhost:8081/admin/courses`
- `http://localhost:8081/enroll/my`

## Chay test
```powershell
cd D:\CourseRegistration_TranKimHuong
.\mvnw.cmd test -DskipTests=false
```

## Cac file chinh
- `src/main/java/com/example/courseregistration_trankimhuong/config/SecurityConfig.java`
- `src/main/java/com/example/courseregistration_trankimhuong/service/CustomUserDetailsService.java`
- `src/main/java/com/example/courseregistration_trankimhuong/service/AuthService.java`
- `src/main/java/com/example/courseregistration_trankimhuong/controller/AuthController.java`
- `src/main/java/com/example/courseregistration_trankimhuong/controller/AdminCourseController.java`
- `src/main/java/com/example/courseregistration_trankimhuong/controller/EnrollController.java`
- `src/main/resources/templates/auth/login.html`
- `src/main/resources/templates/auth/register.html`
- `src/main/resources/templates/home.html`
- `src/main/resources/templates/admin/courses/list.html`
- `src/main/resources/templates/admin/courses/form.html`
