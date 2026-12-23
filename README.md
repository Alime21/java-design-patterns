# Software Design Patterns in Java 

Bu repo, Nesne Yönelimli Programlama (OOP) ilkelerine sadık kalarak sık karşılaşılan mimari problemleri çözmek, kodun esnekliğini artırmak ve bağımlılıkları yönetmek amacıyla uygulanan **Tasarım Desenleri (Design Patterns)** örneklerini içerir.

---

## 1. Strategy Pattern (Strateji Deseni)

> **Kategori:** Davranışsal (Behavioral)  
> **Temel Amaç:** Bir işi yapmanın birden fazla yolu olduğunda, bu algoritmaları ayrı sınıflara paketleyip çalışma anında (runtime) dinamik olarak değiştirilebilir kılmak.

### 📌 Senaryo & Problem
Bir e-ticaret ödeme sistemi düşünelim. Sepetteki ürünler onaylandığında kullanıcı farklı yöntemlerle ödeme yapmak isteyebilir:
* Kredi Kartı
* PayPal
* Kripto Para

#### ❌ Kötü Tasarım (Anti-pattern)
`PaymentService` adında dev bir sınıf açıp içinde `if-else` veya `switch-case` bloklarıyla `if (type == CREDIT_CARD)` şeklinde dallanmak:
* **Open/Closed Prensibi İhlali:** Yarın sisteme *Apple Pay* eklendiğinde var olan sınıfı açıp kodları değiştirmek gerekir.
* **Single Responsibility Prensibi İhlali:** Farklı sağlayıcıların API çağrıları, komisyon hesapları ve validasyonları tek bir sınıfta birbirine karışır.

#### ✅ Strategy Deseni Çözümü
Değişen davranış (ödeme yapma algoritması) `PaymentStrategy` isimli bir interface arkasına gizlenir. `ShoppingCart` (Context) sınıfı somut sınıflara değil, sadece bu arayüze bağımlı olur. Kullanıcı ödeme yöntemini çalışma anında `setPaymentStrategy(...)` ile değiştirir.

### 🏗️ Sınıf Rolleri
1. **Strategy (`PaymentStrategy`):** Algoritmaların uyması gereken ortak arayüz sözleşmesi (`pay(amount)`).
2. **Concrete Strategy (`CreditCardPayment`, `PayPalPayment`, `CryptoPayment`):** Kendi verisini tutup algoritmayı somutlaştıran sınıflar.
3. **Context (`ShoppingCart`):** Seçilen stratejiyi bünyesinde barındıran ve ödeme işini bu stratejiye delege eden sınıf.
4. **Client (`Main`):** Somut stratejiyi seçip Context'e enjekte eden ve akışı başlatan istemci.

---

## 2. Observer Pattern (Gözlemci Deseni)

> **Kategori:** Davranışsal (Behavioral)  
> **Temel Amaç:** Bir nesnede meydana gelen durum değişikliğini, onu takip eden tüm bağımlı nesnelere otomatik olarak bildiren bire-çok (one-to-many / publish-subscribe) ilişki kurmak.

### 📌 Senaryo & Problem
Bir YouTube kanalı ya da e-ticaretteki stok bildirim sistemini ele alalım. Kanalda yeni bir video yayınlandığında abone olan kullanıcılara anında haber verilmelidir.

#### ❌ Kötü Tasarım (Anti-pattern)
* **Polling (Sürekli Sorgulama):** Kullanıcıların her 5 saniyede bir kanala gidip *"Yeni video var mı?"* diye sorması (aşırı kaynak tüketimi).
* **Tight Coupling (Sıkı Bağımlılık):** `YoutubeChannel` sınıfının içinde `EmailUser`, `SmsUser` gibi somut sınıfları tek tek referans verip bir liste tutması. Yeni bir bildirim kanalı (ör. Telegram botu) geldiğinde kanal kodunun baştan yazılması gerekir.

#### ✅ Observer Deseni Çözümü
* **Subject (Yayıncı - `YoutubeChannel`):** Sadece kendisine kayıtlı `Observer` listesini tutar. Yeni video yüklendiğinde listedeki herkesin `update(...)` metodunu döngüyle tetikler.
* **Observer (Dinleyici - `Observer`):** Bildirim alma sözleşmesidir (`update(title)`).
* **Concrete Observers (`EmailSubscriber`, `MobileAppSubscriber`):** Mesaj geldiğinde kendi işini (mail atma, push bildirim basma) yapan sınıflardır. Yayıncı, bildirimin nasıl iletildiğiyle ilgilenmez.

### 🏗️ Sınıf Rolleri
1. **Subject Interface (`Subject`):** Abone kaydı, silme ve bildirim sözleşmesi.
2. **Concrete Subject (`YoutubeChannel`):** Takip edilen durumu saklayan ve değişim anında listedeki tüm aboneleri haberdar eden yayıncı sınıf.
3. **Observer Interface (`Observer`):** Bildirimleri yakalamak için tanımlanan ortak dinleyici arayüzü (`update(title)`).
4. **Concrete Observer (`EmailSubscriber`, `MobileAppSubscriber`):** Haberi aldığında kendi bildirim yöntemini (mail, push vb.) çalıştıran somut sınıflar.
---

## 3. Decorator Pattern (Dekoratör Deseni)

> **Kategori:** Yapısal (Structural)  
> **Temel Amaç:** Mevcut nesnelerin kodunu değiştirmeden veya kalıtım (inheritance) yoluyla sınıf patlamasına yol açmadan, çalışma anında (runtime) nesnelere dinamik olarak yeni sorumluluklar ve davranışlar eklemek.

