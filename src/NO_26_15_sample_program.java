 import java.util.EnumSet; 
 public class NO_26_15_sample_program { 
	 
	 public enum NoticeType { 
		 MAIL_NOTICE, 
		 LINE_NOTICE, 
		 GAME_NOTICE 
	 }
	 
	 public static void main(String[] args) { 
		 EnumSet<NoticeType> notice_setting_set = 
				 EnumSet.of( 
						 NoticeType.MAIL_NOTICE, 
						 NoticeType.GAME_NOTICE); 
		 if (notice_setting_set.contains( 
				 NoticeType.MAIL_NOTICE)) { 
			 System.out.println("メール通知 ON"); 
		 } 
		 if (notice_setting_set.contains( 
				 NoticeType.LINE_NOTICE)) { 
			 System.out.println("LINE通知ON"); 
		 } 
		 if (notice_setting_set.contains( 
				 NoticeType.GAME_NOTICE)) { 
			 System.out.println("ゲーム通知 ON"); 
		 } 
	 } 
 } 