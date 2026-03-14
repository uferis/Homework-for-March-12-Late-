class Main{
    public static void main(String[] args) {
        // Customer class
        Customer c1 = new Customer("Midori");
        System.out.println(c1.getName() + " is member? " + c1.isMember());
        c1.setMember(true);
        c1.setMemberType("gold");
        System.out.println(c1.toString());


        // Visit class
        Visit v1 = new Visit("Katie", new java.util.Date());
        System.out.println(v1.getName() + " has booked an appointment");
        v1.setProductExpense(200.99);
        v1.setServiceExpense(100.22);
        System.out.println(v1.getTotalExpense());

        Visit v2 = new Visit(c1.getName(), new java.util.Date());
        System.out.println(v2.getName() + " has booked an appointment");
        v2.setProductExpense(200.99);
        v2.setServiceExpense(100.22);
        v2.customer
        System.out.println(v2.getTotalExpense());
    }
}