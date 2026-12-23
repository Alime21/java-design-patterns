package PatternProxy;

import java.util.HashMap;
import java.util.Map;

// Yetki + cache/log vekili (Proxy)
public class ProtectedDocumentProxy implements DocumentService {

    private final DocumentService realService;
    private final Map<String, String> cache = new HashMap<>();

    public ProtectedDocumentProxy(DocumentService realServşce) {
        this.realService = realService;
    }

    @Override
    public String readReport(String docId, String userRole) {
        // 1.Protection Proxy: erişim kontrolü
        if (!"ADMIN".equals(userRole) && !"ANALYST".equals(userRole)) {
            return "Access Denied: You do not have permission to read this report.";
        }

        // 2. Caching Proxy: önbellekleme -> Daha önce çekildiyse tekrar yükleme
        if (cache.containsKey(docId)) {
            System.out.println("[PROXY] Cache hit -> " + docId);
            return cache.get(docId);
        }

        System.out.println("[PROXY] Forwarding to RealSubject -> " + docId);
        String result = realService.readReport(docId, userRole);
        cache.put(docId, result);
        return result;
    }
}