### 📌 Senaryo & Problem
Bir kahve dükkanı sipariş sistemi (Starbucks modeli) düşünelim. Müşteri temel bir kahve (Espresso, Filtre Kahve) seçtikten sonra üzerine çeşitli ek malzemeler ekletmek isteyebilir:
* Süt
* Karamel Şurubu
* Çikolata Sosu (Mocha)
* Fındık Şurubu

#### ❌ Kötü Tasarım (Anti-pattern - Sınıf Patlaması / Class Explosion)
Her varyasyon için kalıtım (`extends`) kullanarak ayrı bir alt sınıf türetmeye çalışmak:
* `EspressoWithMilk`
* `EspressoWithMilkAndCaramel`
* `FilterCoffeeWithMochaAndMilk`
* Malzeme ve kahve çeşitleri arttıkça onlarca/yüzlerce kombinasyonel sınıf oluşur; kod yönetilemez ve katı hale gelir.

#### ✅ Decorator Deseni Çözümü (Composition over Inheritance)
Temel bileşen (`Espresso`) bir çekirdek nesne olarak kalır. Ek malzemeler ise bu nesneyi bir **soğan kabuğu veya matruşka bebek gibi katman katman sarmalayan (wrap eden)** dekoratörlerdir. 

Dekoratör sınıfı (`BeverageDecorator`), sarmaladığı nesneyle **aynı arayüzü (`Beverage`) uygular (implements)** ve içinde bir `Beverage` referansı barındırır. Bu sayede sarmalanmış nesne de dışarıdan hâlâ bir kahve gibi davranır ve istenen sayıda dekoratör ardı ardına zincirlenebilir.

### 🏗️ Sınıf Rolleri
1. **Component Interface (`Beverage`):** Hem çekirdek kahvelerin hem de dekoratörlerin paylaştığı ortak sözleşme (`getDescription()`, `getCost()`).
2. **Concrete Component (`Espresso`, `FilterCoffee`):** Üzerine ek özellikler eklenebilen temel, somut sınıflar.
3. **Decorator (`BeverageDecorator`):** `Component` arayüzünü uygulayan ve bünyesinde sarmalanacak bir `Component` referansı barındıran soyut köprü sınıf.
4. **Concrete Decorator (`MilkDecorator`, `CaramelDecorator`):** Çekirdek nesneye çalışma anında ek maliyet ve yeni açıklamalar kazandıran somut sarmalayıcı sınıflar.

---

## 4. Factory Patterns (Fabrika Desenleri)

> **Kategori:** Yaratımsal (Creational)  
> **Temel Felsefe:** Doğrudan `new` anahtar kelimesiyle nesne oluşturmak, istemciyi somut sınıflara sıkı sıkıya bağlar (Tight Coupling). Değişen nesne yaratım süreçlerini değişmeyen iş kurallarından soyutlamak gerekir.

Nesne yaratımının yönetimi projelerin ölçeğine ve gereksinimlerine göre 3 aşamalı bir mimari evrimle ele alınır:

---

### A. Simple Factory (Basit Fabrika)
* **Amaç:** Kod içine dağılmış `new` çağrılarını tek bir merkezi sınıfa taşımak.
* **Mekanizma:** `switch-case` veya `if-else` blokları içeren statik bir yardımcı metot (`TransportFactory.createTransport(type)` veya `SimplePizzaFactory.createPizza(type)`) aracılığıyla istemciye arayüz tipinde somut ürün döner.
* **Durum:** Resmi bir Gang of Four (GoF) deseni değildir; kod kalitesini artıran yaygın bir programlama alışkanlığıdır (idiom).

---

### B. Factory Method Pattern (Fabrika Metodu Deseni - GoF)

> **GoF Tanımı:** *"Nesne oluşturmak için bir arayüz tanımlar, ancak hangi sınıfın örnekleneceğine alt sınıfların karar vermesine izin verir. Factory Method, bir sınıfın örneklemeyi alt sınıflara ertelemesini sağlar."*

#### 📌 Senaryo & Problem
Pizza dükkanının New York (`NYPizzaStore`) ve Chicago (`ChicagoPizzaStore`) gibi farklı bölgelerde şubeler açması.
* Her iki şubede de sipariş karşılama, fırınlama, dilimleme ve kutulama akışı aynıdır.
* Ancak New York şubesi ince hamurlu pizza (`NYStyleCheesePizza`), Chicago şubesi ise kalın hamurlu pizza (`ChicagoStyleCheesePizza`) üretmek zorundadır.

#### ❌ Kötü Tasarım (Anti-pattern)
`orderPizza` metodunun içinde tüm bölgesel varyasyonları devasa `if-else` bloklarıyla kontrol etmeye çalışmak veya her yeni şube için tüm sipariş akışını baştan yazmak.

#### ✅ Factory Method Çözümü (Kalıtım / Inheritance)
* Üst sınıf (`PizzaStore`), sipariş sürecini (`orderPizza`) sabit tutar; fakat pizzayı oluşturan metodu soyut tanımlar: `abstract Pizza createPizza(String item);`.
* Hangi somut pizzanın `new` edileceği kararı, bu metodu ezen alt sınıflara (`NYPizzaStore`, `ChicagoPizzaStore`) devredilir.
* **Dependency Inversion Principle (DIP):** Hem üst seviye dükkan sınıfı hem de alt sınıflar somut implementasyonlara değil, soyut `Pizza` sınıfına bağımlı hale gelir.

