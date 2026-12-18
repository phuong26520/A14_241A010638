package vn.edu.vhu.ltdd.a14;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FormActivity extends AppCompatActivity {
    private static final String TAG = "A14_241A010638";
    public static final String EXTRA_SINH_VIEN = "extra_sinh_vien";

    public static Intent intentThemMoi(Context context) {
        return new Intent(context, FormActivity.class);
    }

    public static Intent intentSua(Context context, SinhVien sv) {
        Intent intent = new Intent(context, FormActivity.class);
        intent.putExtra(EXTRA_SINH_VIEN, sv);
        return intent;
    }

    private SinhVienDao dao;
    private SinhVien dangSua;
    private EditText edtMaSv, edtHoTen, edtLop, edtDiem, edtEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.form_root), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        dao = new SinhVienDao(this);
        edtMaSv = findViewById(R.id.edtMaSv);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtLop = findViewById(R.id.edtLop);
        edtDiem = findViewById(R.id.edtDiem);
        edtEmail = findViewById(R.id.edtEmail);
        TextView tvTieuDe = findViewById(R.id.tvTieuDe);
        Button btnLuu = findViewById(R.id.btnLuu);

        Object extra = getIntent().getSerializableExtra(EXTRA_SINH_VIEN);
        if (extra instanceof SinhVien) {
            dangSua = (SinhVien) extra;
            tvTieuDe.setText("Sửa thông tin sinh viên");
            btnLuu.setText(R.string.cap_nhat);
            dienLenMan(dangSua);
        } else {
            tvTieuDe.setText("Thêm sinh viên");
            btnLuu.setText(R.string.them);
        }

        btnLuu.setOnClickListener(v -> luu());
        findViewById(R.id.btnHuy).setOnClickListener(v -> finish());
    }

    private void dienLenMan(SinhVien sv) {
        edtMaSv.setText(sv.getMaSv());
        edtHoTen.setText(sv.getHoTen());
        edtLop.setText(sv.getLop());
        edtDiem.setText(sv.diemHienThi());
        edtEmail.setText(sv.getEmail() == null ? "" : sv.getEmail());
    }

    private void luu() {
        String ma = edtMaSv.getText().toString().trim();
        String ten = edtHoTen.getText().toString().trim();
        String lop = edtLop.getText().toString().trim();
        String diemText = edtDiem.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();

        Log.d(TAG, "luu() ma=\"" + ma + "\", ten=\"" + ten + "\", diem=\"" + diemText + "\"");

        String loiMa = ValidateUtil.kiemTraMaSv(ma);
        if (loiMa != null) { baoLoi(edtMaSv, loiMa); return; }

        String loiTen = ValidateUtil.kiemTraHoTen(ten);
        if (loiTen != null) { baoLoi(edtHoTen, loiTen); return; }

        String loiDiem = ValidateUtil.kiemTraDiem(diemText);
        if (loiDiem != null) { baoLoi(edtDiem, loiDiem); return; }

        String loiEmail = ValidateUtil.kiemTraEmail(email);
        if (loiEmail != null) { baoLoi(edtEmail, loiEmail); return; }

        double diem = Double.parseDouble(diemText.replace(',', '.'));

        long id = dangSua == null ? -1 : dangSua.getId();
        if (dao.trungMaSv(ma, id)) {
            Log.w(TAG, "Trùng mã sinh viên: " + ma);
            baoLoi(edtMaSv, getString(R.string.loi_trung_ma));
            return;
        }

        String emailLuu = email.isEmpty() ? null : email;
        if (dangSua == null) {
            if (dao.themMoi(new SinhVien(ma, ten, lop, diem, emailLuu)) == -1) {
                Toast.makeText(this, R.string.loi_luu_du_lieu, Toast.LENGTH_LONG).show();
                return;
            }
        } else {
            dangSua.setMaSv(ma);
            dangSua.setHoTen(ten);
            dangSua.setLop(lop);
            dangSua.setDiem(diem);
            dangSua.setEmail(emailLuu);
            if (dao.capNhat(dangSua) == 0) {
                baoLoi(edtMaSv, getString(R.string.loi_khong_con));
                return;
            }
        }
        setResult(RESULT_OK);
        finish();
    }

    private void baoLoi(EditText field, String message) {
        field.setError(message);
        field.requestFocus();
    }

    @Override
    protected void onDestroy() {
        dao.dong();
        super.onDestroy();
    }
}
