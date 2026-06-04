Phần 1 - Phân tích logic

Nguyên nhân khiến người dùng phải đăng nhập lại chỉ sau khoảng 30 giây nằm ở dòng cấu hình thời gian hết hạn của Access Token:

private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);
Phân tích
TimeUnit.SECONDS.toMillis(30) chuyển đổi 30 giây sang mili giây.
Kết quả:
30 * 1000 = 30000 ms

Do đó token được tạo với thời gian sống:

Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);

Nghĩa là:

expiryDate = thời điểm hiện tại + 30000 ms

=> Token sẽ hết hạn sau 30 giây.

Khi người dùng gửi request sau thời điểm này:

Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);

JWT sẽ phát hiện token đã hết hạn và ném ra exception, làm cho:

validateToken(token)

trả về:

false

Hệ thống sẽ yêu cầu người dùng đăng nhập lại.

So sánh với yêu cầu nghiệp vụ
| Yêu cầu nghiệp vụ | Cấu hình hiện tại |
| ----------------- | ----------------- |
| 15 phút           | 30 giây           |
| 900 giây          | 30 giây           |
| 900000 ms         | 30000 ms          |


Token hiện tại chỉ tồn tại:

30 / 900 = 1/30 thời gian yêu cầu

Do đó người dùng liên tục bị đăng xuất và phải đăng nhập lại.