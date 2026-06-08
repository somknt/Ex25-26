
public class NO_26_12_sample_program {
	public static final int MAIL_NOTICE = 1; 
	public static final int LINE_NOTICE = 2; 
	public static final int GAME_NOTICE = 4; 

	public static void main(String[] args) {
		int notice_setting = 
				 MAIL_NOTICE | GAME_NOTICE; 
		System.out.println(notice_setting); 
	}

}
