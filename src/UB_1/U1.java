/* Часть 1
Напишите программу, которая вычисляет стоимость топлива для дизельного автомобиля на дистанции 100 километров. Для этого необходимо ввести расход дизеля на 100 км и стоимость литра дизельного топлива .

Строго следуйте примерам ввода и вывода.
Результаты округлять не нужно.
Ориентируйтесь на пример с кругом (Kreis) из лекции.
Используйте IO.print / IO.println для вывода и IO.readln для считывания данных в виде строки (String). */

void main(){
    String inputDieselVerbrauch = IO.readln("? Verbrauch 100km[l]: ");
    double dieselverbrauch = Double.parseDouble(inputDieselVerbrauch);
    String inputDieselPreis = IO.readln("? Dieselpreis pro Liter[Euro]: ");
    double dieselkosten = Double.parseDouble(inputDieselPreis);
    double treibstoffKostenDiesel = dieselverbrauch * dieselkosten;
    IO.println("Kosten pro 100km[Euro] = " + treibstoffKostenDiesel);

    String inputStromVerbrauch = IO.readln("? Verbrauch 100km[kWh]: ");
    double verbrauchStrom = Double.parseDouble(inputStromVerbrauch);
    String stromkosten = IO.readln("? Strompreis pro kWh[Euro]: ");
    double strompreis = Double.parseDouble(stromkosten);
    double treibstoffKostenElektro = verbrauchStrom * strompreis;
    IO.println("Kosten pro 100km[Euro] = " + treibstoffKostenElektro);

    double verhaeltnis = treibstoffKostenElektro / treibstoffKostenDiesel;
    IO.println("Verhaeltnis S/D = " + verhaeltnis);
}