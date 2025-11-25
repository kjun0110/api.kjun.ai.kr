package kr.ai.kjun.api.kakao;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/kakao")
// CORS는 Gateway에서 처리하므로 제거
public class KakaoController {

    /**
     * 카카오 로그인 처리 (모의 데이터)
     * POST /api/auth/kakao
     * 
     * 요청 body: { "code": "카카오 인가 코드" } (선택사항)
     * 응답: { "success": true, "token": "mock_jwt_token_12345", "user": { "id":
     * 123456, "email": "test@example.com", "nickname": "테스트 사용자" } }
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> kakaoLogin(
            @RequestBody(required = false) Map<String, String> request) {
        // 카카오 API 호출 없이 바로 성공 응답 반환
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("token", "mock_jwt_token_" + System.currentTimeMillis());

        Map<String, Object> user = new HashMap<>();
        user.put("id", 123456L);
        user.put("email", "test@example.com");
        user.put("nickname", "테스트 사용자");
        response.put("user", user);

        return ResponseEntity.ok(response);
    }
}
