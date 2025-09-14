package OOP_Nguoi;

import java.util.Date;
import java.util.Scanner;

public class Student extends Person {

    private String maSinhVien;
    private String getMaSinhVien;

    public Student(String maSinhVien, String hoVaTen, Date ngaySinh, String gioiTinh, int cmnd) {
        super(hoVaTen, ngaySinh, gioiTinh, cmnd);
        this.maSinhVien = maSinhVien;
    }

    public Student() {
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ma Sinh Vien: ");
        setMaSinhVien(scanner.nextLine());
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.print(", MaSinhVien=" + getMaSinhVien);
    }

    public void danhGiaRenLuyen() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Danh gia ren luyen: \nChon 1-gioi, 2-kha, 3-trungbinh, 4-yeu");
        int danhGia = Integer.parseInt(scanner.nextLine());
        switch (danhGia){
            case 1:
                System.out.println("gioi");
                break;
            case 2:
                System.out.println("kha");
                break;
            case 3:
                System.out.println("trung binh");
                break;
            case 4:
                System.out.println("yeu");
                break;
            default:
                System.out.println("Chon sai");
        }
    }
}
