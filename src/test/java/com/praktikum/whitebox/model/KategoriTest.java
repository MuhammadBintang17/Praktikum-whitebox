package com.praktikum.whitebox.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KategoriTest {

    @Test
    void testNoArgsConstructor() {
        // Menguji constructor tanpa argumen
        Kategori kategori = new Kategori();
        assertNull(kategori.getKode(), "Kode seharusnya null setelah inisialisasi default");
        assertNull(kategori.getNama(), "Nama seharusnya null setelah inisialisasi default");
        assertFalse(kategori.isAktif(), "Aktif seharusnya false setelah inisialisasi default");
    }

    @Test
    void testParameterizedConstructor() {
        // Menguji constructor dengan argumen
        Kategori kategori = new Kategori("K01", "Elektronik", "Perangkat elektronik");
        assertEquals("K01", kategori.getKode());
        assertEquals("Elektronik", kategori.getNama());
        assertEquals("Perangkat elektronik", kategori.getDeskripsi());
        assertTrue(kategori.isAktif(), "Aktif seharusnya true setelah dibuat dengan constructor berparameter");
    }

    @Test
    void testGettersAndSetters() {
        // Menguji semua method getter dan setter
        Kategori kategori = new Kategori();

        kategori.setKode("B02");
        assertEquals("B02", kategori.getKode());

        kategori.setNama("Buku");
        assertEquals("Buku", kategori.getNama());

        kategori.setDeskripsi("Buku dan Majalah");
        assertEquals("Buku dan Majalah", kategori.getDeskripsi());

        kategori.setAktif(false);
        assertFalse(kategori.isAktif());
    }

    @Test
    void testEquals() {
        // Membuat objek untuk perbandingan
        Kategori kategori1 = new Kategori("A01", "Pakaian", "Baju dan Celana");
        Kategori kategori2 = new Kategori("A01", "Pakaian Pria", "Baju Pria"); // Kode sama
        Kategori kategori3 = new Kategori("B02", "Pakaian", "Baju dan Celana"); // Kode beda
        Object nonKategoriObject = new Object();

        // 1. Refleksif: objek harus sama dengan dirinya sendiri
        assertTrue(kategori1.equals(kategori1));

        // 2. Simetris: jika k1 sama dengan k2, maka k2 harus sama dengan k1
        assertTrue(kategori1.equals(kategori2));
        assertTrue(kategori2.equals(kategori1));

        // 3. Objek tidak sama jika kode berbeda
        assertFalse(kategori1.equals(kategori3));

        // 4. Perbandingan dengan null harus mengembalikan false
        assertFalse(kategori1.equals(null));

        // 5. Perbandingan dengan objek dari kelas yang berbeda harus mengembalikan false
        assertFalse(kategori1.equals(nonKategoriObject));
    }

    @Test
    void testHashCode() {
        // Dua objek yang 'equals' harus memiliki hashCode yang sama
        Kategori kategori1 = new Kategori("A01", "Pakaian", "Baju dan Celana");
        Kategori kategori2 = new Kategori("A01", "Pakaian Pria", "Baju Pria"); // Kode sama

        // Dua objek yang tidak 'equals' sebaiknya memiliki hashCode yang berbeda
        Kategori kategori3 = new Kategori("B02", "Pakaian", "Baju dan Celana"); // Kode beda

        assertEquals(kategori1.hashCode(), kategori2.hashCode(), "Hash code harus sama untuk objek yang equal");
        assertNotEquals(kategori1.hashCode(), kategori3.hashCode(), "Hash code sebaiknya berbeda untuk objek yang tidak equal");
    }

    @Test
    void testToString() {
        Kategori kategori = new Kategori("C03", "Mainan", "Mainan anak-anak");
        String result = kategori.toString();

        assertTrue(result.contains("kode='C03'"), "toString() harus mengandung kode");
        assertTrue(result.contains("nama='Mainan'"), "toString() harus mengandung nama");
        assertTrue(result.contains("aktif=true"), "toString() harus mengandung status aktif");
    }
}