#### 🏗️ Sınıf Rolleri
1. **Product (`Pizza`):** Fabrika metodunun ürettiği nesnelerin ortak soyut sınıfı/arayüzü.
2. **Concrete Product (`NYStyleCheesePizza`, `ChicagoStyleCheesePizza`):** Arayüzü uygulayan gerçek nesneler.
3. **Creator (`PizzaStore`):** Sipariş akışını yöneten ve soyut fabrika metodunu (`createPizza`) barındıran temel sınıf.
4. **Concrete Creator (`NYPizzaStore`, `ChicagoPizzaStore`):** Fabrika metodunu ezerek ilgili somut ürünü üreten alt sınıflar.

---

### C. Abstract Factory Pattern (Soyut Fabrika Deseni - GoF)

> **GoF Tanımı:** *"Birbiriyle ilişkili veya bağımlı nesne ailelerini, somut sınıflarını belirtmeden oluşturmak için bir arayüz sağlar."*

#### 📌 Senaryo & Problem
Farklı şubelerin pizzalarında kullandığı malzemelerin (Hamur, Sos, Peynir) standart ve birbiriyle uyumlu olmasının sağlanması. 
* New York: İnce hamur (`ThinCrustDough`), Marinara sos (`MarinaraSauce`), Reggiano peynir (`ReggianoCheese`).
* Malzemelerin tek tek elle seçilmesi kombinasyon hatalarına ve kalite uyumsuzluklarına yol açar.

#### ❌ Kötü Tasarım (Anti-pattern)
Her pizza sınıfının constructor'ına onlarca parametre geçmek veya pizzanın kendi içinde rastgele malzemeleri doğrudan `new` etmesi.

#### ✅ Abstract Factory Çözümü (Bileşim / Composition)
* Birbiriyle uyumlu ürün grubunu tek çatı altında toplayan bir fabrika arayüzü tanımlanır (`PizzaIngredientFactory`). Bu arayüz birden fazla yaratım metodu barındırır: `createDough()`, `createSauce()`, `createCheese()`.
* Bölgesel malzeme aileleri somut fabrikalarda (`NYPizzaIngredientFactory`) paketlenir.
* `CheesePizza` sınıfı artık malzemeyi doğrudan seçmez; içine enjekte edilen malzeme fabrikasına (`PizzaIngredientFactory`) sorarak malzemelerini temin eder (`dough = ingredientFactory.createDough()`).

#### 🏗️ Sınıf Rolleri
1. **Abstract Factory (`PizzaIngredientFactory`):** Birbiriyle ilişkili nesneler ailesini üretmek için tanımlanan fabrika arayüzü.
2. **Concrete Factory (`NYPizzaIngredientFactory`):** Belirli bir bölgeye/temaya ait somut malzeme ailesini üreten fabrika sınıfı.
3. **Abstract Product (`Dough`, `Sauce`, `Cheese`):** Ürün ailesini oluşturan bileşenlerin temel arayüzleri.
4. **Concrete Product (`ThinCrustDough`, `MarinaraSauce`, `ReggianoCheese`):** Belirli aileye ait somut bileşen sınıfları.
5. **Client (`CheesePizza` / `PizzaStore`):** Yalnızca `Abstract Factory` ve `Abstract Product` arayüzlerini kullanarak çalışan tüketici.

---

### ⚖️ Factory Method vs. Abstract Factory Karşılaştırması

| Kriter | Factory Method | Abstract Factory |
| :--- | :--- | :--- |
| **Temel Mekanizma** | **Kalıtım (Inheritance):** Nesne üretim kararı alt sınıfların ezdiği (`override`) metoda bırakılır. | **Bileşim (Composition):** Nesne üretiminden sorumlu fabrika nesnesi başka bir nesneye enjekte edilir. |
| **Üretilen Nesne** | Tek bir ürün (`Pizza`). | Birbiriyle ilişkili **ürün ailesi** (`Dough`, `Sauce`, `Cheese`). |
| **Genişleme Odağı** | Yeni ürün çeşitleri türetmeye odaklanır. | Yeni ürün aileleri (ör. Chicago malzeme paketi) eklemeye odaklanır. |

---

## 5. Singleton Pattern (Tek Nesne Deseni)

> **Kategori:** Yaratımsal (Creational)  
> **Temel Amaç:** Bir sınıfın JVM (Java Virtual Machine) yaşam döngüsü boyunca yalnızca tek bir örneğinin (instance) var olmasını garanti altına almak ve bu nesneye küresel bir erişim noktası sağlamak.

### 📌 Senaryo & Problem
Veritabanı bağlantı havuzları (`DatabaseConnection`), loglama mekanizmaları (`Logger`) veya donanım sürücüleri gibi pahalı kaynakların yönetimi.

#### ❌ Kötü Tasarım (Anti-pattern)
İhtiyaç duyulan her sınıfta `new DatabaseConnection()` çağrısı yapmak:
* Gereksiz bellek kullanımı ve veritabanı soket sınırlarının tükenmesi.
* Paylaşılan kaynaklar üzerinde eşzamanlılık (concurrency) ve durum tutarsızlığı problemleri.

#### ✅ Singleton Çözümü
Constructor `private` yapılarak sınıfın dışarıdan örnekelenmesi engellenir. Sınıf kendi içinde `static` bir referans tutar ve `getInstance()` metodu aracılığıyla herkese bellekteki aynı tek örneği döner.

