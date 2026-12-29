# OKYS-OOP (Okul Kütüphane Yönetim Sistemi)

Java ile geliştirilmiş nesne yönelimli programlama (OOP) ve tasarım kalıpları projesi.

- **Hazırlayan:** Barış Kalkuz (030425019)
- **Depo:** https://github.com/kalkuzbaris/OKYS-OOP/tree/main

## Proje Yapısı
- `src/okys/Main.java` — Uygulama giriş noktası
- `src/okys/model/` — `Kullanici`, `Ogrenci`, `Akademisyen`, `Kitap`
- `src/okys/pattern/` — Singleton (`KutuphaneMerkezi` / `OkysMerkezi`), Factory Method (`KullaniciFactory`), Strategy (`CezaStratejisi`, `OgrenciCezaStratejisi`, `AkademisyenCezaStratejisi`), Observer (`OduncObserver`, `BildirimServisi`)
- `src/okys/service/` — `OduncServisi`
- `src/okys/ui/` — `OkysArayuz` (Swing arayüzü)

## Dokümantasyon ve Diyagramlar
- `okys-SRS.rtf` (teslimde `okys-SRS 1 (1).pdf` olarak da paylaşıldı)
- `class-diagram.png`
- `sequence-diagram.png`

## Derleme ve Çalıştırma
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out okys.Main
