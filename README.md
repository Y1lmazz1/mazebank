# MazeBank — JavaFX Bankacılık Uygulaması

MazeBank, **Java 24**, **JavaFX 23** ve **SQLite** kullanılarak geliştirilmiş, hem **Müşteri (Client)** hem de **Yönetici (Admin)** panellerine sahip modern bir masaüstü bankacılık uygulamasıdır.

---

## Ekran Görüntüleri

### Giriş Ekranı (Login)
![Giriş Ekranı](docs/screenshots/login.png)

### Müşteri Paneli (Dashboard & Etkileşimli Tur)
![Müşteri Paneli](docs/screenshots/dashboard.png)

### Profil ve Güvenlik (Profile)
![Profil Ekranı](docs/screenshots/profile.png)

### Yönetici Paneli (Admin — Müşteri Oluşturma)
![Yönetici Paneli](docs/screenshots/admin.png)

---

## Özellikler

### Müşteri (Client) Paneli
- **Gerçek Kimlik Doğrulama:** SQLite veritabanı üzerinden e-posta/payee adresi ve şifre ile giriş.
- **Dashboard:** Vadesiz (Checking) ve Birikim (Savings) hesap bakiyeleri, gelir/gider özeti, son işlemler listesi ve hızlı **Para Gönder** formu.
- **Etkileşimli İlk Kullanım Turu (`?`):** Başlık yanındaki `?` düğmesi ile 3 adımlı rehberli kullanım turu.
- **İşlem Geçmişi (Transactions):** Gelen ve giden tüm transferlerin yön ikonlarıyla listelenmesi.
- **Hesaplar (Accounts):** Vadesiz ve Birikim hesap detayları ile hesaplar arası anlık bakiye transferi.
- **Profil ve Güvenlik (Profile):** Müşteri bilgilerini görüntüleme ve şifre güncelleme.
- **Çıkış (Logout):** Oturumu ve önbellekteki görünümleri güvenli şekilde sıfırlayıp giriş ekranına dönüş.

### Yönetici (Admin) Paneli
- **Yeni Müşteri Oluşturma:** Otomatik Payee adresi üretimi, başlangıç Vadesiz/Birikim hesapları ve bakiye tanımlama.
- **Müşteri Listesi ve Silme:** Kayıtlı tüm müşterileri listeleme ve silme.
- **Para Yatırma (Deposit):** Müşteri arama ve seçilen müşterinin birikim hesabına bakiye ekleme.

---

## Kullanılan Teknolojiler

- **Dil:** Java 24
- **Arayüz:** JavaFX 23.0.1 (`javafx-controls`, `javafx-fxml`)
- **İkonlar:** FontAwesomeFX 4.7.0-9.1.2
- **Veritabanı:** SQLite (`sqlite-jdbc` 3.36.0.3)
- **Derleme:** Apache Maven 3.9+

---

## Klasör Yapısı

```text
mazebank/
├── docs/
│   └── screenshots/        # Uygulama ekran görüntüleri
├── src/
│   └── main/
│       ├── java/com/example/mazebank/
│       │   ├── App.java
│       │   ├── Controllers/ # Client & Admin controller sınıfları
│       │   ├── Models/      # Veritabanı sürücüsü, Model, Client, Account, Transaction
│       │   └── Views/       # ViewsFactory ve ListCell factory sınıfları
│       └── resources/
│           ├── Fxml/        # Client & Admin FXML arayüz dosyaları
│           └── Styles/      # Modern açık tema CSS dosyaları
└── pom.xml
```

---

## Kurulum ve Çalıştırma

### Gereksinimler
- **JDK 24** (veya JDK 21+)
- **Apache Maven 3.9+**

### Adımlar
1. Depoyu klonlayın:
   ```bash
   git clone <repo-url>
   cd mazebank
   ```
2. Uygulamayı Maven ile başlatın:
   ```bash
   mvn javafx:run
   ```

> **Not:** İlk çalıştırmada `mazebank.db` SQLite veritabanı otomatik olarak oluşturulur ve örnek verilerle başlatılır.

---

## Demo Giriş Bilgileri

| Rol | Kullanıcı / Adres | Şifre |
| --- | --- | --- |
| **Müşteri (`CLIENT`)** | `ahmet@example.com` | `1234pass` |
| **Yönetici (`ADMIN`)** | `admin` | `admin` |