### 🏗️ Temel Bileşenler
1. **Private Constructor:** `new` anahtar kelimesiyle dışarıdan nesne türetilmesini engeller.
2. **Static Instance Variable:** Üretilen tek nesneyi bellekte (metaspace/static alanda) tutar.
3. **Global Access Method (`getInstance()`):** Nesneye ihtiyaç duyulduğunda onu temin eden veya ilk seferinde üreten statik erişim metodu.

---

## 6. Command Pattern (Komut Deseni)

> **Kategori:** Davranışsal (Behavioral)  
> **Temel Amaç:** Bir isteği bir nesne olarak kapsüllemek (encapsulate); böylece istemcileri farklı isteklerle parametrelendirmek, istekleri sıraya dizmek/kaydetmek ve geri alınabilir (undo) işlemler sunmak.

### 📌 Senaryo & Problem
Farklı cihazları (Işık, Garaj Kapısı, Müzik Sistemi) tek bir merkezden kontrol eden akıllı ev kumandası.

#### ❌ Kötü Tasarım (Anti-pattern)
Kumandanın her cihaz sınıfını (`Light`, `GarageDoor`) doğrudan bilmesi ve buton metotlarının içine donanımlara özel metot çağrılarını gömmesi:
* Kumanda ile cihazlar arasında yüksek bağlılık (Tight Coupling) oluşur.
* Yeni bir cihaz eklendiğinde kumandanın kaynak kodunu değiştirmek gerekir (OCP ihlali).
* İşlemleri geri almak (Undo) veya komut geçmişi tutmak imkansız hale gelir.

#### ✅ Command Çözümü
İş istekleri ortak bir arayüzü (`Command`) uygulayan nesneler haline getirilir. Kumanda (Invoker) yalnızca `execute()` ve `undo()` metotlarını bilir; alıcının (Receiver) kim olduğunu veya işin nasıl yapıldığını bilmez.

### 🏗️ Sınıf Rolleri
1. **Command Interface (`Command`):** Eylemin çalıştırılması (`execute`) ve geri alınması (`undo`) için ortak sözleşme.
2. **Concrete Command (`LightOnCommand`, `GarageDoorOpenCommand`):** Alıcı nesneyi içinde tutan ve komut tetiklendiğinde alıcının ilgili metodunu çağıran sınıf.
3. **Receiver (`Light`, `GarageDoor`):** İsteğin yerine getirilmesi için gerekli asıl iş mantığını barındıran hedef cihaz.
4. **Invoker (`RemoteControl`):** Komut nesnelerini üzerinde barındıran ve kullanıcı etkileşimiyle onları tetikleyen çağırıcı.
5. **Client (`Main`):** Alıcıları ve komutları üretip Invoker üzerine yerleştiren istemci.

---

## 7. Adapter Pattern (Adaptör Deseni)

> **Kategori:** Yapısal (Structural)  
> **Temel Amaç:** Bir sınıfın arayüzünü, istemcinin beklediği başka bir arayüze dönüştürerek uyumsuz arayüzlere sahip sınıfların birlikte çalışmasını sağlamak.

### 📌 Senaryo & Problem
Mevcut e-ticaret sisteminin standart `PaymentProcessor` (`processPayment`) arayüzü ile çalışması, ancak entegre edilmek istenen 3. parti ödeme kütüphanesinin (`StripeAPI`) farklı bir metot imzasına (`makeCharge`) sahip olması.

#### ❌ Kötü Tasarım (Anti-pattern)
Dış kütüphanenin metot isimlerini kullanabilmek için mevcut sistemin çekirdek kodlarını değiştirmek veya her yere `if-else` kontrolleri eklemek.

#### ✅ Adapter Çözümü (Object Adapter - Composition)
Sistemin beklediği hedef arayüzü (`PaymentProcessor`) uygulayan ve bünyesinde uyumsuz nesneyi (`StripeAPI`) barındıran bir aracı sınıf (`StripeAdapter`) yazılır. İstemci standart metodunu çağırdığında adaptör bu isteği arka planda dış kütüphanenin metoduna tercüme eder.

### 🏗️ Sınıf Rolleri
1. **Target Interface (`PaymentProcessor`):** İstemcinin kullandığı ve beklediği standart arayüz.
2. **Adaptee (`StripeAPI`):** Sisteme entegre edilmek istenen ancak arayüzü uyumsuz olan mevcut/harici sınıf.
3. **Adapter (`StripeAdapter`):** `Target` arayüzünü uygulayan ve `Adaptee` nesnesini sarmalayarak metot dönüşümünü yapan çevirici sınıf.
4. **Client (`Main`):** Yalnızca `Target` arayüzü üzerinden işlem yapan istemci.

---

## 8. Facade Pattern (Ön Yüz Deseni)

> **Kategori:** Yapısal (Structural)  
> **Temel Amaç:** Karmaşık bir alt sistemdeki bir grup arayüze tek ve birleşik bir üst seviye arayüz sağlayarak alt sistemin kullanımını kolaylaştırmak.

### 📌 Senaryo & Problem
Bir ev sinema sisteminde film izlemek için ışıkların kısılması, projeksiyonun açılması, surround ses sisteminin ayarlanması ve medya oynatıcının başlatılması gibi bir dizi bağımlı işlemin sırasıyla yürütülmesi.

