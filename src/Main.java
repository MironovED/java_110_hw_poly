import taxes.IncomeMinusExpensesTaxSystem;
import transactions.Deal;
import transactions.Expenditure;
import transactions.Sale;

public class Main {
    public static void main(String[] args) {
        Company firstCompany = new Company("Тысяча мелочей", new IncomeMinusExpensesTaxSystem());

        //сделки компании
        Deal[] deals = {
                new Sale("Продажа носков на 1100 руб.", 0, 1100),
                new Sale("Продажа сковородки на 2340 руб.", 0, 2340),
                new Sale("Продажа напольной сушилки на 3000 руб.", 0, 3000),
                new Expenditure("Покупка коробок на 2650 руб.", 2650, 0),
                new Sale("Продажа чайника на 1560 руб.", 0, 1560),
                new Expenditure("Покупка светильника на 5790 руб.", 5790, 0),
                new Sale("Продажа тетрадей на 430 руб.", 0, 430),
                new Expenditure("Покупка тарелок на 3000 руб.", 3000, 0),
                new Expenditure("Покупка картины на 2300 руб.", 2300, 0),
                new Expenditure("Покупка дров на 500 руб.", 500, 0),
                new Sale("Продажа мангала на 6770 руб.", 0, 6770)
        };

        System.out.println("Разница доходов и расходов составляет: " + firstCompany.applyDeals(deals));
    }
}