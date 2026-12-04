import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Hand implements Comparable<Hand> {
    private List<Card> cardsinHand;

    public Hand() {
        this.cardsinHand = new ArrayList<>();
    }

    public void add(Card card) {
        this.cardsinHand.add(card);
    }

    public void print() {
        Iterator<Card> iterator = cardsinHand.iterator();

        while (iterator.hasNext()) {
            Card nextLine = iterator.next();
            System.out.println(nextLine);
        }

    }

    public void sort() {
        Collections.sort(cardsinHand);
    }

    @Override
    public int compareTo(Hand hand) {
        int sum1 = 0;
        for (Card card : this.cardsinHand) {
            sum1 += card.getValue();
        }

        int sum2 = 0;
        for (Card card : hand.cardsinHand) {
            sum2 += card.getValue();
        }

        return Integer.compare(sum1, sum2);

    }

    public void sortBySuit() {
        cardsinHand.sort(new BySuitInValueOrder());
    }

}
