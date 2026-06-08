
public class NO_26_02_sample_program {
	public enum Season {
		SPRING("春"),
		AUMMER("夏"),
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
		for(Season sample_season : Season.values()) {
			
			System.out.println(sample_season + ":" + sample_season.season_name_jp());
		}
	}

}
