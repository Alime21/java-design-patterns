package PatternProxy;

public class ProxyMain {
    public static void main(String[] args) {

        DocumentService service = new ProtectedDocumentProxy(new RealDocumentService());

        System.out.println(service.readReport("Q4-2026", "INTERN"));   // Reddedilir
        System.out.println(service.readReport("Q4-2026", "ANALYST"));  // İlk çağrı: yüklenir
        System.out.println(service.readReport("Q4-2026", "ANALYST"));  // İkinci çağrı: cache'ten gelir


        // -----------------------------------------------------------
        
        DocumentService realService = new RealDocumentService();
        DocumentService proxyService = new ProtectedDocumentProxy(realService);

        // Kullanıcı rolleri
        String adminRole = "ADMIN";
        String analystRole = "ANALYST";
        String guestRole = "GUEST";

        // Admin kullanıcı raporu okuma
        System.out.println(proxyService.readReport("DOC123", adminRole));
        System.out.println(proxyService.readReport("DOC123", adminRole)); // Cache hit

        // Analyst kullanıcı raporu okuma
        System.out.println(proxyService.readReport("DOC456", analystRole));
        System.out.println(proxyService.readReport("DOC456", analystRole)); // Cache hit

        // Guest kullanıcı raporu okuma (erişim reddedildi)
        System.out.println(proxyService.readReport("DOC789", guestRole));
    }
    
}
