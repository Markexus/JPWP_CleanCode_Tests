
// Zrefaktoryzuj kod tak, aby dodanie nowego typu klienta
// nie wymagało edycji DiscountService.
// Użyj interfejsu DiscountPolicy i osobnych klas,
// np. StudentDiscount, SeniorDiscount, VipDiscount.

public class DiscountService {
    public double calculateDiscount(String customerType, double price) {
        if (customerType.equals("STUDENT")) {
            return price * 0.15;
        } else if (customerType.equals("SENIOR")) {
            return price * 0.20;
        } else if (customerType.equals("VIP")) {
            return price * 0.30;
        } else if (customerType.equals("REGULAR")) {
            return price * 0.05;
        } else if (customerType.equals("EMPLOYEE")) {
            return price * 0.40;
        }

        return 0;
    }
}

class Main {
    public static void main(String[] args) {
        DiscountService service = new DiscountService();

        System.out.println(service.calculateDiscount("STUDENT", 100));
        System.out.println(service.calculateDiscount("SENIOR", 100));
        System.out.println(service.calculateDiscount("VIP", 100));
        System.out.println(service.calculateDiscount("REGULAR", 100));
        System.out.println(service.calculateDiscount("EMPLOYEE", 100));
    }
}