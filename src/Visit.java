import java.util.Date;

public class Visit {
    private Customer customer;
    private Date date;
    private double serviceExpense;
    private double productExpense;

    public Visit(String name, Date date){
        customer = new Customer(name);
        this.date = date;
    }
    public String getName(){
        return customer.getName();
    }

    public double getServiceExpense() {
        return serviceExpense;
    }
    public void setServiceExpense(double serviceExpense) {
        this.serviceExpense = serviceExpense ;
    }

    public double getProductExpense() {
        return productExpense;
    }
    public void setProductExpense(double productExpense) {
        this.productExpense = productExpense;
    }

    public double getTotalExpense() {
        if (customer.isMember() && customer.getMemberType().equals("premium"))
            return (serviceExpense * (1 - DiscountRate.getServiceDiscountRate("premium"))) + (productExpense * (1 - DiscountRate.getProductDiscountRate("premium")));
        else if (customer.isMember() && customer.getMemberType().equals("gold"))
            return (serviceExpense * (1 - DiscountRate.getServiceDiscountRate("gold"))) + (productExpense * (1 - DiscountRate.getProductDiscountRate("gold")));
        else if (customer.isMember() && customer.getMemberType().equals("silver"))
            return (serviceExpense*(1-DiscountRate.getServiceDiscountRate("silver"))) + (productExpense*(1-DiscountRate.getProductDiscountRate("silver")));
        return serviceExpense + productExpense;
    }
    @Override
    public String toString() {
        return "Visit{" +
                "customer=" + customer +
                ", date=" + date +
                ", serviceExpense=" + serviceExpense +
                ", productExpense=" + productExpense +
                '}';
    }
}
