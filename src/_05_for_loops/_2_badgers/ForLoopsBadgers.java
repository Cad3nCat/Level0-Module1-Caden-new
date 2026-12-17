package _05_for_loops._2_badgers;

public class ForLoopsBadgers {
	public static void main(String[] args) {
		for (int p = 0; p < 2; p++) {
			for (int i = 0; i < 12; i++) {
				System.out.print("badger");
				if (i < 11) {
					System.out.print(", ");
				}
			}
			System.out.println();
			for (int i = 0; i < 2; i++) {
				System.out.print("mushroom");
				if (i < 1) {
					System.out.print(", ");
				}
			}
			if (p < 1) {
				System.out.println();
				System.out.println();
			}
		}
		System.out.println();
		System.out.println();
		System.out.println("A Snake!!!");
	}
}
