

/**
 * @author hp
 * @version 1.0
 * @created 11-Nov-2025 9:54:14 AM
 */
public class Order {

	protected int ProductId;
	public String ProductName;
	public User m_User;
	public Payment m_Payment;

	public Order(){

	}

	public void finalize() throws Throwable {

	}

	public int GetProductId(){
		return 0;
	}

	public String GetProductName(){
		return "";
	}

	/**
	 * 
	 * @param ProductId
	 */
	public void SetProductId(int ProductId){

	}

	/**
	 * 
	 * @param ProductName
	 */
	public void SetProductName(String ProductName){

	}

}