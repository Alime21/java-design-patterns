public class RealDocumentService implements DocumentService {
    
    @Override
    public String readReport(String docId, String userRole) {
        // AĞ / DB / Ağır hesaplama simülasyonu
        simulationHeavyLoad();
        return "REPORT[" + docId + "] - Confidential Financial Data";
    }

    private void simulationHeavyLoad() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }    
}