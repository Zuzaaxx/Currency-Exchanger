public class Exchanger {
    public double exchange (Currency cFrom, Currency cTo, double amount){
        if(cFrom==null || cTo==null){
            throw new IllegalArgumentException("Invalid currency");
        }
        double result = (amount * cFrom.getRate()) / cTo.getRate();
        return result;
    }
}
