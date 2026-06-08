
public class NO_26_05_sample_program {
	public enum OrderStatus {
		WAITING_PAYMENT(201, "支払い待ち"),
		PREPARING_ITEM(202, "商品準備中"),
		SHIPPED_ITEM(203, "発送済み"), 
		DELIVERED_ITEM(204, "配達完了"); 
		
		private int status_number; 
		private String status_name_jp; 
		private OrderStatus(int status_number, String status_name_jp) { 
			this.status_number = status_number; 
			this.status_name_jp = status_name_jp; 
		} 
		
		
		public int status_number() { 
			return status_number; 
		} 
		
		public String status_name_jp() { 
			return status_name_jp; 
		} 
		
	}

	public static void main(String[] args) {
		OrderStatus sample_status = OrderStatus.SHIPPED_ITEM;
		System.out.println(sample_status);
		System.out.println(sample_status.status_number());
		System.out.println(sample_status.status_name_jp());
	}

}
