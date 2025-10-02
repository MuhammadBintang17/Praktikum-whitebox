package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test untuk ValidationUtils")
class ValidationUtilsTest {

    @Nested
    @DisplayName("Test untuk isValidKodeProduk")
    class IsValidKodeProdukTest {

        @ParameterizedTest
        @ValueSource(strings = {"P01", "PROD1", "ABC1234567"})
        @DisplayName("Harus return true untuk kode yang valid")
        void shouldReturnTrue_forValidKode(String kode) {
            assertTrue(ValidationUtils.isValidKodeProduk(kode));
        }

        @ParameterizedTest
        @ValueSource(strings = {"", "  ", "P1", "PROD12345678", "P-01", "KODE SPASI"})
        @DisplayName("Harus return false untuk kode yang tidak valid")
        void shouldReturnFalse_forInvalidKode(String kode) {
            assertFalse(ValidationUtils.isValidKodeProduk(kode));
        }

        @Test
        @DisplayName("Harus return false untuk kode null")
        void shouldReturnFalse_forNullKode() {
            assertFalse(ValidationUtils.isValidKodeProduk(null));
        }
    }

    @Nested
    @DisplayName("Test untuk isValidNama")
    class IsValidNamaTest {

        @Test
        @DisplayName("Harus return true untuk nama yang valid")
        void shouldReturnTrue_forValidNama() {
            assertTrue(ValidationUtils.isValidNama("Buku Tulis Sinar Dunia"));
        }

        @ParameterizedTest
        @ValueSource(strings = {"", "  ", "Ab"})
        @DisplayName("Harus return false untuk nama yang terlalu pendek atau kosong")
        void shouldReturnFalse_forShortOrEmptyNama(String nama) {
            assertFalse(ValidationUtils.isValidNama(nama));
        }

        @Test
        @DisplayName("Harus return false untuk nama null")
        void shouldReturnFalse_forNullNama() {
            assertFalse(ValidationUtils.isValidNama(null));
        }
    }

    @Nested
    @DisplayName("Test untuk nilai numerik (Harga, Stok, Kuantitas)")
    class IsValidNumericTest {

        @Test
        @DisplayName("isValidHarga harus return false untuk harga 0 atau negatif")
        void testIsValidHarga() {
            assertTrue(ValidationUtils.isValidHarga(1000));
            assertFalse(ValidationUtils.isValidHarga(0));
            assertFalse(ValidationUtils.isValidHarga(-500));
        }

        @Test
        @DisplayName("isValidStok harus return false untuk stok negatif")
        void testIsValidStok() {
            assertTrue(ValidationUtils.isValidStok(0));
            assertTrue(ValidationUtils.isValidStok(10));
            assertFalse(ValidationUtils.isValidStok(-1));
        }

        @Test
        @DisplayName("isValidKuantitas harus return false untuk kuantitas 0 atau negatif")
        void testIsValidKuantitas() {
            assertTrue(ValidationUtils.isValidKuantitas(1));
            assertFalse(ValidationUtils.isValidKuantitas(0));
            assertFalse(ValidationUtils.isValidKuantitas(-1));
        }

        @Test
        @DisplayName("isValidPersentase harus return false jika di luar rentang 0-100")
        void testIsValidPersentase() {
            assertTrue(ValidationUtils.isValidPersentase(0));
            assertTrue(ValidationUtils.isValidPersentase(50.5));
            assertTrue(ValidationUtils.isValidPersentase(100));
            assertFalse(ValidationUtils.isValidPersentase(-0.1));
            assertFalse(ValidationUtils.isValidPersentase(100.1));
        }
    }

    @Nested
    @DisplayName("Test untuk isValidProduk")
    class IsValidProdukTest {

        @Test
        @DisplayName("Harus return true untuk produk yang semua fieldnya valid")
        void shouldReturnTrue_forValidProduk() {
            Produk produk = new Produk("P01", "Buku", "Alat Tulis", 5000, 10, 5);
            assertTrue(ValidationUtils.isValidProduk(produk));
        }

        @Test
        @DisplayName("Harus return false untuk produk null")
        void shouldReturnFalse_forNullProduk() {
            assertFalse(ValidationUtils.isValidProduk(null));
        }

        @Test
        @DisplayName("Harus return false jika salah satu field produk tidak valid")
        void shouldReturnFalse_forProdukWithInvalidField() {
            // Kode tidak valid
            Produk produkInvalidKode = new Produk("P-1", "Buku", "Alat Tulis", 5000, 10, 5);
            assertFalse(ValidationUtils.isValidProduk(produkInvalidKode));

            // Nama tidak valid
            Produk produkInvalidNama = new Produk("P01", "B", "Alat Tulis", 5000, 10, 5);
            assertFalse(ValidationUtils.isValidProduk(produkInvalidNama));

            // Harga tidak valid
            Produk produkInvalidHarga = new Produk("P01", "Buku", "Alat Tulis", -1, 10, 5);
            assertFalse(ValidationUtils.isValidProduk(produkInvalidHarga));
        }
    }

    @Nested
    @DisplayName("Test untuk isValidKategori")
    class IsValidKategoriTest {

        @Test
        @DisplayName("Harus return true untuk kategori yang valid")
        void shouldReturnTrue_forValidKategori() {
            Kategori kategori1 = new Kategori("KT01", "Alat Tulis", "Perlengkapan kantor dan sekolah");
            assertTrue(ValidationUtils.isValidKategori(kategori1));

            Kategori kategori2 = new Kategori("KT02", "Elektronik", null); // Deskripsi boleh null
            assertTrue(ValidationUtils.isValidKategori(kategori2));
        }

        @Test
        @DisplayName("Harus return false untuk kategori null")
        void shouldReturnFalse_forNullKategori() {
            assertFalse(ValidationUtils.isValidKategori(null));
        }

        @Test
        @DisplayName("Harus return false jika field kategori tidak valid")
        void shouldReturnFalse_forInvalidKategori() {
            // Kode tidak valid
            Kategori kategoriInvalidKode = new Kategori("K", "Alat Tulis", "");
            assertFalse(ValidationUtils.isValidKategori(kategoriInvalidKode));

            // Nama tidak valid
            Kategori kategoriInvalidNama = new Kategori("KT01", "AT", "");
            assertFalse(ValidationUtils.isValidKategori(kategoriInvalidNama));
        }
    }
}