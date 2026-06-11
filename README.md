# Ödev: Bütün Servislerin Config Server'a Bağlanması

Derste sadece product-service config-server'a bağlanmıştı. Bu ödevde kalan tüm servisler
(user-service, eureka-server, gateway-server) config-server'a bağlandı; servislerin içinde
config-server bağlantısı ve port dışında konfigürasyon kalmadı.

## Değişiklikler

- `microservices/configs/` altına `user-service/`, `eureka-server/` ve `gateway-server/` konfigürasyonları eklendi
- Üç servisin `application.yaml` dosyası sadeleştirildi.

- user-service, eureka-server ve gateway-server pom'larına `spring-cloud-config-client` eklendi.
- gateway-server 8888 → **8090** portuna taşındı (8888 config-server'ın portu, ikisi çakışıyordu).
- config-server'ın git adresi bu repoya çevrildi (`default-label: main`).

## Portlar

| Servis         | Port |
|----------------|------|
| config-server  | 8888 |
| eureka-server  | 8761 |
| gateway-server | 8090 |
| product-service| 8082 |
| user-service   | 8081 |

## Çalıştırma

```bash
# 1) Altyapı (postgres'ler için)
cd docker && docker compose up -d

# 2) Önce config-server (diğer her şey config'ini ondan alıyor)
cd microservices/config-server && mvn spring-boot:run

# 3) Sonra eureka ve diğer servisler
cd microservices/eureka-server && mvn spring-boot:run
cd microservices/user-service && mvn spring-boot:run
cd microservices/gateway-server && mvn spring-boot:run
```

Bir servisin config'ini görmek için: `http://localhost:8888/user-service/dev`