interface TaxCalculator {
    double AmountAfterTax(double amount);
}
class IndianTax implements TaxCalculator{
    public double AmountAfterTax(double amount){
        return (amount + .18 * amount);
    }
}
class InvoiceService {
    public void calculate() {
        IndianTax taxCalculator = new IndianTax();
        System.out.println(taxCalculator.AmountAfterTax(100));
    }
}

public class Main {
    static void main(String[] args) {
        InvoiceService invoiceService = new InvoiceService();
        invoiceService.calculate();
    }
}