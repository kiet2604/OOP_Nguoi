package OOP_Nguoi;

import java.util.ArrayList;

public class PersonList {
    ArrayList<Person> danhsachNguoi = new ArrayList<>();
    public void themDanhSach(Person person){
        person.nhap();
        danhsachNguoi.add(person);
        System.out.println("Them thanh cong");
    }
    public void xuatDanhSach(){
        if(danhsachNguoi.size()==0){
            System.out.println("Danh sach rong ");
        }else{
            for(int i = 0; i<danhsachNguoi.size();i++){
                danhsachNguoi.get(i).xuat();
            }
        }
    }
}
