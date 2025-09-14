package OOP_Nguoi;

import java.util.Date;
import java.util.Scanner;

public class Teacher extends Person {

    private String maGiaoVien;

    public Teacher() {
    }

    public Teacher(String maGiaoVien, String hoVaTen, Date ngaySinh, String gioiTinh, int cmnd) {
        super(hoVaTen, ngaySinh, gioiTinh, cmnd);
        this.maGiaoVien = maGiaoVien;
    }

    public String getMaGiaoVien() {
        return maGiaoVien;
    }

    public void setMaGiaoVien(String maGiaoVien) {
        this.maGiaoVien = maGiaoVien;
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ma gioa vien: ");
        setMaGiaoVien(scanner.nextLine());
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.print(", maGiaoVien=" + getMaGiaoVien());
    }

    public void xepLoaiThiDua() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Chon xep loai thi dua: \n1-loai A, 2-loai B, 3-loai C");
        int danhGia = Integer.parseInt(scanner.nextLine());
        switch (danhGia) {
            case 1:
                System.out.println("Thi dua loai A");
                break;
            case 2:
                System.out.println("Thi dua loai B");
                break;
            case 3:
                System.out.println("Thi dua loai C");
                break;
            default:
                System.out.println("Chon sai");
        }
    }

}
