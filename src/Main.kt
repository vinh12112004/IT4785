import kotlin.math.abs


class PhanSo(var tu : Int, var mau : Int){
    fun input(){
        while (true){
            print("Nhap tu so : ")
            tu = readln().toInt()
            print("Nhap mau so : ")
            mau = readln().toInt()
            if (tu != 0 && mau !=0)
                break
            println("tử số hoặc mẫu số phai khac 0")
        }
    }

    fun print(){
        println("$tu/$mau")
    }
    fun ucln(a: Int, b: Int): Int {
        val min = if (a < b) a else b
        for (i in min downTo 1) {
            if (a % i == 0 && b % i == 0) {
                return i
            }
        }
        return 1
    }

    fun toiGian(){
        var ucln : Int = ucln(mau,tu % mau)
        tu /= ucln
        mau /= ucln
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    fun compare(ps : PhanSo) : Int {
        var ps1 = tu/mau
        var ps2 = ps.tu/ps.mau
        return when {
            ps1 < ps2 -> -1
            ps1 == ps2 -> 0
            else -> 1
        }
    }

    fun sum(ps: PhanSo) : PhanSo {
        val newTu = tu * ps.mau + ps.tu * mau
        val newMau = mau * ps.mau
        val kq = PhanSo(newTu, newMau)
        kq.toiGian()
        return kq
    }
}


fun main(){

    //Nhập 1 mảng phân số từ bàn phím
    print("Nhap so Phan so: ")
    val n = readln().toInt()
    val arr = Array(n) { PhanSo(0, 1) }

    for (i in arr.indices) {
        println("Nhap phan so thu ${i + 1}:")
        arr[i].input()
    }

    //In ra mảng phân số vừa nhập
    println("\nmang phan so vua nhap:")
    arr.forEach { it.print() }

    //Tối giản các phần tử của mảng và in ra kết quả
    println("\nmang phan so sau khi toi gian")
    arr.forEach { it.toiGian(); it.print() }

    //Tính tổng các phân số và in kết quả
    var tong = PhanSo(0, 1)
    for (ps in arr) {
        tong = tong.sum(ps)
    }
    println("\ntong cac phan so = ")
    tong.print()

    //Tìm phân số có giá trị lớn nhất và in kết quả
    var max = arr[0]
    for (ps in arr) {
        if (ps.compare(max) > 0) {
            max = ps
        }
    }
    println("\nphan so lon nhat la: ")
    max.print()

    //Sắp xếp mảng theo thứ tự giảm dần và in ra kết quả
    val sortedArr = arr.sortedWith { a, b -> b.compare(a) }
    println("\nmang sau khi sap xep giam dan:")
    sortedArr.forEach { it.print() }
}


