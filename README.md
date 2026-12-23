# Bengkelin WebSocket

WebSocket server Java untuk menyebarkan perubahan produk, pengguna, dan pelayanan ke aplikasi Bengkelin yang sedang terbuka. Secara default server hanya menerima koneksi lokal di `127.0.0.1:8080`.

## Menjalankan

Prasyarat: JDK 17+ dan library `Java-WebSocket-1.6.0.jar` beserta `slf4j-api-2.0.17.jar` di folder `lib`.

```powershell
javac -encoding UTF-8 -cp "lib\*" -d bin src\App.java
java -cp "bin;lib\*" App
```

Server menggunakan port `8080` dan host `127.0.0.1` secara default. Atur `BENGKELIN_WS_HOST` atau `BENGKELIN_WS_PORT` jika konfigurasi lokal berbeda. Aplikasi klien dapat mengatur URL lewat `BENGKELIN_WS_URL`.

Server meneruskan event `product.changed`, `users.changed`, `service.changed`,
`transaction.changed`, `pelanggan.changed`, dan `kendaraan.changed`; data terbaru
tetap diambil melalui API. Dengan begitu, WebSocket hanya memberi sinyal perubahan,
bukan menjadi sumber data kedua.
