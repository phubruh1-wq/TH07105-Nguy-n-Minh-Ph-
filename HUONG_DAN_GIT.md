# Phần 4 - CI/CD: các bước thực hiện

1. Chạy test local (phải PASS):
   mvn clean test

2. Khởi tạo git và commit:
   git init
   git add .
   git commit -m "Initial commit: unit test + CI workflow"
   git branch -M main

3. Tạo repository MỚI (rỗng) trên GitHub, rồi liên kết và push:
   git remote add origin https://github.com/<ten-github>/<ten-repo>.git
   git push -u origin main

4. Vào tab "Actions" trên GitHub -> workflow "Java CI" -> xác nhận dấu tick xanh
   (build + test tự động chạy).

Chạy riêng test Selenium (local):
   mvn test -Dexcluded.groups=none -Dgroups=selenium
