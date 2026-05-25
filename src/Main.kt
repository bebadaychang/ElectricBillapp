//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println ("Nhap so dien thang nay cua nha ban")
    val soDien = readln().toInt()
    var tienDien = 0
    if (soDien <= 50) {
        tienDien = soDien * 1500
        }
    if (soDien >=150){
        tienDien = soDien * 2500
    }
    else {
        tienDien = soDien * 3500
    }
    println("so dien: $soDien")
    println("Tien Dien Thang Nay La: $tienDien ")
}