package taxes;

public class IncomeMinusExpensesTaxSystem extends TaxSystem{
    @Override
    public int calcTaxFor(int debit, int credit) {
        int difference = debit - credit;
        if (difference < 0) {
            return 0;
        }
        return difference * 15 / 100;
    }
}
