# Kütüphane Yönetim Sistemi

Bu proje, bir kütüphane yönetim sistemidir. Sistem, kitapların, üyelerin, ödünç almaların, rezervasyonların ve cezaların yönetimini sağlar.

## Özellikler

### Kitap Yönetimi
- Kitap ekleme, güncelleme, silme ve listeleme
- Kitap detaylarını görüntüleme
- Kitap kategorileri yönetimi

### Üye Yönetimi
- Üye ekleme, güncelleme, silme ve listeleme
- Üye detaylarını görüntüleme
- Üyelik seviyeleri (STANDART, GOLD)

### Ödünç Alma Yönetimi
- Kitap ödünç alma
- Kitap iade etme
- Kayıp/hasarlı kitap durumlarını işleme
- Üyeye ait ödünç işlemleri görüntüleme

### Rezervasyon Yönetimi
- Kitap rezervasyonu oluşturma
- Rezervasyon iptal etme
- Stok geldiğinde rezervasyonu yerine getirme

### Ceza Yönetimi
- Ceza ekleme ve listeleme
- Üyeye ait cezaları görüntüleme
- Ceza ödeme

## Teknolojiler

- **Java 21**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **MapStruct** (Entity ↔ DTO dönüşümü için)
- **Maven** (Proje yönetimi için)


## API Endpoints

### Kitaplar
- `POST /api/v1/books` - Yeni kitap ekleme
- `GET /api/v1/books` - Tüm kitapları listeleme
- `GET /api/v1/books/{id}` - Belirli bir kitabı görüntüleme
- `PUT /api/v1/books/{id}` - Kitap güncelleme
- `DELETE /api/v1/books/{id}` - Kitap silme

### Üyeler
- `POST /api/v1/members` - Yeni üye ekleme
- `GET /api/v1/members` - Tüm üyeleri listeleme
- `GET /api/v1/members/{id}` - Belirli bir üyeyi görüntüleme
- `PUT /api/v1/members/{id}` - Üye güncelleme
- `DELETE /api/v1/members/{id}` - Üye silme

### Ödünç Almalar
- `POST /api/v1/loans` - Yeni ödünç alma
- `POST /api/v1/loans/return` - Kitap iade etme
- `POST /api/v1/loans/handle-lost-or-damaged` - Kayıp/hasarlı kitap işleme
- `GET /api/v1/loans/members/{memberId}` - Üyeye ait ödünç almaları listeleme

### Rezervasyonlar
- `POST /api/v1/reservations` - Yeni rezervasyon
- `POST /api/v1/reservations/{id}/cancel` - Rezervasyon iptal etme
- `POST /api/v1/reservations/fulfill-next` - Sonraki rezervasyonu yerine getirme
- `GET /api/v1/reservations` - Tüm rezervasyonları listeleme
- `GET /api/v1/reservations/{id}` - Belirli bir rezervasyonu görüntüleme

### Cezalar
- `POST /api/v1/fines` - Yeni ceza ekleme
- `GET /api/v1/fines` - Tüm cezaları listeleme
- `GET /api/v1/fines/members/{memberId}` - Üyeye ait cezaları listeleme
- `POST /api/v1/fines/{id}/pay` - Ceza ödeme
- `GET /api/v1/fines/{id}` - Belirli bir cezayı görüntüleme

## Katmanlı Mimari

- **Entity Katmanı**: Veritabanı nesneleri
- **DTO Katmanı**: Veri transfer nesneleri (Request/Response)
- **Repository Katmanı**: Veritabanı erişim katmanı
- **Service Katmanı**: İş mantığı katmanı
- **Controller Katmanı**: REST API katmanı
- **Mapper Katmanı**: Entity ↔ DTO dönüşüm katmanı
- **Rules Katmanı**: İş kuralları katmanı