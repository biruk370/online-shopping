

/**
 * @author hp
 * @version 1.0
 * @created 11-Nov-2025 9:54:14 AM
 */
public class Product {

	protected int ProductID;
	public String ProductName;
	public User m_User;
	public ShopingCart m_ShopingCart;

	public Product(){

	}

	public void finalize() throws Throwable {

	}

	public int GetProductId(){
		return 0;
	}

	public String GetproductName(){
		return "";
	}

	/**
	 * 
	 * @param ProductId
	 */
	public int SetproductId(int ProductId){
		return 0;
	}

	/**
	 * 
	 * @param ProductName
	 */
	public void SetProductName(String ProductName){

	}

}