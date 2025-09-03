# Credit Simulator - BCA Digital

Aplikasi simulasi kredit kendaraan (mobil dan motor) dengan sistem perhitungan bunga bertingkat.

## Requirements

### System Requirements
- **Java**: Java 21 atau lebih tinggi
- **OS**: Windows, macOS, atau Linux
- **Memory**: Minimal 128MB RAM
- **Disk Space**: Minimal 50MB

### Development Requirements (Optional)
- **Maven**: 3.6+ (untuk build dari source)
- **Docker**: 20.10+ (untuk containerized deployment)

## Installation

### 1. Verifikasi Java Installation
```bash
java -version
```
Pastikan output menunjukkan Java 21 atau lebih tinggi.

### 2. Download Aplikasi
Download atau clone repository ini ke komputer Anda.

## Running Aplikasi

### Option 1: Menggunakan Executable Scripts (Recommended)

#### Linux/macOS:
```bash
./bin/credit_simulator
```

#### Windows:
```cmd
bin\credit_simulator.bat
```

### Option 2: Menggunakan JAR File Langsung
```bash
java -jar bin/credit_simulator.jar
```

### Option 3: Docker (Advanced)
```bash
# Build dan run dengan Docker Compose
docker-compose up --build

# Atau build image manual
docker build -t credit-simulator .
docker run -it --rm credit-simulator
```

## Running Unit Tests

### Option 1: Menggunakan Test Runner Built-in
```bash
# Compile semua files
javac -cp "src/main/java:src/test/java" -d target/classes src/main/java/id/co/bcadigital/**/*.java src/test/java/id/co/bcadigital/*.java

# Run tests
java -cp target/classes id.co.bcadigital.SimpleTestRunner
```

### Option 2: Menggunakan Maven (jika tersedia)
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="id.co.bcadigital.SimpleTestRunner"
```

### Test Coverage
- **Total Tests**: 79 test cases
- **Coverage**: ValidationUtil, CurrencyFormatter, LoanCalculator, VehicleModels
- **Framework**: Custom lightweight testing framework (tanpa dependency eksternal)

## Cara Penggunaan Aplikasi

1. **Jalankan aplikasi** menggunakan salah satu cara di atas
2. **Pilih menu**:
   - `1` - Simulasi kredit kendaraan
   - `2` - Daftar sheet simulasi
   - `3` - Keluar
3. **Untuk simulasi kredit**, masukkan data berikut:
   - Jenis kendaraan (motor/mobil)
   - Kondisi kendaraan (bekas/baru)
   - Tahun kendaraan
   - Jumlah pinjaman (Rp)
   - Tenor pinjaman (1-6 tahun)
   - Jumlah uang muka (minimal 25% untuk bekas, 35% untuk baru)

## Struktur Project

```
credit_simulator/
├── bin/                          # Executable files
│   ├── credit_simulator          # Unix/Linux/macOS executable
│   ├── credit_simulator.bat      # Windows executable  
│   └── credit_simulator.jar      # Java JAR file
├── src/
│   ├── main/java/id/co/bcadigital/
│   │   ├── config/               # Configuration constants
│   │   ├── controller/           # Application controllers
│   │   ├── factory/              # Factory patterns
│   │   ├── model/                # Domain models
│   │   ├── service/              # Business logic services
│   │   ├── util/                 # Utility classes
│   │   ├── view/                 # User interface
│   │   └── Main.java             # Entry point
│   └── test/java/id/co/bcadigital/ # Unit tests
├── target/                       # Compiled classes
├── Dockerfile                    # Docker configuration
├── docker-compose.yml            # Docker Compose
├── build-docker.sh              # Docker build script
├── pom.xml                       # Maven configuration
└── README.md                     # This file
```

## Fitur Aplikasi

### Simulasi Kredit
- **Mobil**: Bunga dasar 8% per tahun
- **Motor**: Bunga dasar 9% per tahun
- **Sistem Bunga Bertingkat**:
  - Tahun genap: +0.1%
  - Tahun ganjil: +0.5%

### Validasi Input
- Tahun kendaraan: 4 digit numerik
- Jumlah pinjaman: 1 - 999,999,999 Rupiah
- Tenor: 1-6 tahun
- Uang muka: Minimal 25% (bekas) atau 35% (baru)

### Output
- Cicilan bulanan per tahun
- Suku bunga yang berlaku
- Format mata uang Indonesia
- Riwayat simulasi

## Best Practices Applied

- **DRY Principle**: Eliminasi code duplication
- **Single Responsibility**: Separation of concerns
- **Configuration Management**: Centralized constants
- **Input Validation**: Comprehensive validation utilities
- **Exception Handling**: Proper error handling
- **Unit Testing**: 79 test cases dengan 100% pass rate
- **Clean Code**: Readable dan maintainable code structure

## Troubleshooting

### Java Not Found
```
Error: Java is not installed or not in PATH
```
**Solution**: Install Java 21+ dan pastikan ada di PATH system.

### Permission Denied (Linux/macOS)
```
Permission denied: ./bin/credit_simulator
```
**Solution**: 
```bash
chmod +x bin/credit_simulator
```

### JAR Not Found
```
Error: credit_simulator.jar not found
```
**Solution**: Pastikan file `bin/credit_simulator.jar` ada dan tidak corrupt.

## Development

### Build dari Source
```bash
# Compile
javac -cp src/main/java -d target/classes src/main/java/id/co/bcadigital/**/*.java

# Create JAR
jar -cfe bin/credit_simulator.jar id.co.bcadigital.Main -C target/classes .
```

### Run Tests
```bash
javac -cp "src/main/java:src/test/java" -d target/classes src/main/java/id/co/bcadigital/**/*.java src/test/java/id/co/bcadigital/*.java
java -cp target/classes id.co.bcadigital.SimpleTestRunner
```

## License

© 2024 BCA Digital. All rights reserved.