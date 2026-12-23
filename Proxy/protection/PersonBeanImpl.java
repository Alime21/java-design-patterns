package Proxy.protection;

public class PersonBeanImpl implements PersonBean {
    private String name;
    private int ratingSum;
    private int ratingCount;

    public PersonBeanImpl(String name) {
        this.name = name;
    }
    
    @Override public String getName() { return name; }
    @Override public void setName(String name) { this.name = name; }

    @Override
    public int getHotOrNotRating() {
        return ratingCount == 0 ? 0 : ratingSum / ratingCount;
    }

    @Override
    public void setHotOrNotRating(int rating) {
        ratingSum += rating;
        ratingCount++;
    }
}
