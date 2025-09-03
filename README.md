# Credit Simulator

Aplikasi sederhana untuk simulasi kredit kendaraan mobil dan motor.

## Apa ini?

Ini adalah aplikasi console Java yang menghitung cicilan kredit kendaraan. Mendukung mobil dan motor dengan suku bunga dan uang muka yang berbeda.

## Yang dibutuhkan

- Java 21+

## Cara menjalankan

### Cara mudah (recommended)
Jalankan script di folder `bin/`:

**Mac/Linux:**
```bash
./bin/credit_simulator
```

**Windows:**
```cmd
bin\credit_simulator.bat
```

### Cara alternatif
Kalau script-nya ga jalan, bisa langsung jalankan JAR:
```bash
java -jar bin/credit_simulator.jar
```

## Cara pakai

1. Jalankan aplikasi
2. Pilih opsi 1 untuk simulasi kredit
3. Ikuti petunjuk untuk memasukkan:
   - Jenis kendaraan (motor/mobil)
   - Kondisi kendaraan (baru/bekas)
   - Tahun kendaraan
   - Jumlah pinjaman
   - Tenor (1-6 tahun)
   - Uang muka

Aplikasi akan menampilkan cicilan bulanan untuk setiap tahun dengan suku bunga yang berlaku.

## Menjalankan test

Untuk menjalankan test yang sudah ada:

```bash
# Compile dulu semua file
javac -cp "src/main/java:src/test/java" -d target/classes src/main/java/id/co/bcadigital/**/*.java src/test/java/id/co/bcadigital/*.java

# Jalankan test
java -cp target/classes id.co.bcadigital.SimpleTestRunner
```

## Fitur

- **Kredit mobil**: Suku bunga dasar 8%
- **Kredit motor**: Suku bunga dasar 9%  
- **Bunga progresif**: Naik setiap tahun (0.1% tahun genap, 0.5% tahun ganjil)
- **Validasi input**: Cegah data yang salah
- **Simulasi multiple**: Simpan dan lihat kalkulasi sebelumnya

## Struktur project

```
credit_simulator/
├── bin/                    # File executable
├── src/main/java/          # Source code
├── src/test/java/          # Test
├── target/                 # Class yang sudah dikompile
└── README.md
```

## Docker (opsional)

```bash
docker-compose up --build
```

## Build dari source

```bash
# Compile
javac -cp src/main/java -d target/classes src/main/java/id/co/bcadigital/**/*.java

# Bikin JAR
jar -cfe bin/credit_simulator.jar id.co.bcadigital.Main -C target/classes .
```

## Masalah umum

**"Java not found"** → Install Java 21 atau yang lebih baru  
**"Permission denied"** → Jalankan `chmod +x bin/credit_simulator`  
**"JAR not found"** → Pastikan file bin/credit_simulator.jar ada