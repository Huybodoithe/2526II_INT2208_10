public class Bank {
    public static String INVALID_INPUT = "Invalid Input";
    public static String REJECT = "REJECT";
    public static String MANUAL_REVIEW = "MANUAL REVIEW";
    public static String APPROVE = "APPROVE";

    public static String approveLoan(int age, double income, int credit_score, char employment) {
        //Kiểm tra ngoại lệ
        if(age < 18 || age > 65 || income <5.0 || income > 500.0 ||
                credit_score < 300 || credit_score > 850 || (employment != 'C' &&  employment != 'F')) {
            return INVALID_INPUT;
        }

        //Phân loại risk
        String risk;
        if(credit_score <= 500) {
            risk = "High";
        } else if (credit_score <= 700) {
            risk = "Medium";
        } else {
            risk = "Low";
        }

        if(risk.equals("High")) {
            return REJECT;
        }

        if(risk.equals("Medium")) {
            if(income < 15.0) {
                return REJECT;
            }else {
                if(employment == 'C') {
                    return APPROVE;
                }
                return MANUAL_REVIEW;
            }
        }

        if(risk.equals("Low")) {
            if(income < 15.0) {
                if(employment == 'C') {
                    return MANUAL_REVIEW;
                }
                return REJECT;
            }else {
                if(employment == 'C') {
                    return APPROVE;
                }
                return MANUAL_REVIEW;
            }
        }

        return "";
    }
}
