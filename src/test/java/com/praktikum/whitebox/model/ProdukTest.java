package com.praktikum.whitebox.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Class Produk - White Box Testing")
public class ProdukTest {
    private Produk produk;

    @BeforeEach
    void setUp() {
        produk = new Produk("PROD001",
                "Laptop Gaming",
                "Elektronik",
                15000000,
                10,
                5);
    }

    @Test
    @DisplayName("Test semua Getter dan Setter")
    void testGettersAndSetters() {
        // Test getter awal dari setUp()
        assertEquals("PROD001", produk.getKode());
        assertEquals("Laptop Gaming", produk.getNama());
        assertEquals("Elektronik", produk.getKategori());
        assertEquals(15000000, produk.getHarga());
        assertEquals(10, produk.getStok());
        assertEquals(5, produk.getStokMinimum());
        assertTrue(produk.isAktif());

        // Test setter
        produk.setKode("NEW002");
        assertEquals("NEW002", produk.getKode());

        produk.setNama("Ultrabook");
        assertEquals("Ultrabook", produk.getNama());

        produk.setKategori("Komputer");
        assertEquals("Komputer", produk.getKategori());

        produk.setHarga(12000000);
        assertEquals(12000000, produk.getHarga());

        produk.setStok(20);
        assertEquals(20, produk.getStok());

        produk.setStokMinimum(8);
        assertEquals(8, produk.getStokMinimum());

        produk.setAktif(false);
        assertFalse(produk.isAktif());
    }

    @Test
    @DisplayName("Test status stok - stok aman")
    void testStokAman() {
        produk.setStok(10);
        produk.setStokMinimum(5);
        assertTrue(produk.isStokAman());
        assertFalse(produk.isStokMenipis());
        assertFalse(produk.isStokHabis());
    }

    @Test
    @DisplayName("Test status stok - stok menipis")
    void testStokMenipis() {
        produk.setStok(5);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
        assertTrue(produk.isStokMenipis());
        assertFalse(produk.isStokHabis());
    }

    @Test
    @DisplayName("Test status stok - stok habis")
    void testStokHabis() {
        produk.setStok(0);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
        assertFalse(produk.isStokMenipis());
        assertTrue(produk.isStokHabis());
    }

    @Test
    @DisplayName("Test boundary values untuk validasi stok")
    void testBoundaryValuesStok() {
        // Test stok = 1 (tepat di atas batas bawah)
        produk.setStok(1);
        assertFalse(produk.isStokHabis());

        // Test stok = stokMinimum (boundary)
        produk.setStok(5);
        produk.setStokMinimum(5);
        assertTrue(produk.isStokMenipis());

        // Test stok = stokMinimum + 1 (tepat di atas boundary)
        produk.setStok(6);
        assertTrue(produk.isStokAman());
    }

    @ParameterizedTest
    @DisplayName("Test kurangi stok dengan berbagai nilai valid")
    @CsvSource({ "5, 5", "3, 7", "10, 0" })
    void testKurangiStokValid(int jumlah, int expectedStok) {
        produk.kurangiStok(jumlah);
        assertEquals(expectedStok, produk.getStok());
    }

    @Test
    @DisplayName("Test kurangi stok - jumlah tidak valid (negatif)")
    void testKurangiStokNegatif() {
        assertThrows(IllegalArgumentException.class, () -> produk.kurangiStok(-5));
    }

    @Test
    @DisplayName("Test kurangi stok - stok tidak mencukupi")
    void testKurangiStokTidakMencukupi() {
        assertThrows(IllegalArgumentException.class, () -> produk.kurangiStok(15));
    }

    @Test
    @DisplayName("Test tambah stok valid")
    void testTambahStokValid() {
        produk.tambahStok(5);
        assertEquals(15, produk.getStok());
    }

    @Test
    @DisplayName("Test tambah stok - jumlah tidak valid (negatif)")
    void testTambahStokNegatif() {
        assertThrows(IllegalArgumentException.class, () -> produk.tambahStok(-5));
    }

    @ParameterizedTest
    @DisplayName("Test hitung total harga")
    @CsvSource({ "1, 15000000", "2, 30000000", "5, 75000000" })
    void testHitungTotalHarga(int jumlah, double expectedTotal) {
        double total = produk.hitungTotalHarga(jumlah);
        assertEquals(expectedTotal, total, 0.001);
    }

    @Test
    @DisplayName("Test hitung total harga - jumlah tidak valid (negatif)")
    void testHitungTotalHargaNegatif() {
        assertThrows(IllegalArgumentException.class, () -> produk.hitungTotalHarga(-1));
    }

    @Test
    @DisplayName("Test equals dan hashCode secara lengkap")
    void testEqualsAndHashCode() {
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik", 1000000, 5, 2);
        Produk produk2 = new Produk("PROD001", "Laptop Baru", "Elektronik", 1200000, 3, 1);
        Produk produk3 = new Produk("PROD002", "Mouse", "Elektronik", 50000, 10, 5);

        // Skenario untuk equals
        assertTrue(produk1.equals(produk1)); // Refleksif
        assertEquals(produk1, produk2); // Simetris (kode sama)
        assertNotEquals(produk1, produk3); // Kode berbeda
        assertFalse(produk1.equals(null)); // Perbandingan dengan null
        assertFalse(produk1.equals(new Object())); // Perbandingan dengan kelas lain

        // Skenario untuk hashCode
        assertEquals(produk1.hashCode(), produk2.hashCode());
        assertNotEquals(produk1.hashCode(), produk3.hashCode());
    }

    @Test
    @DisplayName("Test method toString")
    void testToString() {
        String output = produk.toString();
        assertTrue(output.contains("PROD001"));
        assertTrue(output.contains("Laptop Gaming"));
        assertTrue(output.contains("stok=10"));
    }


}
