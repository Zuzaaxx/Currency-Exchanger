public interface ICollection {
    Currency get (int index);
    void set(int index, Currency c);
    void add(Currency c);
    void rem(int index);
}
