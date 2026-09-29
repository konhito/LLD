class TaxCalculator{
    public  double amountAfterTax(double amount){
        return (amount + .18 * amount);
    }
}

class InvoiceService{
    public  void calculate(){
        TaxCalculator taxCalculator = new TaxCalculator();
        System.out.println(taxCalculator.amountAfterTax(100));
    }
}

public class Main{
    public static void main(String[] args) {
        InvoiceService invoiceService = new InvoiceService();
        invoiceService.calculate();
    }
}