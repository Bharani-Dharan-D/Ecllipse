package Review;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenAndSort {
	public static void main(String[] args) {
		List<List<Transaction>> nestedTxns = Arrays.asList(
				Arrays.asList(new Transaction(101, 500), new Transaction(102, 1500)),
				Arrays.asList(new Transaction(103, 800), new Transaction(104, 200)),
				Arrays.asList(new Transaction(105, 1200)));
		List<Transaction> sort = nestedTxns.stream().flatMap(List::stream)
				.sorted(Comparator.comparing(Transaction::getAmount)).toList();
		System.out.println(sort);
	}

}

class Transaction {
	private int id;
	private int amount;

	public Transaction(int id, int amount) {
		this.id = id;
		this.amount = amount;
	}

	public int getId() {
		return id;
	}

	public int getAmount() {
		return amount;
	}

	@Override
	public String toString() {
		return "Txn{id=" + id + ", amount=" + amount + "}";
	}
}