#### ❌ Kötü Tasarım (Anti-pattern)
İstemcinin (`Main`) tüm alt sistem cihazlarını ayrı ayrı tanıması ve her işlemde onlarca metot çağrısını doğru sırayla manuel olarak yönetmesi (High Coupling).

#### ✅ Facade Çözümü (Principle of Least Knowledge / En Az Bilgi İlkesi)
Tüm alt sistem nesnelerini bünyesinde barındıran ve karmaşık başlatma/kapatma adımlarını tek bir çatı altında orkestre eden bir `HomeTheaterFacade` sınıfı oluşturulur. İstemci yalnızca `watchMovie()` ve `endMovie()` metotlarını bilir; gerektiğinde alt sistem sınıflarına doğrudan erişim de kısıtlanmaz.

### 🏗️ Sınıf Rolleri
1. **Facade (`HomeTheaterFacade`):** Hangi alt sistem sınıflarının hangi sırayla çağrılacağını bilen ve istemciye sadeleştirilmiş metotlar sunan ön yüz sınıfı.
2. **Subsystem Classes (`TheaterLights`, `Projector`, `SoundSystem`, `StreamingPlayer`):** Asıl işlevleri yerine getiren, Facade sınıfından habersiz bağımsız bileşenler.
3. **Client (`Main`):** Alt sistemlerle doğrudan muhatap olmak yerine Facade arayüzünü kullanan istemci.

---

