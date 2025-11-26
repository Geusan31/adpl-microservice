## 📡 Cara Testing (Akses Endpoint)

Semua akses dilakukan melalui **API Gateway (Port 8083)**, jangan akses service backend secara langsung.

| Fitur | Method | URL (Via Gateway) | Keterangan |
| :--- | :--- | :--- | :--- |
| **Cek User** | GET | `http://localhost:8083/users/` | Mengambil data user |
| **User Call Product** | GET | `http://localhost:8083/users/product` | User Service memanggil Product Service via RestTemplate |
| **Cek Product** | GET | `http://localhost:8083/products/` | Mengambil data produk langsung |
