
public class NO_26_01_sample_program {
	public enum Season {
		SPRING("春"),
		SUMMER("夏"),
		AUTUMN("秋"),
		WINTER("冬");
		private String season_name_jp;
		private Season(String season_name_jp) {
			this.season_name_jp = season_name_jp;
		}
		
		public String season_name_jp() {
			return season_name_jp;
		}
	}

	public static void main(String[] args) {
		System.out.println(Season.SPRING.season_name_jp);
	}

}
