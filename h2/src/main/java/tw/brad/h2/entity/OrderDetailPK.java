package tw.brad.h2.entity;

import java.io.Serializable;
import java.util.Objects;

public class OrderDetailPK implements Serializable {
	private int orderId;
	private int productId;
	
    // 1. 雖然這裡沒寫，但建議補上無參數建構子
    public OrderDetailPK() {}
    
    // 2. 方便你測試用的建構子
    public OrderDetailPK(int orderId, int productId) {
        this.orderId = orderId;
        this.productId = productId;
    }

    // 3. 修正 hashCode：依照「內容數值」來產生雜湊碼
	@Override
	public int hashCode() {
		return Objects.hash(orderId, productId);
	}

    // 4. 修正 equals：只要兩個人的 orderId 和 productId 一樣，就是同一把鑰匙
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof OrderDetailPK)) return false;
		OrderDetailPK that = (OrderDetailPK) obj;
		return this.orderId == that.orderId && this.productId == that.productId;
	}
	
    // Getter & Setter 也要補上喔 (通常 ID 需要 Setter 讓 Hibernate 寫入)
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
}