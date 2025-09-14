package OOP_Nguoi;

import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        int luaChonTiepTuc;
        PersonList danhsachNguoi = new PersonList();
        Scanner scanner = new Scanner(System.in);
        do{
            System.out.println("\nMenu");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("1. Nhap thong tin (Sinh Vien / Giao vien)");
            System.out.println("2. Xuat danh sach");
            System.out.print("Chon chuc nang: ");
            luaChonTiepTuc = Integer.parseInt(scanner.nextLine());
            
            switch(luaChonTiepTuc){
                case 1:
                    System.out.println("\nThem mot nguoi vao danh sach");
                    System.out.println("Nhap ai? 1-Sinh Vien, 2-Giao Vien");
                    int luaChon = Integer.parseInt(scanner.nextLine());
                    if(luaChon ==1){
                        Student student = new Student();
                        student.nhap();
                        student.danhGiaRenLuyen();
                        student.xuat();
                        danhsachNguoi.themDanhSach(student);
                       
                    }else if(luaChon==2){
                        Teacher teacher = new Teacher();
                        teacher.nhap();
                        teacher.xepLoaiThiDua();
                        teacher.xuat();
                        danhsachNguoi.themDanhSach(teacher);
                        
                    }else{
                        System.out.println("Nhap sai");
                    }
                    break;
                    case 2:
                    danhsachNguoi.xuatDanhSach();
                    break;
                case 0:
                    System.out.println("Dang thoat chuong trinh...");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
        }
          }while(luaChonTiepTuc !=0);
    }
}
