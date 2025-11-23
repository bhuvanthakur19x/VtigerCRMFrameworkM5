package extra;

public class RandomNumber {

	public static int genrannum() {
		double random = Math.random() * 10000;
		int rannum = (int) random;
		return rannum;
	}
}
