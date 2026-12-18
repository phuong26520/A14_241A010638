package vn.edu.vhu.ltdd.a14;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Đặt tại: app/src/test/java/vn/edu/vhu/ltdd/a14/DiemUtilTest.java
 *
 * Đây là UNIT TEST chạy trên máy tính (JVM), không cần máy ảo Android.
 * Chạy bằng cách bấm mũi tên xanh bên trái tên lớp, hoặc:
 *     ./gradlew testDebugUnitTest
 *
 * Quy ước đặt tên hàm test: <việc đang thử>_<đầu vào>_<kết quả mong đợi>.
 * Tên dài nhưng khi test đỏ, bạn đọc tên là biết ngay hỏng ở đâu.
 */
public class DiemUtilTest {

    private static final double SAI_SO = 0.001;

    // ------------------------------------------- trungBinhCoTrongSo -------

    @Test
    public void trungBinh_truongHopThuong_tinhDung() {
        double[] diem = {8.0, 6.0};
        double[] ts = {0.3, 0.7};
        // 8*0.3 + 6*0.7 = 2.4 + 4.2 = 6.6 ; tổng trọng số = 1.0
        assertEquals(6.6, DiemUtil.trungBinhCoTrongSo(diem, ts), SAI_SO);
    }

    @Test
    public void trungBinh_trongSoKhongCong1_vanChiaDung() {
        double[] diem = {10.0, 0.0};
        double[] ts = {3, 1};
        // (30 + 0) / 4 = 7.5
        assertEquals(7.5, DiemUtil.trungBinhCoTrongSo(diem, ts), SAI_SO);
    }

    @Test
    public void trungBinh_mangRong_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(new double[]{}, new double[]{}));
    }

    @Test
    public void trungBinh_khacDoDai_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(new double[]{5}, new double[]{1, 1}));
    }

    @Test
    public void trungBinh_tongTrongSoBang0_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(new double[]{5, 5}, new double[]{0, 0}));
    }

    // -------------------------------------------------------- xepLoai -----

    /**
     * Kiểm thử GIÁ TRỊ BIÊN. Lỗi hay nằm đúng ở chỗ >= hay >,
     * nên phải thử cả điểm ngay tại mốc lẫn điểm ngay dưới mốc.
     */
    @Test
    public void xepLoai_tungMoc_dungNhan() {
        assertEquals("Xuất sắc", DiemUtil.xepLoai(10));
        assertEquals("Xuất sắc", DiemUtil.xepLoai(9));
        assertEquals("Giỏi", DiemUtil.xepLoai(8.99));
        assertEquals("Giỏi", DiemUtil.xepLoai(8));
        assertEquals("Khá", DiemUtil.xepLoai(7.99));
        assertEquals("Khá", DiemUtil.xepLoai(7));
        assertEquals("Trung bình", DiemUtil.xepLoai(6.99));
        assertEquals("Trung bình", DiemUtil.xepLoai(5));
        assertEquals("Yếu", DiemUtil.xepLoai(4.99));
        assertEquals("Yếu", DiemUtil.xepLoai(0));
    }

    @Test
    public void xepLoai_ngoaiKhoang_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class, () -> DiemUtil.xepLoai(-0.1));
        assertThrows(IllegalArgumentException.class, () -> DiemUtil.xepLoai(10.1));
    }

    // ----------------------------------------------- demDat / tiLeDat -----

    @Test
    public void demDat_coNullTrongDanhSach_boQuaNull() {
        List<Double> ds = new ArrayList<>(Arrays.asList(8.0, null, 4.0, 5.0));
        assertEquals(2, DiemUtil.demDat(ds));
    }

    @Test
    public void demDat_danhSachNull_traVe0() {
        assertEquals(0, DiemUtil.demDat(null));
    }

    @Test
    public void tiLeDat_batHetChiaNguyen() {
        // 1 đạt / 3 phần tử = 33.333…% → làm tròn 33.3
        // Nếu trong hàm viết "* 100" thay vì "* 100.0" thì kết quả ra 33.0 và test đỏ.
        List<Double> ds = Arrays.asList(8.0, 4.0, 4.0);
        assertEquals(33.3, DiemUtil.tiLeDat(ds), SAI_SO);
    }

    @Test
    public void tiLeDat_danhSachRong_traVe0KhongChiaCho0() {
        assertEquals(0.0, DiemUtil.tiLeDat(new ArrayList<>()), SAI_SO);
    }
}
