 import java.util.EnumSet; 
 
 public class NO_26_14_sample_program { 
	 
	 public enum NoticeType { 
		 MAIL_NOTICE, 
		 LINE_NOTICE, 
		 GAME_NOTICE 
	 } 
	 
	 public static void main(String[] args) { 
		 EnumSet<NoticeType> notice_setting_set = 
				 EnumSet.of( 
						 NoticeType.MAIL_NOTICE, // MAIL_NOTICEのセット 
						 NoticeType.GAME_NOTICE); // GAME_NOTICEのセット 
		 System.out.println(notice_setting_set); // セットされたものを表示 
	 } 
 } 