### ⚖️ Adapter vs. Facade Farkı
* **Adapter:** Mevcut bir arayüzü **değiştirerek / dönüştürerek** uyumsuz iki yapıyı birbirine bağlar (1'e 1 dönüşüm).
* **Facade:** Karmaşık bir arayüzler topluluğunu **sadeleştirerek** yeni ve basit bir giriş kapısı sunar (Çoktan 1'e sadeleştirme).

---

## 9. Template Method Pattern (Şablon Metot Deseni)

> **Kategori:** Davranışsal (Behavioral)  
> **Temel Amaç:** Bir metot içerisinde bir algoritmanın iskeletini tanımlamak ve bazı adımların gerçekleştirilmesini alt sınıflara bırakmak. Alt sınıfların, algoritmanın genel yapısını ve adım sırasını değiştirmeden belirli adımları yeniden tanımlamasına olanak tanır.

### 📌 Senaryo & Problem
Çay (`Tea`) ve Kahve (`Coffee`) hazırlama süreçlerinin modellenmesi. Her iki içecekte de su kaynatma ve fincana dökme adımları aynıyken; demleme ve çeşni (limon/süt) ekleme adımları farklılık gösterir.

#### ❌ Kötü Tasarım (Anti-pattern)
Her içecek sınıfında ortak adımları tekrar tekrar yazmak (kod tekrarı / code duplication) ve algoritma adımlarının sırasını koruyamamak.

#### ✅ Template Method Çözümü (Inheritance & Hollywood Principle)
* Soyut üst sınıfta (`CaffeineBeverage`) algoritmanın akışını belirleyen `final void prepareRecipe()` şablon metodu tanımlanır.
* Ortak adımlar (`boilWater`, `pourInCup`) üst sınıfta yazılır; değişen adımlar (`brew`, `addCondiments`) `abstract` bırakılarak alt sınıflara (`Tea`, `Coffee`) devredilir.
* İsteğe bağlı adımlar için alt sınıfların ezebileceği **Hook (Kanca)** metotlar (`customerWantsCondiments`) sağlanır.

### 🏗️ Sınıf Rolleri
1. **Abstract Class (`CaffeineBeverage`):** Algoritmanın iskeletini tutan `final` şablon metodunu ve soyut/kanca adımları barındıran temel sınıf.
2. **Concrete Classes (`Coffee`, `Tea`):** Soyut adımları kendi iş kurallarına göre dolduran alt sınıflar.
3. **Client (`Main`):** Şablon metodu çağırarak süreci başlatan istemci.

---

### ⚖️ Strategy vs. Template Method Farkı
* **Template Method:** **Kalıtım (`extends`)** ile algoritmanın *belirli adımlarını* özelleştirir.
* **Strategy:** **Bileşim (`HAS-A`)** ile algoritmanın *tamamını* çalışma anında değiştirir.

---

## 10. Iterator Pattern (Yineleyici Deseni)

> **Kategori:** Davranışsal (Behavioral)  
> **Temel Amaç:** Bir koleksiyonun (dizi, liste, ağaç vb.) altta yatan temsilini/iç yapısını açığa çıkarmadan elemanlarına sıralı olarak erişmek.

### 📌 Senaryo & Problem
Bir çalma listesinde (`Playlist`) şarkıların tutulması ve istemcinin bu şarkıları sırayla gezmesi.

#### ❌ Kötü Tasarım (Anti-pattern)
İstemcinin koleksiyonun veri yapısına (`String[]`, `ArrayList`, `Set` vb.) göre farklı döngü ve erişim mantıkları yazması; koleksiyon yapısı değiştiğinde gezinme kodlarının kırılması.

#### ✅ Iterator Çözümü
Gezinme mantığı ayrı bir `Iterator` nesnesine ayrılır. Tüm koleksiyonlar ortak `hasNext()` ve `next()` arayüzü üzerinden dolaşılır; istemci koleksiyonun iç yapısına bağımlı kalmaz.

### 🏗️ Sınıf Rolleri
1. **Iterator Interface (`Iterator<T>`):** Eleman var mı (`hasNext()`) ve sıradaki eleman nedir (`next()`) sözleşmesini tanımlar.
2. **Concrete Iterator (`SongIterator`):** Mevcut gezinme konumunu (`position`) tutan ve geçiş mantığını işleten sınıf.
3. **Aggregate / Collection (`Playlist`):** Veriyi barındıran ve kendine uygun bir `Iterator` üreten (`createIterator()`) sınıf.
4. **Client (`Main`):** İç yapı detaylarını bilmeden `Iterator` arayüzü ile elemanları gezen istemci.

---

## 11. Composite Pattern (Bileşik Deseni)

> **Kategori:** Yapısal (Structural)  
> **Temel Amaç:** Nesneleri ağaç yapıları şeklinde oluşturarak parça-bütün (part-whole) hiyerarşilerini temsil etmek; istemcilerin tekil nesnelerle nesne bileşimlerini aynı şekilde kullanabilmesini sağlamak.

### 📌 Senaryo & Problem
Dosya ve klasörlerden oluşan bir dizin ağacının modellenmesi. Klasörlerin içinde hem tekil dosyalar hem de başka alt klasörler bulunabilir.

#### ❌ Kötü Tasarım (Anti-pattern)
İstemcinin nesnenin tipini (`instanceof` vb.) kontrol ederek tekil eleman ve grup eleman için ayrı kod akışları yazması; ağaç derinleştikçe gezinme ve hesaplama mantığının karmaşıklaşması.

#### ✅ Composite Çözümü
Hem tekil eleman (`File`) hem de grup elemanı (`Folder`) ortak `FileSystemComponent` arayüzünü uygular. `Folder` sınıfı içinde `List<FileSystemComponent>` tutar ve çağrılan işlemleri (`showDetails`, `getSize`) alt bileşenlerine özyinelemeli (recursive) olarak devreder.

### 🏗️ Sınıf Rolleri
1. **Component (`FileSystemComponent`):** Hem tekil (Leaf) hem de bileşik (Composite) nesneler için ortak arayüz.
2. **Leaf (`File`):** Ağacın en uçtaki, alt bileşeni olmayan tekil elemanı.
3. **Composite (`Folder`):** Alt `FileSystemComponent` nesnelerini bünyesinde barındıran, ekleme/çıkarma yapabilen ve işlemleri çocuklarına delege eden grup sınıfı.
4. **Client (`Main`):** Tekil veya bileşik yapıyı ayırt etmeksizin ortak arayüz üzerinden kullanan istemci.

---

## 12. State Pattern (Durum Deseni)

> **Kategori:** Davranışsal (Behavioral)  
> **Temel Amaç:** Bir nesnenin iç durumu (`currentState`) değiştiğinde davranışını da değiştirmek; dışarıdan aynı metotlar çağrılırken nesnenin bulunduğu duruma göre farklı tepkiler üretmek.

### 📌 Senaryo & Problem
Kalan bardak sayısına ve para/seçim sırasına göre davranışı değişen bir kahve makinesi (`CoffeeMachine`).

#### ❌ Kötü Tasarım (Anti-pattern)
Durumları sayı veya bayrak (`enum`/`int`) değişkenleriyle tutup her metodun (`insertCoin`, `selectCoffee`, `refill`) içine iç içe `if-else` / `switch` blokları yazmak; yeni bir durum eklendiğinde tüm metotların kırılgan hale gelmesi.

#### ✅ State Çözümü
Her durum (`IdleState`, `CoinInsertedState`, `OutOfCoffeeState`) kendi sınıfına ayrılır ve ortak `CoffeeMachineState` arayüzünü uygular. `CoffeeMachine` nesnesi kurulurken kendi `this` referansını durumlara verir; dışarıdan gelen çağrıları o anki `currentState` nesnesine devreder (`currentState.insertCoin()`). Durum nesneleri de gerekli geçişleri `machine.setState(machine.get...State())` üzerinden makineye bildirir.

### 🔁 Durum Geçiş Akışı
* **Başlangıç (`coffeeCups > 0`):** `IdleState`
* **Para atılınca (`insertCoin()`):** `IdleState` $\rightarrow$ `machine.setState(machine.getCoinInsertedState())` $\rightarrow$ `CoinInsertedState`
* **Kahve seçilince (`selectCoffee()`):** Bardak sayısı azaltılır (`decreaseCup()`); bardak kaldıysa `IdleState`, bittiyse `OutOfCoffeeState` durumuna geçilir.
* **Dolum yapılınca (`refill(cups)`):** `OutOfCoffeeState` içinde bardak eklenir ve `IdleState` durumuna dönülür.

### 🏗️ Sınıf Rolleri
1. **State Interface (`CoffeeMachineState`):** Tüm durumların uygulaması gereken işlem sözleşmesi (`insertCoin`, `selectCoffee`, `refill`).
2. **Context (`CoffeeMachine`):** `coffeeCups` sayacını, `currentState` referansını ve hazır durum nesnelerini tutan makine sınıfı; `this` ile durumlara bağlanır ve `setState(...)` ile durumu günceller.
3. **Concrete States (`IdleState`, `CoinInsertedState`, `OutOfCoffeeState`):** Kendi durumlarına özgü davranışları uygulayan ve `machine.setState(...)` ile makineyi bir sonraki duruma geçiren sınıflar.
4. **Client (`Main`):** Senaryoyu kurup makine metotlarını çağırarak durum geçişlerini test eden sınıf.

---
## 13. Proxy Pattern (Vekil Deseni)

> **Kategori:** Yapısal (Structural)  
> **Temel Amaç:** Gerçek nesneye (`RealSubject`) doğrudan erişmek yerine araya bir vekil (`Proxy`) koyarak erişimi kontrol etmek; nesnenin uzak olması, oluşturma maliyetinin yüksek olması veya yetki gerektirmesi durumlarını sarmalamak.

### 📌 Temel Fikir & Neden Kullanılır?
İstemci (`Client`) ve gerçek nesne (`RealSubject`) aynı arayüzü (`Subject`) paylaşır. İstemci vekil üzerinden çağrı yapar; vekil gerekirse önce ağ/önbellek/yetki işlemini yürütür, sonra çağrıyı gerçek nesneye iletir veya reddeder.

### 🧭 Slayttaki 3 Proxy Türü

1. **Remote Proxy (RMI — `com.pattern.proxy.remote`)**
   * **Problem:** Farklı bir JVM / makinedeki nesneye doğrudan heap referansı verilemez.
   * **Çözüm:** `java.rmi.Remote` arayüzü (`throws RemoteException`, primitive/`Serializable` tipler), `UnicastRemoteObject` servisi ve RMI Registry (`rebind` / `lookup`) üzerinden stub/vekille uzaktan okuma (`GumballMonitorClient`).
   * **Tarihsel/Sınav Notu:** Eski müfredatta `rmic` ile stub/skeleton üretimi anlatılır; modern Java'da dinamik/RMI altyapısı bu süreci soyutlar. Ağ üzerinden bütün `GumballMachine` nesnesini taşımaktan kaçınmak gerekir.

2. **Virtual Proxy (Lazy Loading — `com.pattern.proxy.virtual`)**
   * **Problem:** Ağır nesnelerin (büyük görseller, pahalı raporlar) açılışta yüklenmesi bellek ve süre kaybı yaratır.
   * **Çözüm:** `VirtualImageProxy`, ilk `display()` çağrısına kadar `HighResImage` nesnesini oluşturmaz; sonraki çağrılarda mevcut örneği kullanır.

3. **Protection Proxy & Java Dynamic Proxy (`com.pattern.proxy.protection`)**
   * **Problem:** Nesne metotlarının kim tarafından çağrılabileceğini iş mantığına `if-else` doldurmadan denetlemek.
   * **Çözüm:** `java.lang.reflect.Proxy.newProxyInstance(...)` ile çalışma zamanında vekil üretilir. Tüm çağrılar `InvocationHandler.invoke(...)` içine düşer; `OwnerInvocationHandler` kişinin kendi puanını vermesini, `NonOwnerInvocationHandler` ise başkasının profilini düzenlemesini engeller (`IllegalAccessException`).

### ⚖️ Karşılaştırma Tablosu

| Tür | Odak | Örnek |
| :--- | :--- | :--- |
| **Remote Proxy** | Farklı JVM / ağ üzerinden erişim | `GumballMachineRemote` (RMI) |
| **Virtual Proxy** | Pahalı nesnenin geç yüklenmesi | `VirtualImageProxy` |
| **Protection Proxy** | Metot bazında yetki/erişim kontrolü | `PersonBean` + `InvocationHandler` |

### 🔁 State Pattern ile Farkı
* **State:** Nesnenin **iç durumu** (`currentState`) değişir ve aynı metot farklı davranış üretir.
* **Proxy:** Nesnenin **dışarıdan erişim yolu** kontrol edilir (uzak çağrı, lazy-load, yetki).

---

## 📌 Tasarım Desenlerinde Kullanılan Temel OOP & Yazılım İlkeleri

Bu projede uygulanan tüm desenler, nesne yönelimli programlamanın (OOP) ve SOLID ilkelerinin somut birer yansımasıdır. İleride dönüp bakıldığında kod parçalarıyla birlikte hatırlanması gereken temel kavramlar:

---

### 1. Coupling (Bağlılık) & Cohesion (Uyum)

* **Tight Coupling (Sıkı Bağımlılık - Kaçındığımız):** 
  * *Tanım:* Bir sınıfın diğer somut sınıfların iç detaylarına, constructor parametrelerine doğrudan bağımlı olması.
  * *Kötü Örnek:* `RemoteControl` sınıfının içine doğrudan `Light livingRoomLight;` yazması veya `PizzaStore` içinde `new NYStyleCheesePizza()` çağrısı yapılması.
* **Loose Coupling (Gevşek Bağlılık - Uyguladığımız):** 
  * *Tanım:* Sınıfların birbirlerini somut halleriyle değil, yalnızca arayüzler (interface) üzerinden tanıması.
  * *Kod Eşleşmesi:* 
    * `YoutubeChannel` sınıfının `EmailSubscriber` sınıfını bilmeyip sadece `List<Observer>` tutması.
    * `RemoteControl` sınıfının `Light` veya `GarageDoor` bilmeyip sadece `Command[]` dizisi tutması.
* **High Cohesion (Yüksek Uyum):** 
  * *Tanım:* Bir sınıfın yalnızca tek bir amaca odaklanması, alakasız işleri üstlenmemesi.
  * *Kod Eşleşmesi:* `LightOnCommand` sınıfının yalnızca "ışık açma isteğini lambaya iletmekle" sorumlu olması; buton dizilerini yönetme işini `RemoteControl`'a, lambanın fiziksel durumunu ise `Light` sınıfına bırakması.

---

### 2. Composition (Bileşim - HAS-A) vs. Inheritance (Kalıtım - IS-A)

* **Inheritance (IS-A İlişkisi):**
  * *Tanım:* Kod tekrarını önlemek ve tip hiyerarşisi kurmak için bir sınıfın başka bir sınıfı miras alması (`extends`). Sıkı bir bağ yaratır, çalışma anında değiştirilemez.
  * *Kod Eşleşmesi:* 
    * `NYPizzaStore extends PizzaStore` $\rightarrow$ "New York dükkanı bir pizza dükkanıdır."
    * `MilkDecorator extends BeverageDecorator` $\rightarrow$ "Süt dekoratörü bir içecek dekoratörüdür."
* **Composition (HAS-A İlişkisi):**
  * *Tanım:* Bir sınıfın işini yapabilmek için başka bir sınıfı bünyesinde bir değişken (field) olarak barındırması.
  * *Kod Eşleşmesi:* 
    * `ShoppingCart` içinde `PaymentStrategy paymentStrategy;` tutulması.
    * `LightOnCommand` içinde `Light light;` referansı barındırılması.
* **Favor Composition over Inheritance (Altın İlke):** 
  * Sistemleri kalıtımla şişirmek (sınıf patlaması) yerine nesneleri birbirine referans vererek birleştirmeyi tercih ettik. Decorator deseninde sütlü, karamelli, fındıklı onlarca alt sınıf açmak yerine iç içe sarmalamayı (Composition) seçtik.

---

### 3. Polymorphism (Çok Biçimlilik) & Dynamic Binding

* **Polymorphism (Çok Biçimlilik):**
  * *Tanım:* Ortak bir arayüzü veya üst sınıfı uygulayan farklı nesnelerin, aynı metot çağrısına kendilerine has farklı davranışlar sergilemesi.
  * *Kod Eşleşmesi:* 
    * `Transport t = TransportFactory.createTransport("ROAD"); t.deliver();` çağrıldığında Kamyonun; `"SEA"` istendiğinde ise Geminin `deliver()` metodunun devreye girmesi.
    * `onCommands[slot].execute()` dendiğinde duruma göre ışığın açılması veya garaj kapısının kalkması.
* **Dynamic Binding (Çalışma Anı Bağlama):**
  * Java derleyicisi `strategy.pay(amount)` kodunu derlerken hangi `pay` metodunun çalışacağını bilmez. Program çalışırken (`runtime`) o referans hangi nesneyi işaret ediyorsa (`CreditCardPayment` mı yoksa `PayPalPayment` mı) ilgili metot dinamik olarak seçilir.

---

### 4. Abstraction (Soyutlama) & Information Hiding (Bilgi Gizleme)

* **Abstraction:**
  * *Tanım:* Karmaşık detayları kullanıcıdan gizleyip yalnızca gerekli işlev sözleşmesini sunmak.
  * *Kod Eşleşmesi:* `Command` arayüzünün sadece `execute()` ve `undo()` sunması; arka planda hangi motorun çalıştığı veya hangi pinlerin tetiklendiği bilgisini gizlemesi.
* **Encapsulation & Private Constructor:**
  * *Tanım:* Nesnenin iç durumunu korumak ve izinsiz üretimi kısıtlamak.
  * *Kod Eşleşmesi:* `DatabaseConnection` sınıfında `private DatabaseConnection()` kullanarak dış dünyadan kontrolsüz `new` yapılmasını engellemek, erişimi `getInstance()` kapısıyla denetim altına almak.

---

### 5. Delegation (Yetki Devri) & Recursive Composition

* **Delegation:**
  * *Tanım:* Bir nesnenin kendisine gelen isteği doğrudan kendisi yapmak yerine, bünyesinde tuttuğu uzman nesneye aktarması.
  * *Kod Eşleşmesi:* `RemoteControl` sınıfının `onButtonWasPushed(slot)` dendiğinde işi `onCommands[slot].execute()` diyerek komut nesnesine devretmesi.
* **Recursive Composition (Özyinelemeli Sarmalama / Matruşka Mantığı):**
  * *Tanım:* Bir nesnenin hem bir arayüzü uygulaması hem de aynı arayüz tipinde başka bir nesneyi kendi içinde saklayarak zincir oluşturması.
  * *Kod Eşleşmesi:* `MilkDecorator`'ın hem `Beverage` olması hem de içinde başka bir `Beverage` tutması:
    ```java
    coffee = new MilkDecorator(new Espresso());
    // getCost() çağrıldığında önce içteki Espresso'ya sorar, ardından kendi farkını ekler.
    ```

---

### 6. SOLID İlkeleri Eşleşmesi

| İlke | Açılımı | Projedeki Somut Karşılığı |
| :--- | :--- | :--- |
| **SRP** (Single Responsibility) | Tek Sorumluluk İlkesi | `PizzaStore` sadece sipariş sürecini (`orderPizza`) yönetir, malzeme üretme sorumluluğunu `PizzaIngredientFactory`'ye devreder. |
| **OCP** (Open/Closed Principle) | Gelişime Açık, Değişime Kapalı | Kumandaya yeni bir cihaz (ör. `AirConditioner`) eklemek için `RemoteControl` kodunu değiştirmeyiz; sadece yeni bir `AirConditionerCommand` yazarız. |
| **DIP** (Dependency Inversion) | Bağımlılıkların Tersine Çevrilmesi | Yüksek seviyeli `PizzaStore` ve düşük seviyeli `NYStyleCheesePizza` doğrudan birbirine değil, soyut `Pizza` sınıfına bağımlıdır. |
