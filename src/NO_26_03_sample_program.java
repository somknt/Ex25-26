
public class NO_26_03_sample_program {
	public enum Season {
		SPRING(101),
		SUMMER(102),
		AUTUMN(103),
		WINTER(104);
		private int season_number;
		private Season(int season_number) {
			this.season_number = season_number;
		}
		
		public int season_number() {
			return season_number;
		}
	}

	public static void main(String[] args) {
		
		System.out.println(Season.AUTUMN.season_number());
		
	}

}
