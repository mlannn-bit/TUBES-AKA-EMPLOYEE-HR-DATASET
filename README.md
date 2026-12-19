# Employee HR Dataset – Algorithm Complexity Analysis

## 📌 Deskripsi Project

Project ini merupakan implementasi dan analisis kompleksitas algoritma sorting menggunakan studi kasus **Employee HR Dataset** dengan jumlah 3.000 data karyawan.

Penelitian ini membandingkan performa dua algoritma sorting, yaitu **Insertion Sort** dan **Merge Sort**, berdasarkan waktu eksekusi dan jumlah perbandingan dalam proses pengurutan data berdasarkan atribut `StartDate`.

Aplikasi dikembangkan menggunakan Java dengan antarmuka grafis Java Swing.

## 🎯 Tujuan

- Mengimplementasikan algoritma Insertion Sort dan Merge Sort.
- Membandingkan performa kedua algoritma.
- Menganalisis jumlah perbandingan dan waktu eksekusi.
- Menguji algoritma menggunakan Best Case, Average Case, dan Worst Case.
- Memvisualisasikan hasil benchmark dalam bentuk grafik.

## ⚙️ Teknologi yang Digunakan

- Java
- Java Swing
- Java Collections Framework
- CSV Dataset
- Strategy Design Pattern


## 🖥️ Tampilan Aplikasi

### Dashboard
![Dashboard Aplikasi](screenshots/dashboard.png)

### Hasil Benchmark
![Tabel Benchmark](screenshots/benchmark.png)

### Grafik Perbandingan
![Grafik Benchmark](screenshots/charts.png)


## 🧮 Algoritma

### 1. Insertion Sort

Insertion Sort bekerja dengan mengambil elemen satu per satu dan menyisipkannya ke posisi yang tepat pada bagian data yang telah terurut.

Kompleksitas waktu:
- Best Case: O(n)
- Average Case: O(n²)
- Worst Case: O(n²)

### 2. Merge Sort

Merge Sort menggunakan pendekatan Divide and Conquer dengan membagi data menjadi bagian yang lebih kecil, mengurutkannya secara rekursif, kemudian menggabungkan hasil pengurutan.

Kompleksitas waktu:
- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n log n)

## 📊 Dataset dan Pengujian

Dataset yang digunakan adalah Employee HR Dataset dengan total 3.000 data karyawan.

| Komponen | Keterangan |
|---|---|
| Jumlah data | 3.000 karyawan |
| Atribut sorting | StartDate |
| Algoritma | Insertion Sort, Merge Sort |
| Best Case | Data terurut sesuai arah |
| Average Case | Data diacak |
| Worst Case | Data terurut terbalik |
| Ukuran pengujian | 100, 500, 1.000, 2.000, 3.000 |
| Urutan | Ascending dan Descending |

Pengujian dilakukan dengan mengukur:
1. Waktu eksekusi dalam milidetik.
2. Jumlah perbandingan antar tanggal.

## 🏗️ Struktur Project

```text
EmployeeHRDataSet/
│
├── dataset/
│   └── employee_data.csv
│
├── src/
│   ├── benchmark/
│   │   ├── DataScenarioGenerator.java
│   │   └── Benchmark.java
│   │
│   ├── model/
│   │   └── Employee.java
│   │
│   ├── sorting/
│   │   ├── SortingStrategy.java
│   │   ├── InsertionSort.java
│   │   └── MergeSort.java
│   │
│   ├── util/
│   │   └── CSVReader.java
│   │
│   ├── service/
│   │   └── BenchmarkService.java
│   │
│   ├── view/
│   │   ├── MainFrame.java
│   │   ├── DashboardPanel.java
│   │   ├── ChartPanel.java
│   │   └── ChartFrame.java
│   │
│   ├── Main.java
│   └── TestSorting.java
│
└── README.md
```

## 🚀 Cara Menjalankan Project

### Persyaratan

- Java Development Kit (JDK)
- Terminal atau Command Prompt
- Dataset `employee_data.csv`

### 1. Clone Repository

```bash
git clone https://github.com/mlannn-bit/TUBES-AKA-EMPLOYEE-HR-DATASET.git
```

### 2. Masuk ke Folder Project

```bash
cd TUBES-AKA-EMPLOYEE-HR-DATASET
```

### 3. Compile Program

```bash
javac -d out src/model/Employee.java src/util/CSVReader.java src/sorting/SortingStrategy.java src/sorting/InsertionSort.java src/sorting/MergeSort.java src/benchmark/DataScenarioGenerator.java src/benchmark/Benchmark.java src/service/BenchmarkService.java src/view/ChartPanel.java src/view/ChartFrame.java src/view/DashboardPanel.java src/view/MainFrame.java src/Main.java
```

### 4. Jalankan Aplikasi

```bash
java -cp out Main
```

Pastikan menjalankan program dari direktori utama project agar file dataset dapat ditemukan.

## 🖥️ Fitur Aplikasi

- Membaca dataset karyawan dari file CSV.
- Memilih ukuran data pengujian hingga maksimal 3.000 data.
- Memilih urutan Ascending atau Descending.
- Menjalankan benchmark Insertion Sort dan Merge Sort.
- Menguji Best Case, Average Case, dan Worst Case.
- Menampilkan waktu eksekusi dan jumlah perbandingan.
- Menampilkan grafik perbandingan performa algoritma.

## 📈 Kesimpulan

Insertion Sort memiliki kompleksitas kuadratik O(n²), sedangkan Merge Sort memiliki kompleksitas O(n log n).

Melalui pengujian menggunakan Employee HR Dataset, project ini digunakan untuk mengamati dan membandingkan karakteristik kedua algoritma berdasarkan waktu eksekusi serta jumlah perbandingan pada berbagai ukuran data dan skenario pengujian.

Hasil akhir analisis mengacu pada pengujian yang dilakukan melalui aplikasi.

## 👥 Anggota Kelompok

1. Keiza Milanetto
2. Ajwa Zein
3. Hugo Mahadana
4. Muhammad Rizky Sudiana
5. Abdul Qodir Aljailani
6. Febrian Hadi Wibowo

---

**Algorithm Complexity Analysis – Employee HR Dataset**

