
public class NO_24_04_sample_program {

		public enum Season{
			SPRING(101, "春"),
			SUMMER(102, "夏"),
			AUTUMN(103, "秋"),
			WINTER(104, "冬");
			
			private int season_number;
			private String season_name_jp;
			
			private Season(int season_number, String season_name_jp) {
				this.season_number = season_number;
				this.season_name_jp = season_name_jp;
			}
			
			public int season_number() {
				return season_number;
			}
			
			public String season_name_jp() {
				return season_name_jp;
			}
			
		}
		public static void main(String[] args) {
			System.out.println(Season.WINTER.season_number());
			System.out.println(Season.WINTER.season_name_jp());
	}

}
