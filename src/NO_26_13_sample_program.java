
public class NO_26_13_sample_program {
	public static final int MAIL_NOTICE = 1; 
	public static final int LINE_NOTICE = 2; 
	public static final int GAME_NOTICE = 4; 
	
	public static void main(String[] args) { 
	int notice_setting = 
			MAIL_NOTICE | GAME_NOTICE; //0001 + 0100 = 0101 = 5 
		if ((notice_setting & MAIL_NOTICE) != 0) { //0101 & 0001 = 0001 0でない 
			System.out.println("メール通知ON"); 
		} 
		if ((notice_setting & LINE_NOTICE) != 0) { //0101 & 0010 = 0000 0 である 
			System.out.println("LINE通知ON"); 
		} 
		if ((notice_setting & GAME_NOTICE) != 0) { //0101 & 0100 = 0100 0 でない 
			System.out.println("ゲーム通知ON"); 
		} 
	} 

}
